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

package com.krista.extensions.database.jdbc.streaming;

import app.krista.ksdk.files.FileHandle;
import app.krista.ksdk.files.FileRepository;
import com.github.pjfanning.xlsx.StreamingReader;
import com.krista.extensions.database.jdbc.model.ColumnMapping;
import com.krista.extensions.database.jdbc.model.ExcelRow;
import org.apache.poi.ss.usermodel.*;
import org.jvnet.hk2.annotations.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 * Streaming Excel reader that processes large Excel files in chunks to avoid memory issues.
 * Uses the same data type conversion logic as the regular ExcelReader but processes data in chunks.
 */
@Service
public class StreamingExcelReader {
    private static final Logger logger = LoggerFactory.getLogger(StreamingExcelReader.class);

    private final FileRepository fileRepository;

    @Inject
    public StreamingExcelReader(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    /**
     * Performs lightweight validation of Excel file format without loading data.
     * Uses minimal memory by caching only 1 row with a small buffer.
     *
     * @param excelFile the Excel file to validate
     * @param sheetName the name of the sheet to verify exists
     * @throws Exception if the file is corrupted, password-protected, or the sheet is not found
     */
    public void validateExcelFileFormat(app.krista.model.base.File excelFile, String sheetName) throws Exception {
        if (excelFile == null) {
            throw new IllegalArgumentException("Excel file is required. Please upload an Excel file to proceed.");
        }

        try (FileHandle fileHandle = fileRepository.getFile(excelFile);
             InputStream inputStream = fileHandle.getContent();
             Workbook workbook = StreamingReader.builder()
                     .rowCacheSize(1)    // Only cache 1 row for validation
                     .bufferSize(1024)   // Small buffer for validation
                     .open(inputStream)) {

            // Try to get the specified sheet
            Sheet sheet = getSheet(workbook, sheetName);

            logger.info("Excel file format validation successful. Sheet '{}' found", sheet.getSheetName());

        } catch (IOException e) {
            throw new Exception("Unable to read Excel file. The file may be corrupted, password-protected, or in an unsupported format. Error: " + e.getMessage(), e);
        }
    }

    /**
     * Streams an Excel file and returns an iterator of row chunks for memory-efficient processing.
     * Each chunk contains up to chunkSize rows.
     *
     * @param excelFile the Excel file to stream
     * @param sheetName the name of the sheet to read from
     * @param hasHeaders whether the sheet has a header row to skip
     * @param columnMappings the column mapping configuration
     * @param chunkSize the maximum number of rows per chunk
     * @return an iterator that yields chunks of ExcelRow objects
     * @throws Exception if the file cannot be read or the sheet is not found
     */
    public Iterator<List<ExcelRow>> streamExcelFile(app.krista.model.base.File excelFile, String sheetName,
                                                    boolean hasHeaders, List<ColumnMapping> columnMappings,
                                                    int chunkSize) throws Exception {

        logger.info("Starting streaming read of Excel file: {}, sheet: {}, hasHeaders: {}, chunkSize: {}",
                excelFile.getFileName(), sheetName, hasHeaders, chunkSize);

        return new ExcelChunkIterator(excelFile, sheetName, hasHeaders, columnMappings, chunkSize);
    }

    /**
     * Retrieves a sheet by name with fallback to the first sheet if not found.
     *
     * @param workbook the workbook to search
     * @param sheetName the name of the sheet to find
     * @return the requested sheet or the first sheet as fallback
     * @throws Exception if the workbook contains no sheets
     */
    private Sheet getSheet(Workbook workbook, String sheetName) throws Exception {
        Sheet sheet = null;

        if (sheetName != null && !sheetName.trim().isEmpty()) {
            sheet = workbook.getSheet(sheetName.trim());
        }

        if (sheet == null) {
            // Fallback to first sheet
            if (workbook.getNumberOfSheets() > 0) {
                sheet = workbook.getSheetAt(0);
                logger.info("Sheet '{}' not found, using first sheet: '{}'", sheetName, sheet.getSheetName());
            } else {
                throw new Exception("The Excel file contains no worksheets. Please upload a valid Excel file with at least one worksheet.");
            }
        }

        return sheet;
    }

    /**
     * Iterator implementation for chunked Excel processing
     */
    private class ExcelChunkIterator implements Iterator<List<ExcelRow>> {
        private final app.krista.model.base.File excelFile;
        private final String sheetName;
        private final boolean hasHeaders;
        private final List<ColumnMapping> columnMappings;
        private final int chunkSize;

        private Workbook workbook;
        private Sheet sheet;
        private Iterator<Row> rowIterator;
        private FileHandle fileHandle;
        private InputStream inputStream;

        private int currentRowIndex = 0;
        private int processedRows = 0;
        private boolean hasNext = true;
        private boolean initialized = false;

        public ExcelChunkIterator(app.krista.model.base.File excelFile, String sheetName,
                                  boolean hasHeaders, List<ColumnMapping> columnMappings, int chunkSize) {
            this.excelFile = excelFile;
            this.sheetName = sheetName;
            this.hasHeaders = hasHeaders;
            this.columnMappings = columnMappings;
            this.chunkSize = chunkSize;
        }

        private void initialize() throws Exception {
            if (initialized) return;

            try {
                fileHandle = fileRepository.getFile(excelFile);
                inputStream = fileHandle.getContent();

                // Configure streaming reader for optimal memory usage
                workbook = StreamingReader.builder()
                        .rowCacheSize(chunkSize)      // Cache one chunk worth of rows
                        .bufferSize(4096)             // 4KB buffer
                        .open(inputStream);

                sheet = getSheet(workbook, sheetName);
                rowIterator = sheet.iterator();

                // Skip header row if present
                if (hasHeaders && rowIterator.hasNext()) {
                    rowIterator.next();
                    currentRowIndex++;
                    logger.info("Skipped header row");
                }

                initialized = true;
                logger.info("Streaming iterator initialized for sheet: {}", sheet.getSheetName());

            } catch (Exception e) {
                cleanup();
                throw e;
            }
        }

        @Override
        public boolean hasNext() {
            try {
                if (!initialized) {
                    initialize();
                }
                return hasNext && rowIterator.hasNext();
            } catch (Exception e) {
                logger.error("Error checking hasNext: {}", e.getMessage());
                hasNext = false;
                cleanup();
                return false;
            }
        }

        @Override
        public List<ExcelRow> next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more chunks available");
            }

            List<ExcelRow> chunk = new ArrayList<>();
            int rowsInChunk = 0;

            try {
                while (rowIterator.hasNext() && rowsInChunk < chunkSize) {
                    Row row = rowIterator.next();
                    currentRowIndex++;

                    if (row == null || isRowEmpty(row)) {
                        continue; // Skip null or empty rows
                    }

                    try {
                        ExcelRow excelRow = processRow(row, columnMappings, currentRowIndex);

                        if (excelRow.hasData()) {
                            chunk.add(excelRow);
                            rowsInChunk++;
                            processedRows++;
                        }

                    } catch (Exception e) {
                        logger.warn("Error processing row {}: {}", currentRowIndex, e.getMessage());
                        // Continue processing other rows
                    }
                }

                // Check if we've reached the end
                if (!rowIterator.hasNext()) {
                    hasNext = false;
                    cleanup();
                }

                logger.debug("Processed chunk with {} rows (total processed: {})", chunk.size(), processedRows);
                return chunk;

            } catch (Exception e) {
                logger.error("Error processing chunk: {}", e.getMessage());
                hasNext = false;
                cleanup();
                throw new RuntimeException("Failed to process Excel chunk", e);
            }
        }

        private void cleanup() {
            try {
                if (workbook != null) {
                    workbook.close();
                }
                if (inputStream != null) {
                    inputStream.close();
                }
                if (fileHandle != null) {
                    fileHandle.close();
                }
            } catch (Exception e) {
                logger.warn("Error during cleanup: {}", e.getMessage());
            }
        }
    }

    /**
     * Checks if a row is completely empty (all cells are blank or null).
     *
     * @param row the row to check
     * @return true if the row is empty, false otherwise
     */
    private boolean isRowEmpty(Row row) {
        if (row == null) return true;

        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            if (cell != null && cell.getCellType() != CellType.BLANK) {
                String cellValue = cell.toString();
                if (cellValue != null && !cellValue.trim().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Processes a single Excel row and extracts values based on column mappings.
     * Reuses the same logic as ExcelReader for consistency.
     *
     * @param row the Excel row to process
     * @param columnMappings the column mapping configuration
     * @param rowNumber the row number for tracking
     * @return an ExcelRow containing the extracted values
     */
    private ExcelRow processRow(Row row, List<ColumnMapping> columnMappings, int rowNumber) {
        ExcelRow excelRow = new ExcelRow(rowNumber);

        for (ColumnMapping mapping : columnMappings) {
            try {
                int columnIndex = mapping.getColumnIndex();
                Object cellValue = getCellValue(row, columnIndex, mapping);
                excelRow.setValue(mapping.getTableColumnName(), cellValue);

            } catch (Exception e) {
                logger.debug("Error reading column {} for row {}: {}",
                        mapping.getExcelColumnIndex(), rowNumber, e.getMessage());
                // Set null value for problematic cells
                excelRow.setValue(mapping.getTableColumnName(), null);
            }
        }

        return excelRow;
    }

    /**
     * Extracts and converts a cell value to the appropriate Java type based on expected data type.
     * Handles STRING, NUMERIC, BOOLEAN, FORMULA, BLANK, and ERROR cell types.
     *
     * @param row the Excel row containing the cell
     * @param columnIndex the zero-based column index
     * @param mapping the column mapping with expected data type information
     * @return the converted cell value, or null for blank/error cells
     */
    private Object getCellValue(Row row, int columnIndex, ColumnMapping mapping) {
        Cell cell = row.getCell(columnIndex);

        if (cell == null) {
            return null;
        }

        String expectedDataType = mapping.hasDataType() ? mapping.getBaseDataType() : null;

        switch (cell.getCellType()) {
            case STRING:
                String stringValue = cell.getStringCellValue();
                if (stringValue != null) {
                    stringValue = stringValue.trim();
                    // Convert empty strings to NULL for database compatibility
                    return stringValue.isEmpty() ? null : stringValue;
                }
                return null;

            case NUMERIC:
                return handleNumericCell(cell, expectedDataType, mapping);

            case BOOLEAN:
                return cell.getBooleanCellValue();

            case FORMULA:
                // Evaluate formula and return result
                FormulaEvaluator evaluator = row.getSheet().getWorkbook().getCreationHelper().createFormulaEvaluator();
                CellValue cellValue = evaluator.evaluate(cell);
                return getCellValueFromCellValue(cellValue, expectedDataType, mapping);

            case BLANK:
            case ERROR:
            default:
                return null;
        }
    }

    /**
     * Handles numeric cells with proper decimal/date detection using Apache POI's DateUtil.
     * Converts values based on expected data type (DECIMAL, INT, DATE, or default).
     *
     * @param cell the numeric cell to process
     * @param expectedDataType the expected data type from column mapping
     * @param mapping the column mapping for logging context
     * @return the converted value as BigDecimal, Long, or formatted date string
     */
    private Object handleNumericCell(Cell cell, String expectedDataType, ColumnMapping mapping) {
        boolean isCellDateFormatted = DateUtil.isCellDateFormatted(cell);

        // Log potential type mismatches for debugging
        if (isCellDateFormatted && "DECIMAL".equals(expectedDataType)) {
            logger.warn("Cell at column {} appears to be date-formatted but expected DECIMAL. " +
                            "Forcing numeric extraction. Column: {}",
                    mapping.getExcelColumnIndex(), mapping.getTableColumnName());
        }

        // Handle based on expected data type
        if ("DECIMAL".equals(expectedDataType)) {
            // For DECIMAL columns, always extract as numeric even if date-formatted
            double numericValue = cell.getNumericCellValue();
            return BigDecimal.valueOf(numericValue);

        } else if ("INT".equals(expectedDataType) || "INTEGER".equals(expectedDataType)) {
            // For INT columns, extract as long
            double numericValue = cell.getNumericCellValue();
            return (long) numericValue;

        } else if ("DATE".equals(expectedDataType)) {
            // For DATE columns, prefer date parsing if cell is date-formatted
            if (isCellDateFormatted) {
                try {
                    Date dateValue = cell.getDateCellValue();
                    if (dateValue != null) {
                        // Simple string formatting for SQL Server compatibility
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        String formattedDate = sdf.format(dateValue);

                        // Debug logging for date conversion
                        logger.debug("🔧 DATE DEBUG: Column '{}' - Excel date '{}' -> SQL date string '{}'",
                                mapping.getTableColumnName(), dateValue, formattedDate);

                        return formattedDate;
                    }
                    return null;
                } catch (Exception e) {
                    logger.warn("Failed to parse date for column {}: {}. Treating as numeric.",
                            mapping.getTableColumnName(), e.getMessage());
                    // Fallback to numeric
                    double numericValue = cell.getNumericCellValue();
                    return BigDecimal.valueOf(numericValue);
                }
            } else {
                // Not date-formatted but expected DATE - treat as numeric
                double numericValue = cell.getNumericCellValue();
                return BigDecimal.valueOf(numericValue);
            }

        } else {
            // No specific data type or VARCHAR - use default logic
            if (isCellDateFormatted) {
                try {
                    Date dateValue = cell.getDateCellValue();
                    if (dateValue != null) {
                        // Simple string formatting for SQL Server compatibility
                        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                        return sdf.format(dateValue);
                    }
                    return null;
                } catch (Exception e) {
                    // If date parsing fails, treat as numeric
                    double numericValue = cell.getNumericCellValue();
                    return numericValue == Math.floor(numericValue) && !Double.isInfinite(numericValue)
                            ? (long) numericValue : BigDecimal.valueOf(numericValue);
                }
            } else {
                // Handle numeric values
                double numericValue = cell.getNumericCellValue();
                // Return as Long if it's a whole number, otherwise as BigDecimal
                if (numericValue == Math.floor(numericValue) && !Double.isInfinite(numericValue)) {
                    return (long) numericValue;
                } else {
                    return BigDecimal.valueOf(numericValue);
                }
            }
        }
    }

    /**
     * Converts a CellValue (from formula evaluation) to a Java object with data type awareness.
     * Handles STRING, NUMERIC, and BOOLEAN cell value types.
     *
     * @param cellValue the evaluated cell value from a formula
     * @param expectedDataType the expected data type from column mapping
     * @param mapping the column mapping for context
     * @return the converted value, or null for unsupported types
     */
    private Object getCellValueFromCellValue(CellValue cellValue, String expectedDataType, ColumnMapping mapping) {
        if (cellValue == null) {
            return null;
        }

        switch (cellValue.getCellType()) {
            case STRING:
                String stringValue = cellValue.getStringValue().trim();
                // Convert empty strings to NULL for database compatibility
                return stringValue.isEmpty() ? null : stringValue;
            case NUMERIC:
                double numericValue = cellValue.getNumberValue();

                // Apply data type-specific conversion
                if ("DECIMAL".equals(expectedDataType)) {
                    return BigDecimal.valueOf(numericValue);
                } else if ("INT".equals(expectedDataType) || "INTEGER".equals(expectedDataType)) {
                    return (long) numericValue;
                } else {
                    // Default behavior
                    if (numericValue == Math.floor(numericValue) && !Double.isInfinite(numericValue)) {
                        return (long) numericValue;
                    } else {
                        return BigDecimal.valueOf(numericValue);
                    }
                }
            case BOOLEAN:
                return cellValue.getBooleanValue();
            default:
                return null;
        }
    }
}
