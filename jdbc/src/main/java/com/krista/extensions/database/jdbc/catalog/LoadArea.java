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

import app.krista.extension.executor.ExtensionResponse;
import app.krista.extension.impl.anno.Attribute;
import app.krista.extension.impl.anno.CatalogRequest;
import app.krista.extension.impl.anno.Domain;
import app.krista.extension.impl.anno.Field;
import app.krista.extensions.util.EventHandler;
import app.krista.ksdk.files.FileRepository;
import app.krista.model.base.File;
import app.krista.model.base.FreeForm;
import com.krista.extensions.database.jdbc.JdbcAttributes;
import com.krista.extensions.database.jdbc.JdbcConnectionManager;
import com.krista.extensions.database.jdbc.catalog.extresp.ExtensionResponseFactory;
import com.krista.extensions.database.jdbc.config.ProcessingConstants;
import com.krista.extensions.database.jdbc.excel.DatabaseValidator;
import com.krista.extensions.database.jdbc.excel.DatabaseWriter;
import com.krista.extensions.database.jdbc.model.ColumnMapping;
import com.krista.extensions.database.jdbc.service.MappingService;
import com.krista.extensions.database.jdbc.streaming.StreamingExcelReader;
import com.kristasoft.common.holders.ThreadLocalProxy;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static com.krista.extensions.database.jdbc.catalog.LoadAreaUtils.estimateFileSize;


@Domain(id = "catEntryDomain_a2bb0076-6ba7-411c-b3a8-c6a7f9974627",
        name = "Data Storage",
        ecosystemId = "catEntryEcosystem_84b53163-327b-4b1b-8c96-9334d292f9f5",
        ecosystemName = "Essentials",
        ecosystemVersion = "bf3da414-ec55-45a6-aa42-fa7d44204809")
public class LoadArea {

    private static final Logger logger = LoggerFactory.getLogger(LoadArea.class);
    private static final long MAX_FILE_SIZE_BYTES = 50 * 1024 * 1024; // 50MB

    private final JdbcAttributes jdbcAttributes;
    private final JdbcConnectionManager connectionManager;

    private final StreamingExcelReader streamingExcelReader;
    private final DatabaseValidator databaseValidator;
    private final DatabaseWriter databaseWriter;
    private final MappingService mappingService;

    private final EventHandler handler;

    private final FileRepository fileRepository;

    @Inject
    public LoadArea(JdbcAttributes jdbcAttributes, JdbcConnectionManager connectionManager,
                    StreamingExcelReader streamingExcelReader,
                    DatabaseValidator databaseValidator, DatabaseWriter databaseWriter,
                    MappingService mappingService, EventHandler handler, FileRepository fileRepository) {
        this.jdbcAttributes = jdbcAttributes;
        this.connectionManager = connectionManager;
        this.streamingExcelReader = streamingExcelReader;
        this.databaseValidator = databaseValidator;
        this.databaseWriter = databaseWriter;
        this.mappingService = mappingService;

        this.handler = handler;
        this.fileRepository = fileRepository;
    }

    /**
     * Retrieves predefined column mapping configuration for testing purposes.
     * Returns mapping data based on the selected sheet type (Stock Status, SCM Report, or CRP).
     *
     * @param sheetName the name of the sheet type to get mapping for
     * @return an ExtensionResponse containing the mapping array or an error response if mapping retrieval fails
     */
    @CatalogRequest(
            id = "localDomainRequest_89bc01b5-efb8-4f79-94a1-38f2d9fccc34",
            name = "Get Mapping for testing",
            description = "Get Column Mapping Array (Will delete this later)",
            area = "Load",
            type = CatalogRequest.Type.CHANGE_SYSTEM)
    @Field.Desc(name = "Mapping", type = "[ { Excel Column Index: Text, Table Column Name: Text, Excel Data Type: Text } ]", required = false)
    public ExtensionResponse getMappingForTesting(
            @Field.PickOne(name = "Sheet Name", values = {"Stock Status", "SCM Report", "CRP"}, required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String sheetName) {
        logger.info("Returning test mapping data for sheet: {}", sheetName);

        try {
            // Get the mapping data from MappingService based on sheet type
            List<Map<String, Object>> mappingData = mappingService.getMappingForSheet(sheetName);

            // Create successful response using ExtensionResponseFactory
            Map<String, Object> responseData = new java.util.HashMap<>();
            responseData.put("Mapping", mappingData);

            logger.info("Successfully returned {} mapping entries for sheet: {}", mappingData.size(), sheetName);
            return ExtensionResponseFactory.create(responseData);

        } catch (Exception e) {
            logger.error("Failed to create test mapping data for sheet: {}", sheetName, e);
            return ExtensionResponseFactory.create(e, "Failed to create test mapping: " + e.getMessage(),
                    ExtensionResponse.Error.ExceptionType.SYSTEM_ERROR);
        }
    }

    /**
     * Loads data from an Excel file into a database table synchronously.
     * Validates inputs, parses column mappings, validates table structure,
     * and processes the file using streaming for memory efficiency.
     * Supports .xlsx, .xlsm, and .xls file formats.
     *
     * @param excelFile the Excel file to load data from
     * @param sheet the name of the sheet within the Excel file to process
     * @param table the target database table name
     * @param mapping the column mapping configuration defining Excel to database column relationships
     * @param batchId the batch identifier to associate with all loaded records
     * @param batchIdColname the database column name for storing the batch identifier
     * @param hasHeaders whether the Excel sheet has a header row to skip
     * @param skip the number of additional rows to skip from the beginning
     * @return an ExtensionResponse with Result (Success/Partial/Failure), Message, and Failed Records
     */
    @CatalogRequest(
            id = "localDomainRequest_6d4d6ce2-e61e-4fe4-84cd-e8488f279f6d",
            name = "Load Excel Sheet into Table",
            description = "Insert the provided from the excel file into the table mapping the excel columns to the table columns as per the provided mapping list taking into account if the sheet has headers or not and adding the load identifier into each record in the load identifier column. Returning an id that can be used in correclated wait for event request to be notified when the load has been completed",
            area = "Load",
            type = CatalogRequest.Type.CHANGE_SYSTEM)
    @Field.PickOne(name = "Result", values = {"Success", "Partial", "Failure"}, required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    @Field.Desc(name = "Failed Records", type = "[ { Row Number: Number, Reason: Paragraph } ]", required = false)
    public ExtensionResponse loadExcelSheetIntoTable(
            @Field.File(name = "Excel File", multipleFileUpload = false, required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) File excelFile,
            @Field.Text(name = "Sheet", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String sheet,
            @Field.Text(name = "Table", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String table,
            @Field.Desc(name = "Mapping", type = "[ { Excel Column Index: Text, Table Column Name: Text, Excel Data Type: Text } ]", required = true) List<Map<String, Object>> mapping,
            @Field.Text(name = "Batch Id", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String batchId,
            @Field.Text(name = "Batch Id Column Name", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String batchIdColname,
            @Field.Boolean(name = "Has Headers", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) Boolean hasHeaders,
            @Field(name = "Index", type = "Number", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) Double skip) {

        String loadIdentifier = null;
        Connection connection = null;

        try {
            // 1. Input Validation
            LoadAreaUtils.validateInputs(excelFile, sheet, table, mapping);

            // 2. Generate unique load identifier
            //loadIdentifier = LoadAreaUtils.generateLoadIdentifier();

            // 3. Parse column mappings
            List<ColumnMapping> columnMappings = LoadAreaUtils.parseColumnMappings(mapping);

            // 4. Get database connection for validation (will be refreshed during writing)
            connection = LoadAreaUtils.getConnectionFromExtensionConfig(jdbcAttributes, connectionManager);

            // 5. Validate table and columns exist
            databaseValidator.validateTableAndColumns(connection, table, columnMappings);

            // 6. Validate that the table has the specified batch ID column
            databaseValidator.validateBatchIdColumn(connection, table, batchIdColname);

            // 6. Determine processing approach based on file size and format
            long estimatedRows = estimateFileSize(excelFile, columnMappings.size());
            String fileName = excelFile.getFileName();
            String fileExtension = LoadAreaUtils.getFileExtension(fileName);

            logger.info(ProcessingConstants.LOG_FILE_ANALYSIS, estimatedRows, fileExtension);

            // Decision logic: Use streaming for all supported formats (better memory handling)
            boolean shouldUseStreaming = LoadAreaUtils.isStreamableFormat(fileExtension); // Force streaming for all streamable formats

            if (shouldUseStreaming) {
                // Use streaming approach for supported formats
                logger.info(ProcessingConstants.LOG_STREAMING_START, fileExtension, estimatedRows);
                if (ProcessingConstants.FORMAT_XLS.equals(fileExtension)) {
                    logger.info("Stream file as XLS");
                    return LoadAreaUtils.processXlsFile(excelFile, sheet, table, columnMappings,
                            batchId, batchIdColname, hasHeaders, databaseWriter, jdbcAttributes, connectionManager, fileRepository, skip.intValue());
                } else {
                    //TODO include Skip for streaming XLSX.
                    logger.info("Stream file as XLSX");
                    return LoadAreaUtils.processLargeFileWithStreaming(excelFile, sheet, table, columnMappings, batchId, batchIdColname, hasHeaders, streamingExcelReader, databaseWriter, jdbcAttributes, connectionManager);
                }
            } else {
                // Reject unsupported formats
                throw new IllegalArgumentException("Unsupported file format: " + fileExtension +
                        ". Only .xlsx, .xlsm, and .xls files are supported. Please ensure your file has a valid Excel extension.");
            }

        } catch (Exception e) {
            logger.error("Excel load failed for load identifier: " + loadIdentifier, e);

            // Return error response using ExtensionResponseFactory
            return ExtensionResponseFactory.create(e, "Load failed: " + e.getMessage(),
                    ExtensionResponse.Error.ExceptionType.SYSTEM_ERROR);

        } finally {
            // Clean up validation connection (write operations use their own connections)
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    logger.warn("Failed to close validation connection", e);
                }
            }
        }
    }


    /**
     * Loads data from an Excel file into a database table asynchronously.
     * Spawns a background thread to perform the load operation and immediately returns
     * the batch identifier. Use the "When Load Excel Sheet Completes" request to wait
     * for the operation to finish.
     *
     * @param excel the Excel file to load data from
     * @param sheet the name of the sheet within the Excel file to process
     * @param table the target database table name
     * @param mapping the column mapping configuration defining Excel to database column relationships
     * @param hasHeaders whether the Excel sheet has a header row to skip
     * @param loadIdentifier the batch identifier for tracking and event correlation
     * @param loadIdentifierColumn the database column name for storing the batch identifier
     * @param skip the number of additional rows to skip from the beginning
     * @return an ExtensionResponse containing the Batch Identifier for event correlation
     */
    @CatalogRequest(
            id = "localDomainRequest_b9cf52e4-c1ea-4164-9cff-cf66f8ea0e38",
            name = "Load Excel Sheet into Table Async",
            description = "Insert the provided from the excel file into the table mapping the excel columns to the table columns as per the provided mapping list taking into account if the sheet has headers or not and adding the load identifier into each record in the load identifier column. Returning an id that can be used in correclated wait for event request to be notified when the load has been completed",
            area = "Load",
            type = CatalogRequest.Type.CHANGE_SYSTEM)
    @Field(name = "Batch Identifier", type = "Identifier", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    public ExtensionResponse loadExcelSheetIntoTableAsync(
            @Field.File(name = "Excel", multipleFileUpload = false, required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) File excel,
            @Field.Text(name = "Sheet", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String sheet,
            @Field.Text(name = "Table", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String table,
            @Field.Desc(name = "Mapping", type = "[ { Excel Column Index: Text, Table Column Name: Text, Excel Data Type: Text } ]", required = true) List<Map<String, Object>> mapping,
            @Field.Boolean(name = "Has Headers", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) Boolean hasHeaders,
            @Field(name = "Batch Identifier", type = "Identifier", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String loadIdentifier,
            @Field.Text(name = "Batch Identifier Column", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String loadIdentifierColumn,
            @Field(name = "Index", type = "Number", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) final Double skip) {

        final Map<Class<?>, Object> threadlocals = ThreadLocalProxy.getAll();
        new Thread(() -> {
            try {

                ThreadLocalProxy.setAll(threadlocals);

                logger.info("Launching load excel table.");
                final ExtensionResponse extensionResponse = this.loadExcelSheetIntoTable(excel, sheet, table, mapping, loadIdentifier, loadIdentifierColumn, hasHeaders, skip);
                logger.info("Load excel table done..");

                final Map<String, Object> response = new HashMap<>(extensionResponse.getResponseValue());
                final FreeForm ff = new FreeForm();
                ff.put("Result", "Text", response.get("Result"));
                ff.put("Message", "Text", response.get("Message"));
                //ff.put("","",response.get("")); // TODO Failed records


                logger.info("Raising Event for batch id: {}", loadIdentifier);

                this.handler.handleEvent(loadIdentifier, ff);


            } catch (Throwable t) {

                logger.info("Failed to complete async loading of excel file into table. Excel: {}, Sheet: {}, Table: {}, Has Headers: {}, Batch id:{}, Batch Id Col: {}",
                        excel.getFileName(),
                        sheet,
                        table,
                        hasHeaders,
                        loadIdentifier,
                        loadIdentifierColumn);

                final FreeForm ff = new FreeForm();
                ff.put("Result", "Text", "Failure");
                ff.put("Message", "Text", String.format("Excel data loading failed. Please check the file format, column mappings, and database connection. Error: %s", t.getMessage()));
                this.handler.handleEvent(loadIdentifier, ff);

            }

        }).start();

        return new ExtensionResponse(ExtensionResponse.Result.SUCCESS, Map.of("Batch Identifier", loadIdentifier), null, null, null);
    }

    /**
     * Waits for an asynchronous Excel load operation to complete.
     * This is a correlated wait-for-event request that matches events by batch identifier.
     *
     * @param eventName the name of the received event
     * @param eventData the data payload from the event containing Result and Message
     * @param batchIdentifier the batch identifier to correlate with the async load operation
     * @return an ExtensionResponse with the load operation results when the matching event is received
     * @throws IllegalArgumentException if the event name does not match the expected batch identifier
     */
    @CatalogRequest(
            id = "localDomainRequest_69721d45-0cd6-4815-ac9e-43fc9b2789c1",
            name = "When Load Excel Sheet Completes",
            description = "Request Description",
            area = "Load",
            type = CatalogRequest.Type.WAIT_FOR_EVENT)
    @Field.PickOne(name = "Result", values = {"Success", "Partial", "Failure"}, required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    @Field.Desc(name = "Failed Records", type = "[ { Row Number: Number, Reason: Paragraph } ]", required = false)
    public ExtensionResponse whenLoadExcelSheetCompletes(
            @Field(name = "eventName", type = "Text") String eventName,
            @Field(name = "eventData", type = "FreeForm") FreeForm eventData,
            @Field(name = "Batch Identifier", type = "Identifier", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String batchIdentifier) {

        if (eventName.equals(batchIdentifier)) {
            logger.info("Triggering for batch id: {}", batchIdentifier);
            return new ExtensionResponse(ExtensionResponse.Result.SUCCESS, eventData, null, null, null);
        }
        throw new IllegalArgumentException("Ignoring event");

    }
}
