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

import com.krista.extensions.database.jdbc.model.ColumnMapping;
import org.jvnet.hk2.annotations.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Validates database table and column existence before attempting to load data.
 * Provides helpful error messages for missing tables or columns.
 */
@Service
public class DatabaseValidator {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseValidator.class);

    /**
     * Validates that the specified table exists and all mapped columns are present.
     * Performs case-insensitive column matching to handle different database conventions.
     *
     * @param connection the database connection to use for validation
     * @param tableName the name of the table to validate
     * @param columnMappings the list of column mappings to verify against the table
     * @throws SQLException if the table does not exist or any mapped columns are missing
     */
    public void validateTableAndColumns(Connection connection, String tableName,
                                        List<ColumnMapping> columnMappings) throws SQLException {

        logger.info("Validating table '{}' and {} column mappings", tableName, columnMappings.size());

        // Sanitize table name
        String sanitizedTableName = sanitizeIdentifier(tableName);

        // Check if table exists
        if (!tableExists(connection, sanitizedTableName)) {
            throw new SQLException("Table '" + tableName + "' does not exist in the database. Please verify the table name is correct and that the table has been created. Check for typos and ensure the table name matches exactly (case-sensitive in some databases).");
        }

        // Get all columns in the table
        Set<String> tableColumns = getTableColumns(connection, sanitizedTableName);

        // Validate each mapped column exists
        List<String> missingColumns = new ArrayList<>();
        for (ColumnMapping mapping : columnMappings) {
            logger.info("Validating table column by name[{}]", mapping.getTableColumnName());

            String columnName = sanitizeIdentifier(mapping.getTableColumnName());
            if (!tableColumns.contains(columnName.toLowerCase())) {
                missingColumns.add(mapping.getTableColumnName());
            }
        }

        if (!missingColumns.isEmpty()) {
            throw new SQLException("Column mapping error: The following columns do not exist in table '" + tableName + "': " +
                    missingColumns + ". Please update your column mappings to use valid column names. Available columns in the table are: " + tableColumns);
        }

        logger.info("Table and column validation successful for table '{}'", tableName);
    }

    /**
     * Checks if the table has a load identifier column for tracking batch loads.
     *
     * @param connection the database connection to use
     * @param tableName the name of the table to check
     * @param columnName the name of the load identifier column to look for
     * @return true if the column exists, false otherwise
     * @throws SQLException if there is an error accessing database metadata
     */
    public boolean hasLoadIdentifierColumn(Connection connection, String tableName, final String columnName) throws SQLException {
        String sanitizedTableName = sanitizeIdentifier(tableName);
        Set<String> tableColumns = getTableColumns(connection, sanitizedTableName);
        return tableColumns.contains(columnName);
    }

    /**
     * Validates that the specified table has the batch ID column.
     *
     * @param connection the database connection to use
     * @param tableName the name of the table to validate
     * @param batchIdColumn the name of the batch ID column to verify
     * @throws SQLException if the batch ID column does not exist in the table
     */
    public void validateBatchIdColumn(Connection connection, String tableName, String batchIdColumn) throws SQLException {
        logger.info("Validating batch ID column '{}' exists in table '{}'", batchIdColumn, tableName);

        String sanitizedTableName = sanitizeIdentifier(tableName);
        Set<String> tableColumns = getTableColumns(connection, sanitizedTableName);

        String sanitizedBatchIdColumn = sanitizeIdentifier(batchIdColumn);
        if (!tableColumns.contains(sanitizedBatchIdColumn.toLowerCase())) {
            throw new SQLException("Batch ID column '" + batchIdColumn + "' does not exist in table '" + tableName +
                    "'. Please add this column to your table or specify a different Batch ID column name. Available columns in the table are: " + tableColumns);
        }

        logger.info("Batch ID column validation successful for table '{}'", tableName);
    }

    /**
     * Checks if the table has the specified batch ID column for tracking loads.
     *
     * @param connection the database connection to use
     * @param tableName the name of the table to check
     * @param batchIdColumn the name of the batch ID column to look for
     * @return true if the batch ID column exists, false otherwise
     * @throws SQLException if there is an error accessing database metadata
     */
    public boolean hasBatchIdColumn(Connection connection, String tableName, String batchIdColumn) throws SQLException {
        String sanitizedTableName = sanitizeIdentifier(tableName);
        Set<String> tableColumns = getTableColumns(connection, sanitizedTableName);
        String sanitizedBatchIdColumn = sanitizeIdentifier(batchIdColumn);
        return tableColumns.contains(sanitizedBatchIdColumn.toLowerCase());
    }

    /**
     * Checks if a table exists in the database.
     * Tries multiple case variations to handle different database naming conventions.
     *
     * @param connection the database connection to use
     * @param tableName the name of the table to check
     * @return true if the table exists, false otherwise
     * @throws SQLException if there is an error accessing database metadata
     */
    private boolean tableExists(Connection connection, String tableName) throws SQLException {
        DatabaseMetaData metaData = connection.getMetaData();

        // Try different case variations since databases handle case differently
        String[] tableNameVariations = {
                tableName,
                tableName.toUpperCase(),
                tableName.toLowerCase()
        };

        for (String nameVariation : tableNameVariations) {
            try (ResultSet tables = metaData.getTables(null, null, nameVariation, new String[]{"TABLE"})) {
                if (tables.next()) {
                    logger.debug("Found table with name variation: {}", nameVariation);
                    return true;
                }
            }
        }

        return false;
    }

    /**
     * Retrieves all column names for a table in lowercase for case-insensitive comparison.
     * Tries multiple case variations of the table name to handle different database conventions.
     *
     * @param connection the database connection to use
     * @param tableName the name of the table to get columns for
     * @return a set of column names in lowercase
     * @throws SQLException if unable to retrieve column information
     */
    private Set<String> getTableColumns(Connection connection, String tableName) throws SQLException {
        Set<String> columns = new HashSet<>();
        DatabaseMetaData metaData = connection.getMetaData();

        // Try different case variations
        String[] tableNameVariations = {
                tableName,
                tableName.toUpperCase(),
                tableName.toLowerCase()
        };

        for (String nameVariation : tableNameVariations) {
            try (ResultSet columnSet = metaData.getColumns(null, null, nameVariation, null)) {
                while (columnSet.next()) {
                    String columnName = columnSet.getString("COLUMN_NAME");
                    if (columnName != null) {
                        columns.add(columnName.toLowerCase());
                    }
                }

                if (!columns.isEmpty()) {
                    logger.debug("Found {} columns for table '{}'", columns.size(), nameVariation);
                    break;
                }
            }
        }

        if (columns.isEmpty()) {
            throw new SQLException("Unable to retrieve column information for table '" + tableName + "'. Please verify the table exists and you have permission to access its metadata.");
        }

        return columns;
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
     * Retrieves detailed table information for debugging purposes.
     * Includes column count, load identifier presence, and column names.
     *
     * @param connection the database connection to use
     * @param tableName the name of the table to get information for
     * @param loadIdColumn the name of the load identifier column to check
     * @return a formatted string with table details, or an error message if retrieval fails
     */
    public String getTableInfo(Connection connection, String tableName, String loadIdColumn) {
        try {
            String sanitizedTableName = sanitizeIdentifier(tableName);
            Set<String> columns = getTableColumns(connection, sanitizedTableName);
            boolean hasLoadIdentifier = hasLoadIdentifierColumn(connection, tableName, loadIdColumn);

            return String.format("Table '%s': %d columns, load_identifier column: %s, columns: %s",
                    tableName, columns.size(), hasLoadIdentifier, columns);

        } catch (SQLException e) {
            return "Error getting table info: " + e.getMessage();
        }
    }
}
