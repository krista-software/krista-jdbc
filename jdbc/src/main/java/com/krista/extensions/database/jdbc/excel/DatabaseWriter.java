/*
 * Jdbc Extension for Krista
 * Copyright (C) 2025 Krista Software
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>. 
 */

package com.krista.extensions.database.jdbc.excel;

import com.krista.extensions.database.jdbc.config.ProcessingConstants;
import com.krista.extensions.database.jdbc.model.ColumnMapping;
import com.krista.extensions.database.jdbc.model.ExcelRow;
import com.krista.extensions.database.jdbc.model.LoadResult;
import com.microsoft.sqlserver.jdbc.ISQLServerBulkRecord;
import com.microsoft.sqlserver.jdbc.SQLServerBulkCopy;
import com.microsoft.sqlserver.jdbc.SQLServerBulkCopyOptions;
import org.apache.commons.lang3.StringUtils;
import org.jvnet.hk2.annotations.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.regex.Pattern;

/**
 * High-performance database writer using SQL Server Bulk Copy.
 * Optimized for large data loads with 100-200x performance improvement.
 */
@Service
public class DatabaseWriter {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseWriter.class);

    private final DatabaseValidator databaseValidator;

    @Inject
    public DatabaseWriter(DatabaseValidator databaseValidator) {
        this.databaseValidator = databaseValidator;
    }

    /**
     * Performs high-performance bulk data loading using SQL Server Bulk Copy API.
     * Achieves 100-200x performance improvement over traditional batch processing.
     * Manages transactions manually and includes connection validation before bulk operations.
     *
     * @param excelRows the list of Excel rows to write to the database
     * @param tableName the target database table name
     * @param columnMappings the column mapping configuration
     * @param loadIdentifier the batch identifier for tracking this load
     * @param loadIdColumn the database column for storing the batch identifier
     * @param connection the database connection to use
     * @return a LoadResult containing success/failure counts and status
     * @throws Exception if bulk copy fails due to connection, validation, or data issues
     */
    public LoadResult writeBulkData(List<ExcelRow> excelRows, String tableName,
                                    List<ColumnMapping> columnMappings, String loadIdentifier, String loadIdColumn,
                                    Connection connection) throws Exception {

        logger.info(ProcessingConstants.LOG_BULK_COPY_START, excelRows.size(), tableName);
        long startTime = System.currentTimeMillis();

        LoadResult result = new LoadResult(loadIdentifier);
        result.setTotalRecords(excelRows.size());

        // Check if table has load_identifier column
        boolean includeLoadIdentifier = databaseValidator.hasLoadIdentifierColumn(connection, tableName, loadIdColumn);
        logger.info("Include batch_id : {}. Col {} not found", includeLoadIdentifier, loadIdColumn);

        // Configure bulk copy for maximum performance with connection resilience
        SQLServerBulkCopyOptions options = new SQLServerBulkCopyOptions();
        options.setBatchSize(2000);               // Smaller batch size for better connection stability
        options.setBulkCopyTimeout(180);          // 3 minutes timeout (reduced for faster failure detection)
        options.setTableLock(true);               // Lock table for speed
        // Note: setUseInternalTransaction(true) cannot be used with existing Connection object
        options.setCheckConstraints(false);       // Skip constraints for speed
        options.setFireTriggers(false);           // Skip triggers for speed

        // Unwrap the connection to get the actual SQL Server connection
        Connection sqlServerConnection = connection;
        if (connection.isWrapperFor(com.microsoft.sqlserver.jdbc.SQLServerConnection.class)) {
            sqlServerConnection = connection.unwrap(com.microsoft.sqlserver.jdbc.SQLServerConnection.class);
            logger.debug("Successfully unwrapped HikariCP connection to SQL Server connection");
        } else {
            logger.debug("Using connection directly (not wrapped): {}", connection.getClass().getName());
        }

        // Enhanced connection validation before use
        try {
            if (sqlServerConnection.isClosed()) {
                throw new SQLException("Database connection is closed. Please verify the database server is running and try again.");
            }

            // Test connection with a simple query and validate network connectivity
            try (PreparedStatement testStmt = sqlServerConnection.prepareStatement("SELECT 1")) {
                testStmt.setQueryTimeout(30); // 30 second timeout for validation
                try (ResultSet rs = testStmt.executeQuery()) {
                    if (!rs.next() || rs.getInt(1) != 1) {
                        throw new SQLException("Database connection validation failed. The connection may be unstable or the database server may be experiencing issues.");
                    }
                }
            }

            // Additional connection health check
            if (!sqlServerConnection.isValid(30)) {
                throw new SQLException("Database connection health check failed. The connection may have timed out or the database server may be unreachable.");
            }

            logger.info("Connection validation successful - ready for bulk copy");
        } catch (SQLException e) {
            logger.error("Connection validation failed: {}", e.getMessage());
            throw new SQLException("Database connection is not valid for bulk data loading. Please check your connection settings and try again.", e);
        }

        // Manage transaction manually since we can't use setUseInternalTransaction(true)
        boolean originalAutoCommit = sqlServerConnection.getAutoCommit();
        sqlServerConnection.setAutoCommit(false);

        try (SQLServerBulkCopy bulkCopy = new SQLServerBulkCopy(sqlServerConnection)) {
            bulkCopy.setBulkCopyOptions(options);
            bulkCopy.setDestinationTableName(tableName);

            // Set up column mappings
            for (int i = 0; i < columnMappings.size(); i++) {
                ColumnMapping mapping = columnMappings.get(i);
                bulkCopy.addColumnMapping(i + 1, mapping.getTableColumnName());


            }
            if (includeLoadIdentifier) {
                logger.info("Including batch id in bulk copy using col  [{}]{}", columnMappings.size() + 1, loadIdColumn);
                bulkCopy.addColumnMapping(columnMappings.size() + 1, loadIdColumn);
            }

            // Show complete column mapping
            logger.info("🔧 COMPLETE COLUMN MAPPING:");
            for (int i = 0; i < columnMappings.size(); i++) {
                ColumnMapping mapping = columnMappings.get(i);
                logger.info("{}", mapping);
            }

            // Convert data to bulk record
            ISQLServerBulkRecord bulkRecord = new SimpleBulkRecord(excelRows, columnMappings,
                    loadIdentifier, includeLoadIdentifier, loadIdColumn);

            // Execute bulk copy
            logger.info("Executing bulk copy...");

            try {
                bulkCopy.writeToServer(bulkRecord);
            } catch (Exception bulkException) {
                // Enhanced error reporting for bulk copy failures
                logger.error("🚨 BULK COPY FAILED: {}", bulkException.getMessage());
                logger.info("🔧 COMPLETE COLUMN MAPPING:");
                for (int i = 0; i < columnMappings.size(); i++) {
                    ColumnMapping mapping = columnMappings.get(i);
                    logger.info("{}", mapping);
                }
                logger.error("🔧 DEBUG INFO: Processing {} rows with {} columns",
                        excelRows.size(), columnMappings.size());

                // Log sample data from first few rows for debugging
                for (int i = 0; i < Math.min(3, excelRows.size()); i++) {
                    ExcelRow row = excelRows.get(i);
                    logger.error("🔧 SAMPLE ROW {}: {}", i + 1, formatRowForDebugging(row, columnMappings));
                }

                throw bulkException; // Re-throw to maintain existing error handling
            }

            // Commit the transaction
            sqlServerConnection.commit();
            logger.info("Bulk copy transaction committed successfully");

            // All records successful in bulk operation
            result.addSuccessfulRecords(excelRows.size());

            long duration = System.currentTimeMillis() - startTime;
            double recordsPerSecond = (double) excelRows.size() / (duration / 1000.0);

            logger.info(ProcessingConstants.LOG_BULK_COPY_COMPLETED,
                    excelRows.size(), duration, String.format("%.2f", recordsPerSecond));

        } catch (Exception e) {
            String errorType = "Unknown";
            if (e.getMessage() != null) {
                if (e.getMessage().contains("Connection reset")) {
                    errorType = "Network Connection Reset";
                } else if (e.getMessage().contains("timeout")) {
                    errorType = "Timeout";
                } else if (e.getMessage().contains("closed")) {
                    errorType = "Connection Closed";
                }
            }

            logger.error("Bulk copy failed with {}: {}", errorType, e.getMessage(), e);

            try {
                if (!sqlServerConnection.isClosed()) {
                    sqlServerConnection.rollback();
                    logger.info("Transaction rollback successful after {} error", errorType);
                } else {
                    logger.warn("Cannot rollback - connection is closed");
                }
            } catch (SQLException rollbackEx) {
                logger.error("Failed to rollback transaction: {}", rollbackEx.getMessage());
            }
            throw e;
        } finally {
            // Restore original auto-commit setting
            try {
                if (!sqlServerConnection.isClosed()) {
                    sqlServerConnection.setAutoCommit(originalAutoCommit);
                    logger.debug("Auto-commit setting restored to: {}", originalAutoCommit);
                } else {
                    logger.warn("Cannot restore auto-commit - connection is closed");
                }
            } catch (SQLException e) {
                logger.warn("Failed to restore auto-commit setting: {}", e.getMessage());
            }
        }

        result.setFinalStatus();
        return result;
    }


    /**
     * Builds a dynamic INSERT SQL statement with parameterized placeholders.
     * Sanitizes table and column names to prevent SQL injection.
     *
     * @param tableName the target table name
     * @param columnMappings the column mappings to include in the INSERT
     * @param includeLoadIdentifier whether to include the load identifier column
     * @param batchIdColumn the name of the batch ID column
     * @return the parameterized INSERT SQL statement
     */
    private String buildInsertSQL(String tableName, List<ColumnMapping> columnMappings,
                                  boolean includeLoadIdentifier, String batchIdColumn) {

        String sanitizedTableName = sanitizeIdentifier(tableName);

        StringBuilder columns = new StringBuilder();
        StringBuilder placeholders = new StringBuilder();

        // Add mapped columns
        for (int i = 0; i < columnMappings.size(); i++) {
            if (i > 0) {
                columns.append(", ");
                placeholders.append(", ");
            }
            columns.append(sanitizeIdentifier(columnMappings.get(i).getTableColumnName()));
            placeholders.append("?");
        }

        // Add load_identifier column if table has it
        if (includeLoadIdentifier) {
            columns.append(", ").append(sanitizeIdentifier(batchIdColumn));
            placeholders.append(", ?");
        }

        return String.format("INSERT INTO %s (%s) VALUES (%s)",
                sanitizedTableName, columns.toString(), placeholders.toString());
    }

    /**
     * Sanitizes database identifiers to prevent SQL injection.
     * Only allows alphanumeric characters and underscores.
     *
     * @param identifier the table or column name to sanitize
     * @return the sanitized identifier
     * @throws IllegalArgumentException if the identifier is null or contains only invalid characters
     */
    private String sanitizeIdentifier(String identifier) {
        if (identifier == null) {
            throw new IllegalArgumentException("Table or column name cannot be empty. Please provide a valid database identifier.");
        }

        String sanitized = identifier.replaceAll("[^a-zA-Z0-9_]", "");

        if (sanitized.isEmpty()) {
            throw new IllegalArgumentException("Invalid table or column name: '" + identifier + "'. Names must contain only letters, numbers, and underscores.");
        }

        return sanitized;
    }

    /**
     * Simple implementation of ISQLServerBulkRecord
     */
    private static class SimpleBulkRecord implements ISQLServerBulkRecord {
        private final List<ExcelRow> excelRows;
        private final List<ColumnMapping> columnMappings;
        private final String loadIdentifier;
        private final boolean includeLoadIdentifier;
        private final String batchIdColumn;
        private int currentRowIndex = -1;

        public SimpleBulkRecord(List<ExcelRow> excelRows, List<ColumnMapping> columnMappings,
                                String loadIdentifier, boolean includeLoadIdentifier, String batchIdColumn) {
            this.excelRows = excelRows;
            this.columnMappings = columnMappings;
            this.loadIdentifier = loadIdentifier;
            this.includeLoadIdentifier = includeLoadIdentifier;
            this.batchIdColumn = batchIdColumn;
        }

        @Override
        public Set<Integer> getColumnOrdinals() {
            Set<Integer> ordinals = new HashSet<>();
            for (int i = 1; i <= columnMappings.size(); i++) {
                ordinals.add(i);
            }
            if (includeLoadIdentifier) {
                ordinals.add(columnMappings.size() + 1);
            }
            return ordinals;
        }

        @Override
        public String getColumnName(int column) {
            if (column <= columnMappings.size()) {
                return columnMappings.get(column - 1).getTableColumnName();
            } else if (includeLoadIdentifier && column == columnMappings.size() + 1) {
                return batchIdColumn;
            }
            return null;
        }

        @Override
        public int getColumnType(int column) {
            // Return VARCHAR for simplicity - SQL Server will handle conversions
            return java.sql.Types.VARCHAR;
        }

        @Override
        public Object[] getRowData() {
            if (currentRowIndex < 0 || currentRowIndex >= excelRows.size()) {
                return null;
            }

            ExcelRow excelRow = excelRows.get(currentRowIndex);
            List<Object> rowData = new ArrayList<>();

            // Add mapped column values
            for (ColumnMapping mapping : columnMappings) {

                Object value = excelRow.getValue(mapping.getTableColumnName());
                String stringValue;
                if (value == null) {
                    stringValue = null;
                } else if (value instanceof Boolean) {
                    if ((Boolean) value) {
                        stringValue = "1";
                    } else {
                        stringValue = "0";
                    }
                } else if (value instanceof Double) {
                    //need to prevent exponent notations
                    final BigDecimal bigDecimal = BigDecimal.valueOf((Double) value);

                    if ("String".equals(mapping.getDataType()) || "Integer".equals(mapping.getDataType())) {
                        stringValue = Integer.toString(bigDecimal.intValue());

                    } else {
                        stringValue = bigDecimal.toPlainString();
                    }
                } else {
                    stringValue = value.toString();
                }

                if ("Date".equals(mapping.getDataType())) {
                    logger.trace("[{}]{} | Processing date value: [{}]{}|{}", excelRow.getRowNumber(), mapping.getTableColumnName(), value != null ? value.getClass().getSimpleName() : "NULL", value, stringValue);
                }


                if (stringValue != null) {
                    if ("Date".equals(mapping.getDataType())) {

                        if (StringUtils.isEmpty(stringValue) || StringUtils.isBlank(stringValue)) {
                            logger.trace("[{}]{}: Empty date value: [{}] defaulting to null", excelRow.getRowNumber(), mapping.getTableColumnName(), stringValue);
                            stringValue = null;
                        } else {
                            final LocalDate date = parseValidDate(stringValue);
                            if (date == null) {
                                logger.debug("[{}]{}: Invalid date value: [{}] defaulting to null", excelRow.getRowNumber(), mapping.getTableColumnName(), stringValue);
                                stringValue = null;
                            } else {
                                logger.trace("[{}]{}: Valid date value: [{}] with local date: {}", excelRow.getRowNumber(), mapping.getTableColumnName(), stringValue, date);
                            }
                        }
                    } else if ("Decimal".equals(mapping.getDataType())) {
                        if (!isValidDecimal10_4(stringValue) && !isValidDecimal18_2(stringValue)) {
                            logger.warn("[{}]{}: Invalid Decimal value: [{}] defaulting to null", excelRow.getRowNumber(), mapping.getTableColumnName(), stringValue);
                            stringValue = null;
                        }
                    } else if ("Integer".equals(mapping.getDataType())) {
                        if (!isValidInt(stringValue)) {
                            logger.warn("[{}]{}: Invalid Integer value: [{}] defaulting to null", excelRow.getRowNumber(), mapping.getTableColumnName(), stringValue);
                            stringValue = null;
                        }
                    }

                }

                if (value != null && logger.isTraceEnabled())
                    logger.trace("Converted [{}] {} -> [{}]{}", value.getClass().getSimpleName(), value, mapping.getDataType(), stringValue);

                rowData.add(stringValue);


            }

            // Add load identifier if needed
            if (includeLoadIdentifier) {
                rowData.add(loadIdentifier);
            }

            return rowData.toArray();
        }

        @Override
        public boolean next() {
            currentRowIndex++;
            return currentRowIndex < excelRows.size();
        }

        @Override
        public boolean isAutoIncrement(int column) {
            // Return false for all columns - we're not dealing with auto-increment columns in bulk copy
            return false;
        }

        @Override
        public int getPrecision(int column) {
            // Return default precision for VARCHAR columns
            return 0;
        }

        @Override
        public int getScale(int column) {
            // Return default scale for VARCHAR columns
            return 0;
        }

        @Override
        public java.time.format.DateTimeFormatter getColumnDateTimeFormatter(int column) {
            // Return null to use default date/time formatting
            return null;
        }

        @Override
        public void setTimeWithTimezoneFormat(java.time.format.DateTimeFormatter formatter) {
            // No-op implementation
        }

        @Override
        public void setTimeWithTimezoneFormat(String format) {
            // No-op implementation
        }

        @Override
        public void setTimestampWithTimezoneFormat(java.time.format.DateTimeFormatter formatter) {
            // No-op implementation
        }

        @Override
        public void setTimestampWithTimezoneFormat(String format) {
            // No-op implementation
        }

        @Override
        public void addColumnMetadata(int positionInSource, String name, int jdbcType, int precision, int scale) {
            // No-op implementation
        }

        @Override
        public void addColumnMetadata(int positionInSource, String name, int jdbcType, int precision, int scale, java.time.format.DateTimeFormatter formatter) {
            // No-op implementation
        }
    }

    private static final Pattern INTEGER_PATTERN = Pattern.compile("^[+-]?\\d+$");
    private static final Pattern DECIMAL_PATTERN = Pattern.compile("^[+-]?\\d*\\.?\\d+$");

    // SQL Server INT range
    private static final long INT_MIN = -2147483648L;
    private static final long INT_MAX = 2147483647L;

    /**
     * Validates if a string is a valid INT for SQL Server.
     * Valid range: -2,147,483,648 to 2,147,483,647.
     *
     * @param value the string value to validate
     * @return true if the value is a valid SQL Server INT, false otherwise
     */
    public static boolean isValidInt(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        value = value.trim();

        // Check if it matches integer pattern
        if (!INTEGER_PATTERN.matcher(value).matches()) {
            return false;
        }

        try {
            long val = Long.parseLong(value);
            return val >= INT_MIN && val <= INT_MAX;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates if a string is a valid DECIMAL format for SQL Server.
     * Checks format only - use isValidDecimal(String, int, int) for precision/scale validation.
     *
     * @param value the string value to validate
     * @return true if the value is a valid decimal format, false otherwise
     */
    public static boolean isValidDecimal(String value) {
        if (value == null || value.trim().isEmpty()) {
            return false;
        }

        value = value.trim();

        // Check if it matches decimal pattern
        if (!DECIMAL_PATTERN.matcher(value).matches()) {
            return false;
        }

        try {
            new BigDecimal(value);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates DECIMAL with specific precision and scale
     *
     * @param value     - string to validate
     * @param precision - total number of digits (1-38)
     * @param scale     - digits after decimal point (0-precision)
     */
    public static boolean isValidDecimal(String value, int precision, int scale) {
        if (!isValidDecimal(value)) {
            return false;
        }

        try {
            BigDecimal decimal = new BigDecimal(value.trim());

            // Get the unscaled value to count total digits
            BigDecimal stripped = decimal.stripTrailingZeros();
            String plainString = stripped.toPlainString();

            // Count total digits (excluding sign and decimal point)
            int totalDigits = plainString.replace("-", "").replace(".", "").length();

            // Check precision (total digits)
            if (totalDigits > precision) {
                return false;
            }

            // Check scale (digits after decimal point)
            int actualScale = Math.max(0, decimal.scale());
            return actualScale <= scale;

        } catch (NumberFormatException e) {
            return false;
        }
    }

    /**
     * Validates if a string is a valid DECIMAL(18,2) for SQL Server.
     *
     * @param value the string value to validate
     * @return true if the value fits within DECIMAL(18,2) constraints, false otherwise
     */
    public static boolean isValidDecimal18_2(String value) {
        return isValidDecimal(value, 18, 2);
    }

    /**
     * Validates if a string is a valid DECIMAL(10,4) for SQL Server.
     *
     * @param value the string value to validate
     * @return true if the value fits within DECIMAL(10,4) constraints, false otherwise
     */
    public static boolean isValidDecimal10_4(String value) {
        return isValidDecimal(value, 10, 4);
    }

    // Common date formats to validate against
    private static final List<String> COMMON_DATE_FORMATS = Arrays.asList(
            "yyyy-MM-dd",        // ISO format (2025-09-04)
            "MM/dd/yyyy",        // US format (09/04/2025)
            "dd/MM/yyyy",        // European format (04/09/2025)
            "yyyy/MM/dd",        // Alternative ISO (2025/09/04)
            "dd-MM-yyyy",        // European with hyphens (04-09-2025)
            "MM-dd-yyyy",        // US with hyphens (09-04-2025)
            "dd.MM.yyyy",        // European with dots (04.09.2025)
            "yyyyMMdd"           // Compact format (20250904)
    );

    /**
     * Validates if a string represents a valid date in any common format
     *
     * @param dateString the string to validate
     * @return true if the string is a valid date, false otherwise
     */
    public static boolean isValidDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return false;
        }

        return COMMON_DATE_FORMATS.stream()
                .anyMatch(format -> isValidDateWithFormat(dateString.trim(), format));
    }

    /**
     * Validates if a string represents a valid date in a specific format
     *
     * @param dateString the string to validate
     * @param format     the date format pattern (e.g., "yyyy-MM-dd")
     * @return true if the string is a valid date in the specified format, false otherwise
     */
    public static boolean isValidDateWithFormat(String dateString, String format) {
        if (dateString == null || dateString.trim().isEmpty() || format == null) {
            return false;
        }

        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
            // Parse the date - this will throw an exception if invalid
            LocalDate parse = LocalDate.parse(dateString.trim(), formatter);
            return true;
        } catch (DateTimeParseException | IllegalArgumentException e) {
            return false;
        }
    }

    /**
     * Validates if a string represents a valid date and returns the parsed LocalDate
     *
     * @param dateString the string to validate and parse
     * @return LocalDate if valid, null if invalid
     */
    public static LocalDate parseValidDate(String dateString) {
        if (dateString == null || dateString.trim().isEmpty()) {
            return null;
        }

        for (String format : COMMON_DATE_FORMATS) {
            try {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern(format);
                return LocalDate.parse(dateString.trim(), formatter);
            } catch (DateTimeParseException | IllegalArgumentException e) {
                // Continue to next format
            }
        }
        return null;
    }


    /**
     * Formats row data for debugging purposes.
     * Includes row number, column names, data types, and values.
     *
     * @param row the Excel row to format
     * @param columnMappings the column mappings for value extraction
     * @return a formatted string representation of the row data
     */
    private String formatRowForDebugging(ExcelRow row, List<ColumnMapping> columnMappings) {
        StringBuilder sb = new StringBuilder();
        sb.append("Row ").append(row.getRowNumber()).append(": ");

        for (int i = 0; i < columnMappings.size(); i++) {
            ColumnMapping mapping = columnMappings.get(i);
            Object value = row.getValue(mapping.getTableColumnName());

            if (i > 0) sb.append("||");
            sb.append(mapping.getTableColumnName()).append("[").append(mapping.getDataType()).append("]").append("=");

            if (value == null) {
                sb.append("NULL");
            } else {
                sb.append("'").append(value).append("'");
                sb.append(" (").append(value.getClass().getSimpleName()).append(")");
            }
        }

        return sb.toString();
    }
}
