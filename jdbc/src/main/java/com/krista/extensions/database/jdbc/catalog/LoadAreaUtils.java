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

package com.krista.extensions.database.jdbc.catalog;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.*;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.stream.Collectors;

import app.krista.ksdk.files.FileRepository;
import app.krista.model.base.File;
import com.krista.extensions.database.jdbc.JdbcAttributes;
import com.krista.extensions.database.jdbc.JdbcConnectionManager;
import com.krista.extensions.database.jdbc.excel.DatabaseWriter;
import com.krista.extensions.database.jdbc.excel.XlsParser;
import com.krista.extensions.database.jdbc.excel.XlsReader;
import com.krista.extensions.database.jdbc.streaming.StreamingExcelReader;
import com.krista.extensions.database.jdbc.streaming.StreamingConfig;
import com.krista.extensions.database.jdbc.model.ColumnMapping;
import com.krista.extensions.database.jdbc.model.ExcelRow;
import com.krista.extensions.database.jdbc.model.LoadResult;
import com.krista.extensions.database.jdbc.model.ChunkResult;
import com.krista.extensions.database.jdbc.config.ProcessingConstants;
import com.krista.extensions.database.jdbc.utils.ErrorHandlingUtils;
import com.krista.extensions.database.jdbc.utils.ConnectionUtils;
import com.krista.extensions.database.jdbc.utils.KristaMediaClient;
import com.krista.extensions.database.jdbc.utils.PerformanceMonitor;
import app.krista.extension.executor.ExtensionResponse;
import jakarta.persistence.criteria.CriteriaBuilder;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.eventusermodel.HSSFEventFactory;
import org.apache.poi.hssf.eventusermodel.HSSFRequest;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Utility class containing helper methods for LoadArea catalog request processing.
 * This class handles file validation, processing logic, and utility operations
 * to keep LoadArea focused only on the catalog request interface.
 */
public class LoadAreaUtils {
    
    private static final Logger logger = LoggerFactory.getLogger(LoadAreaUtils.class);
    
    /**
     * Validates all input parameters for the loadExcelSheetIntoTable request.
     * Performs comprehensive validation including file format, required fields,
     * and column mapping structure.
     *
     * @param excelFile the Excel file to validate
     * @param sheet the sheet name to validate
     * @param table the target table name to validate
     * @param mapping the column mapping list to validate
     * @throws IllegalArgumentException if any validation fails with a descriptive error message
     */
    public static void validateInputs(File excelFile, String sheet, String table, List<Map<String, Object>> mapping) {
        if (excelFile == null) {
            throw new IllegalArgumentException("Excel file is required. Please upload an Excel file (.xlsx or .xlsm format).");
        }

        // Note: File size validation would be done here if the File object had a size method
        // For now, we'll rely on the framework's file upload limits

        String fileExtension = getFileExtension(excelFile.getFileName());
        if (ProcessingConstants.FORMAT_UNKNOWN.equals(fileExtension)) {
            throw new IllegalArgumentException("Unsupported file format '" + excelFile.getFileName() + "'. Only .xlsx and .xlsm files are supported. " +
                                             "If you have a legacy .xls file, please convert it to .xlsx format using Excel or another spreadsheet application.");
        }

        if (sheet == null || sheet.trim().isEmpty()) {
            throw new IllegalArgumentException("Sheet name is required. Please specify which worksheet to load from the Excel file.");
        }

        if (table == null || table.trim().isEmpty()) {
            throw new IllegalArgumentException("Table name is required. Please specify the database table where data should be loaded.");
        }

        if (mapping == null || mapping.isEmpty()) {
            throw new IllegalArgumentException("Column mapping is required. Please define at least one mapping between Excel columns and database table columns.");
        }

        // Validate each mapping entry
        for (int i = 0; i < mapping.size(); i++) {
            Map<String, Object> map = mapping.get(i);
            if (map == null) {
                throw new IllegalArgumentException("Mapping entry " + (i + 1) + " is invalid. Please check your column mapping configuration.");
            }

            String excelColumn = (String) map.get("Excel Column Index");
            String tableColumn = (String) map.get("Table Column Name");

            if (excelColumn == null || excelColumn.trim().isEmpty()) {
                throw new IllegalArgumentException("Excel Column Index is required for mapping entry " + (i + 1) + ". Please specify which Excel column to map (e.g., 0 for column A, 1 for column B).");
            }

             if (tableColumn == null || tableColumn.trim().isEmpty()) {
                throw new IllegalArgumentException("Table Column Name is required for mapping entry " + (i + 1) + ". Please specify the database column name for this mapping.");
            }
        }
    }

    /**
     * Generates a unique load identifier for tracking a processing session.
     * The identifier combines a timestamp and a partial UUID for uniqueness.
     *
     * @return a unique load identifier in the format "LOAD_{timestamp}_{uuid-prefix}"
     */
    public static String generateLoadIdentifier() {
        return "LOAD_" + System.currentTimeMillis() + "_" + UUID.randomUUID().toString().substring(0, 8);
    }

    /**
     * Parses column mappings from the request format to internal ColumnMapping objects.
     * Filters out mappings without a Table Column Name as they are not intended for database insertion.
     *
     * @param mappingList the list of mapping configurations from the catalog request
     * @return a list of ColumnMapping objects for database column mapping
     */
    public static List<ColumnMapping> parseColumnMappings(List<Map<String, Object>> mappingList) {
        final List<ColumnMapping> mappings = new LinkedList<>();

        for(Map<String, Object> map:mappingList){
            //Ignoring mappings that are not supposed to go to db...
            if(!map.containsKey("Table Column Name") || StringUtils.isEmpty(map.get("Table Column Name").toString())){
                continue;
            }
            final ColumnMapping columnMapping = new ColumnMapping(
                    (String) map.get("Excel Column Index"),
                    (String) map.get("Table Column Name"),
                    (String) map.get("Excel Data Type")
            );
            mappings.add(columnMapping);
            logger.info("Added Mapping: {}", columnMapping);

        }
        return mappings;
    }

    /**
     * Obtains a database connection using the provided JDBC attributes.
     * Validates the attributes before attempting to establish a connection.
     *
     * @param jdbcAttributes the JDBC configuration attributes
     * @param connectionManager the connection manager to use for obtaining the connection
     * @return a valid database connection
     * @throws IllegalArgumentException if the JDBC configuration is invalid
     * @throws Exception if the connection cannot be established
     */
    public static Connection getConnectionFromExtensionConfig(JdbcAttributes jdbcAttributes,
                                                            JdbcConnectionManager connectionManager) throws Exception {
        if (!jdbcAttributes.isValid()) {
            throw new IllegalArgumentException("JDBC configuration is invalid: " + jdbcAttributes.getValidationError());
        }

        return connectionManager.getConnection(jdbcAttributes);
    }

    /**
     * Estimates the number of rows in an Excel file based on file size and format.
     * Uses heuristics with bytes-per-row estimates that vary by file format and column count.
     * Falls back to a conservative estimate of 5000 rows if estimation fails.
     *
     * @param excelFile the Excel file to estimate
     * @param columns the number of columns in the mapping (affects bytes-per-row calculation)
     * @return the estimated number of rows in the file
     */
    public static long estimateFileSize(File excelFile,final int columns) {
        try {
            // Get file size in bytes
            long fileSizeBytes = excelFile.getLength();

            // Check file format first
            String fileName = excelFile.getFileName();
            String fileExtension = getFileExtension(fileName);

            logger.debug("File analysis: {} ({} bytes, format: {})",
                        fileName, fileSizeBytes, fileExtension);

            // Estimate rows based on file size and format
            long estimatedRows;

            // Use centralized byte-per-row estimates
            int bytesPerRow = ProcessingConstants.getBytesPerRow(fileExtension, columns);
            estimatedRows = fileSizeBytes / bytesPerRow;

            // Apply reasonable bounds using centralized constants
            estimatedRows = ProcessingConstants.applyRowBounds(estimatedRows);

            logger.info("File size estimation: {} bytes → ~{} rows (format: {})",
                       fileSizeBytes, estimatedRows, fileExtension);

            return estimatedRows;

        } catch (Exception e) {
            logger.warn("Failed to estimate file size for {}: {}. Using default estimate.",
                       excelFile.getFileName(), e.getMessage());
            // Fallback to conservative estimate that won't trigger streaming
            return 5000;
        }
    }

    /**
     * Extracts the file extension from a filename.
     * Recognizes .xlsx, .xlsm, and .xls formats.
     *
     * @param fileName the filename to extract the extension from
     * @return the file extension (xlsx, xlsm, xls) or "unknown" if not recognized
     */
    public static String getFileExtension(String fileName) {
        if (fileName == null) return ProcessingConstants.FORMAT_UNKNOWN;
        String lowerFileName = fileName.toLowerCase();
        if (lowerFileName.endsWith("." + ProcessingConstants.FORMAT_XLSX)) return ProcessingConstants.FORMAT_XLSX;
        if (lowerFileName.endsWith("." + ProcessingConstants.FORMAT_XLSM)) return ProcessingConstants.FORMAT_XLSM;
        if (lowerFileName.endsWith("." + ProcessingConstants.FORMAT_XLS)) return ProcessingConstants.FORMAT_XLS;
        return ProcessingConstants.FORMAT_UNKNOWN;  // .xls files will return UNKNOWN
    }

    /**
     * Checks if the file format supports streaming processing.
     * Streaming is supported for xlsx, xlsm, and xls formats.
     *
     * @param fileExtension the file extension to check
     * @return true if the format supports streaming, false otherwise
     */
    public static boolean isStreamableFormat(String fileExtension) {
        // Use centralized format checking
        return ProcessingConstants.isStreamableFormat(fileExtension);
    }

    /**
     * Processes an XLS (legacy Excel) file and loads its data into a database table.
     * Uses chunk-based processing with formula evaluation support for memory efficiency.
     *
     * @param excelFile the XLS file to process
     * @param sheet the name of the sheet to read from
     * @param table the target database table name
     * @param columnMappings the column mapping configuration
     * @param loadIdentifier the batch identifier for tracking
     * @param loadIdColumn the database column for storing the batch identifier
     * @param hasHeaders whether the sheet has a header row
     * @param databaseWriter the writer for bulk database operations
     * @param jdbcAttributes the JDBC connection configuration
     * @param connectionManager the connection manager for database connections
     * @param fileRepository the file repository for accessing the file
     * @param skip the number of rows to skip from the beginning
     * @return an ExtensionResponse with the processing results
     * @throws Exception if file processing fails
     */
    public static ExtensionResponse  processXlsFile(File excelFile, String sheet,
                                                    String table, List<ColumnMapping> columnMappings,
                                                    String loadIdentifier, String loadIdColumn, Boolean hasHeaders,
                                                    DatabaseWriter databaseWriter,
                                                    JdbcAttributes jdbcAttributes,
                                                    JdbcConnectionManager connectionManager,
                                                    final FileRepository fileRepository,
                                                    final int skip) throws Exception {
        logger.info("Preparing to process for XLS file");
        // 2. Get optimal chunk size
        long estimatedRows = estimateFileSize(excelFile,columnMappings.size());
        int chunkSize = StreamingConfig.getOptimalChunkSize(estimatedRows);

        logger.info("Using chunk size: {} for estimated {} rows", chunkSize, estimatedRows); //using same chunk sizes as xlsx for now

        // 3. Initialize result aggregation
        LoadResult aggregatedResult = new LoadResult(loadIdentifier);

        final XlsReader.ChunkCallback chunkCallback = new XlsReader.ChunkCallback() {

            int chunkNumber = 0;

            @Override
            public void handleChunk(List<ExcelRow> chunk) {
                chunkNumber++;
                logger.info(ProcessingConstants.LOG_CHUNK_PROCESSING, chunkNumber, chunk.size());
                // Process this chunk with retry logic and connection resilience
                ChunkResult chunkResult = processChunk(chunk, table, columnMappings,
                        loadIdentifier, loadIdColumn, chunkNumber, databaseWriter,
                        jdbcAttributes, connectionManager);

                // Add chunk result to aggregated result
                aggregatedResult.addChunkResult(chunkResult);

                // Log progress with status indicator from constants
                String statusIcon = chunkResult.isSuccess() ? ProcessingConstants.STATUS_SUCCESS :
                        chunkResult.isPartial() ? ProcessingConstants.STATUS_WARNING : ProcessingConstants.STATUS_ERROR;

                logger.info("{} Completed chunk {}: {} successful, {} failed. Memory: {}",
                        statusIcon, chunkNumber, chunkResult.getSuccessfulRecords(),
                        chunkResult.getFailedRecords(), PerformanceMonitor.getMemoryUsageInfo());

                // Log retry information if chunk had issues
                if (!chunkResult.isSuccess() && !chunkResult.getErrors().isEmpty()) {
                    logger.debug("Chunk {} errors: {}", chunkNumber, chunkResult.getErrors());
                }
            }
        };

        //4. download xls file and run the xls read

        final Map<Integer,String> colMapsXls = new LinkedHashMap<>();
        for(int i=0;i<columnMappings.size();i++){
            colMapsXls.put(i, columnMappings.get(i).getTableColumnName());
        }

        final java.io.File xlsXFile = new KristaMediaClient(fileRepository).toJavaFile(excelFile);
        processXlsFileWithFormulas(xlsXFile,sheet,colMapsXls,skip,chunkCallback,chunkSize);

        // 5. Set final status and return result with detailed summary
        aggregatedResult.setFinalStatus();

        // Generate processing summary
        int totalChunks = aggregatedResult.getProcessedChunks();
        int totalRecords = aggregatedResult.getTotalRecords();
        int successfulRecords = aggregatedResult.getSuccessfulRecords();
        int failedRecords = totalRecords - successfulRecords;

        // Count successful vs failed chunks
        long successfulChunks = aggregatedResult.getChunkResults().stream()
                .mapToLong(chunk -> chunk.isSuccess() ? 1 : 0).sum();
        long failedChunks = totalChunks - successfulChunks;

        logger.info("🎯 STREAMING PROCESSING COMPLETED:");
        logger.info("   📊 Chunks: {} total, {} successful, {} failed", totalChunks, successfulChunks, failedChunks);
        logger.info("   📈 Records: {} total, {} successful, {} failed", totalRecords, successfulRecords, failedRecords);
        logger.info("   💾 Memory: {}", PerformanceMonitor.getMemoryUsageInfo());

        if (failedChunks > 0) {
            logger.warn("⚠️  {} chunks failed - check logs for connection issues", failedChunks);

            // Log failed chunk details for debugging
            aggregatedResult.getChunkResults().stream()
                    .filter(chunk -> !chunk.isSuccess())
                    .forEach(chunk -> logger.warn("   Failed chunk {}: rows {}-{}, errors: {}",
                            chunk.getChunkNumber(), chunk.getStartRow(), chunk.getEndRow(),
                            chunk.getErrors()));
        }

        return aggregatedResult.toExtensionResponse();


    }

    /**
     * Processes an XLS file using event-based streaming (HSSF Event API).
     * This method is more memory-efficient but does not evaluate formulas.
     *
     * @param excelFile the local XLS file to process
     * @param sheet the name of the sheet to read
     * @param colMapping the column index to column name mapping
     * @param skip the number of rows to skip
     * @param callback the callback to invoke for each chunk of rows
     * @param chunkSize the number of rows per chunk
     * @throws Exception if file processing fails
     */
    protected static void processXlsFile(java.io.File excelFile, String sheet,
                                                    final Map<Integer,String> colMapping,
                                                    int skip,
                                                    final XlsReader.ChunkCallback callback,
                                                    final Integer chunkSize) throws Exception {
        logger.info("Start processing xls file.");

        FileInputStream in = new FileInputStream(excelFile);
        POIFSFileSystem fs = new POIFSFileSystem(in);


        HSSFRequest request = new HSSFRequest();
        XlsReader listener = new XlsReader(chunkSize,callback, sheet, skip,colMapping);
        request.addListenerForAllRecords(listener);
        HSSFEventFactory factory = new HSSFEventFactory();
        factory.processWorkbookEvents(request, fs);

    }

    /**
     * Processes an XLS file with formula evaluation support.
     * Uses XlsParser which evaluates formulas before extracting cell values.
     *
     * @param excelFile the local XLS file to process
     * @param sheetName the name of the sheet to read
     * @param colMapping the column index to column name mapping
     * @param skip the number of rows to skip
     * @param callback the callback to invoke for each chunk of rows
     * @param chunkSize the number of rows per chunk
     * @throws Exception if file processing or formula evaluation fails
     */
    protected static void processXlsFileWithFormulas(java.io.File excelFile, String sheetName,
                                                   final Map<Integer,String> colMapping,
                                                   int skip,
                                                   final XlsReader.ChunkCallback callback,
                                                   final Integer chunkSize) throws Exception {

        logger.info("Start processing xls file with formula evaluation.");

        final XlsParser parser = new XlsParser(excelFile,sheetName,chunkSize,callback,skip,colMapping);
        parser.parse();


    }



    /**
     * Processes large XLSX/XLSM files using streaming approach for memory efficiency.
     * Uses chunk-based processing with automatic chunk size optimization based on file size.
     * Implements retry logic with exponential backoff for connection resilience.
     *
     * @param excelFile the Excel file to process
     * @param sheet the name of the sheet to read from
     * @param table the target database table name
     * @param columnMappings the column mapping configuration
     * @param loadIdentifier the batch identifier for tracking
     * @param loadIdColumn the database column for storing the batch identifier
     * @param hasHeaders whether the sheet has a header row to skip
     * @param streamingExcelReader the streaming reader for memory-efficient file processing
     * @param databaseWriter the writer for bulk database operations
     * @param jdbcAttributes the JDBC connection configuration
     * @param connectionManager the connection manager for database connections
     * @return an ExtensionResponse with the processing results
     * @throws Exception if file processing fails
     */
    public static ExtensionResponse processLargeFileWithStreaming(File excelFile, String sheet,
                                                                String table, List<ColumnMapping> columnMappings,
                                                                String loadIdentifier, String loadIdColumn, Boolean hasHeaders,
                                                                StreamingExcelReader streamingExcelReader,
                                                                DatabaseWriter databaseWriter,
                                                                JdbcAttributes jdbcAttributes,
                                                                JdbcConnectionManager connectionManager) throws Exception {

        logger.info("Starting streaming processing for large file");

        // 1. Lightweight file validation
        streamingExcelReader.validateExcelFileFormat(excelFile, sheet);

        // 2. Get optimal chunk size
        long estimatedRows = estimateFileSize(excelFile,columnMappings.size());
        int chunkSize = StreamingConfig.getOptimalChunkSize(estimatedRows);
        logger.info("Using chunk size: {} for estimated {} rows", chunkSize, estimatedRows);

        // 3. Initialize result aggregation
        LoadResult aggregatedResult = new LoadResult(loadIdentifier);

        // 4. Process file in chunks
        try {
            Iterator<List<ExcelRow>> chunks = streamingExcelReader.streamExcelFile(
                excelFile, sheet, hasHeaders, columnMappings, chunkSize);

            int chunkNumber = 0;

            while (chunks.hasNext()) {
                List<ExcelRow> chunk = chunks.next();
                chunkNumber++;

                logger.info(ProcessingConstants.LOG_CHUNK_PROCESSING, chunkNumber, chunk.size());

                // Process this chunk with retry logic and connection resilience
                ChunkResult chunkResult = processChunk(chunk, table, columnMappings,
                                                     loadIdentifier, loadIdColumn, chunkNumber, databaseWriter,
                                                     jdbcAttributes, connectionManager);

                // Add chunk result to aggregated result
                aggregatedResult.addChunkResult(chunkResult);

                // Log progress with status indicator from constants
                String statusIcon = chunkResult.isSuccess() ? ProcessingConstants.STATUS_SUCCESS :
                                  chunkResult.isPartial() ? ProcessingConstants.STATUS_WARNING : ProcessingConstants.STATUS_ERROR;

                logger.info("{} Completed chunk {}: {} successful, {} failed. Memory: {}",
                           statusIcon, chunkNumber, chunkResult.getSuccessfulRecords(),
                           chunkResult.getFailedRecords(), PerformanceMonitor.getMemoryUsageInfo());

                // Log retry information if chunk had issues
                if (!chunkResult.isSuccess() && !chunkResult.getErrors().isEmpty()) {
                    logger.debug("Chunk {} errors: {}", chunkNumber, chunkResult.getErrors());
                }
            }

            // 5. Set final status and return result with detailed summary
            aggregatedResult.setFinalStatus();

            // Generate processing summary
            int totalChunks = aggregatedResult.getProcessedChunks();
            int totalRecords = aggregatedResult.getTotalRecords();
            int successfulRecords = aggregatedResult.getSuccessfulRecords();
            int failedRecords = totalRecords - successfulRecords;

            // Count successful vs failed chunks
            long successfulChunks = aggregatedResult.getChunkResults().stream()
                    .mapToLong(chunk -> chunk.isSuccess() ? 1 : 0).sum();
            long failedChunks = totalChunks - successfulChunks;

            logger.info("🎯 STREAMING PROCESSING COMPLETED:");
            logger.info("   📊 Chunks: {} total, {} successful, {} failed", totalChunks, successfulChunks, failedChunks);
            logger.info("   📈 Records: {} total, {} successful, {} failed", totalRecords, successfulRecords, failedRecords);
            logger.info("   💾 Memory: {}", PerformanceMonitor.getMemoryUsageInfo());

            if (failedChunks > 0) {
                logger.warn("⚠️  {} chunks failed - check logs for connection issues", failedChunks);

                // Log failed chunk details for debugging
                aggregatedResult.getChunkResults().stream()
                    .filter(chunk -> !chunk.isSuccess())
                    .forEach(chunk -> logger.warn("   Failed chunk {}: rows {}-{}, errors: {}",
                            chunk.getChunkNumber(), chunk.getStartRow(), chunk.getEndRow(),
                            chunk.getErrors()));
            }

            return aggregatedResult.toExtensionResponse();

        } catch (Exception e) {
            logger.error("Streaming processing failed: {}", e.getMessage(), e);
            throw e;
        }
    }

    /**
     * Processes a single chunk of Excel rows with retry logic and connection resilience.
     * Implements exponential backoff for connection-related errors with up to 3 retry attempts.
     * Each attempt uses a fresh database connection to handle transient connection issues.
     *
     * @param chunk the list of Excel rows to process
     * @param table the target database table name
     * @param columnMappings the column mapping configuration
     * @param loadIdentifier the batch identifier for tracking
     * @param loadIdColumn the database column for storing the batch identifier
     * @param chunkNumber the sequential chunk number for logging and tracking
     * @param databaseWriter the writer for bulk database operations
     * @param jdbcAttributes the JDBC connection configuration
     * @param connectionManager the connection manager for database connections
     * @return a ChunkResult containing success/failure counts and any error details
     */
    public static ChunkResult processChunk(List<ExcelRow> chunk, String table, List<ColumnMapping> columnMappings,
                                         String loadIdentifier, String loadIdColumn, int chunkNumber, DatabaseWriter databaseWriter,
                                         JdbcAttributes jdbcAttributes, JdbcConnectionManager connectionManager) {

        int startRow = chunk.isEmpty() ? 0 : chunk.get(0).getRowNumber();
        int endRow = chunk.isEmpty() ? 0 : chunk.get(chunk.size() - 1).getRowNumber();

        ChunkResult chunkResult = new ChunkResult(chunkNumber, startRow, endRow, loadIdentifier);

        if (chunk.isEmpty()) {
            chunkResult.setFinalCounts(0, 0);
            chunkResult.setFinalStatus();
            return chunkResult;
        }

        long chunkStartTime = System.currentTimeMillis();

        // Retry configuration
        int maxRetries = 3;
        int baseRetryDelay = 1000; // Start with 1 second

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                logger.debug("Processing chunk {} (attempt {} of {})", chunkNumber, attempt, maxRetries);

                // Get fresh connection for each attempt
                Connection chunkConnection = connectionManager.getConnection(jdbcAttributes);

                try {
                    // Validate connection is alive before processing
                    if (!isConnectionValid(chunkConnection)) {
                        throw new SQLException("Connection validation failed - connection is not valid");
                    }

                    // Process chunk with existing DatabaseWriter
                    LoadResult chunkLoadResult = databaseWriter.writeBulkData(chunk, table, columnMappings,
                                                                            loadIdentifier,loadIdColumn, chunkConnection);

                    // Success! Transfer results from LoadResult to ChunkResult
                    chunkResult.setFinalCounts(chunkLoadResult.getTotalRecords(), chunkLoadResult.getSuccessfulRecords());

                    // Add any failed records
                    if (chunkLoadResult.getFailedRecords() != null) {
                        for (Map<String, Object> failedRecord : chunkLoadResult.getFailedRecords()) {
                            Object rowNum = failedRecord.get("Row Number");
                            Object reason = failedRecord.get("Reason");
                            chunkResult.addFailedRecord(
                                rowNum instanceof Number ? ((Number) rowNum).intValue() : 0,
                                reason != null ? reason.toString() : "Unknown error"
                            );
                        }
                    }

                    chunkResult.setFinalStatus();

                    long processingTime = System.currentTimeMillis() - chunkStartTime;
                    logger.debug("Chunk {} succeeded on attempt {} in {} ms", chunkNumber, attempt, processingTime);

                    return chunkResult; // Success - return immediately

                } finally {
                    ConnectionUtils.closeConnectionSafely(chunkConnection, "chunk " + chunkNumber, logger);
                }

            } catch (Exception e) {
                boolean isConnectionError = ErrorHandlingUtils.isConnectionError(e);
                String errorType = ErrorHandlingUtils.categorizeError(e);

                logger.warn("Chunk {} attempt {} failed ({}): {}", chunkNumber, attempt, errorType, e.getMessage());

                if (attempt < maxRetries && isConnectionError) {
                    // Only retry for connection-related errors
                    int retryDelay = baseRetryDelay * (int) Math.pow(2, attempt - 1); // Exponential backoff
                    logger.info("Retrying chunk {} in {} ms (attempt {} of {})", chunkNumber, retryDelay, attempt + 1, maxRetries);

                    try {
                        Thread.sleep(retryDelay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        logger.warn("Retry delay interrupted for chunk {}", chunkNumber);
                        break;
                    }
                } else {
                    // Final attempt failed or non-retryable error
                    logger.error("Chunk {} failed permanently after {} attempts: {}", chunkNumber, attempt, e.getMessage());
                    chunkResult.addError("Chunk processing failed after " + attempt + " attempts: " + e.getMessage());
                    chunkResult.setFinalCounts(chunk.size(), 0); // All failed
                    chunkResult.setFinalStatus();

                    long processingTime = System.currentTimeMillis() - chunkStartTime;
                    logger.debug("Chunk {} failed permanently in {} ms", chunkNumber, processingTime);

                    return chunkResult;
                }
            }
        }

        // Should not reach here, but handle gracefully
        logger.error("Unexpected end of retry loop for chunk {}", chunkNumber);
        chunkResult.addError("Unexpected retry loop termination");
        chunkResult.setFinalCounts(chunk.size(), 0);
        chunkResult.setFinalStatus();
        return chunkResult;
    }

    /**
     * Validates if a database connection is alive and usable.
     * Performs both a closed check and a validity test with a 5-second timeout.
     *
     * @param connection the database connection to validate
     * @return true if the connection is valid and usable, false otherwise
     */
    public static boolean isConnectionValid(Connection connection) {
        try {
            // Check if connection is closed
            if (connection == null || connection.isClosed()) {
                return false;
            }

            // Test connection with a quick query (5 second timeout)
            return connection.isValid(5);

        } catch (SQLException e) {
            logger.debug("Connection validation failed: {}", e.getMessage());
            return false;
        }
    }
}
