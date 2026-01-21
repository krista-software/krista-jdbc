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

import app.krista.ksdk.files.FileHandle;
import app.krista.ksdk.files.FileRepository;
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
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * Generic Excel reader that can read any Excel file and map columns dynamically.
 * Supports .xls, .xlsx, and .xlsm formats using Apache POI.
 */
@Service
public class ExcelReader {
    private static final Logger logger = LoggerFactory.getLogger(ExcelReader.class);
    private static final long MAX_PROCESSING_TIME_MS = 5 * 60 * 1000; // 5 minutes timeout

    private final FileRepository fileRepository;

    @Inject
    public ExcelReader(FileRepository fileRepository) {
        this.fileRepository = fileRepository;
    }

    /**
     * Read Excel file and return data as ExcelRow objects
     */
    public List<ExcelRow> readExcelFile(app.krista.model.base.File excelFile, String sheetName,
                                        boolean hasHeaders, List<ColumnMapping> columnMappings) throws Exception {

        logger.info("Reading Excel file: {}, sheet: {}, hasHeaders: {}, mappings: {}",
                excelFile.getFileName(), sheetName, hasHeaders, columnMappings.size());

        List<ExcelRow> result = new ArrayList<>();

        try (FileHandle fileHandle = fileRepository.getFile(excelFile);
             InputStream inputStream = fileHandle.getContent();
             Workbook workbook = WorkbookFactory.create(inputStream)) {

            // Get the specified sheet
            Sheet sheet = getSheet(workbook, sheetName);

            // Determine starting row (skip headers if present)
            int startRow = hasHeaders ? 1 : 0;
            int totalRows = sheet.getLastRowNum() + 1;

            logger.info("Processing {} rows starting from row {}", totalRows - startRow, startRow);

            int processedRows = 0;
            int validRows = 0;
            long startTime = System.currentTimeMillis();

            // Process each data row
            for (int rowIndex = startRow; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                processedRows++;

                if (row == null) {
                    continue; // Skip null rows
                }

                // Quick check: skip completely empty rows
                if (isRowEmpty(row)) {
                    continue;
                }

                try {
                    ExcelRow excelRow = processRow(row, columnMappings, rowIndex + 1); // 1-based row number

                    // Only add rows that have actual data
                    if (excelRow.hasData()) {
                        result.add(excelRow);
                        validRows++;
                    }

                } catch (Exception e) {
                    logger.warn("Error processing row {}: {}", rowIndex + 1, e.getMessage());
                    // Continue processing other rows
                }

                // Log progress every 1000 rows and check for timeout
                if (processedRows % 1000 == 0) {
                    long elapsed = System.currentTimeMillis() - startTime;
                    logger.info("Progress: {}/{} rows processed, {} valid rows found ({}ms elapsed)",
                            processedRows, totalRows - startRow, validRows, elapsed);

                    // Check for timeout
                    if (elapsed > MAX_PROCESSING_TIME_MS) {
                        throw new Exception("Excel processing timeout after " + elapsed + "ms. " +
                                "Processed " + processedRows + " rows, found " + validRows + " valid rows.");
                    }
                }
            }

            long totalTime = System.currentTimeMillis() - startTime;
            logger.info("Successfully read {} data rows from Excel file in {}ms ({} total rows processed)",
                    result.size(), totalTime, processedRows);
            return result;

        } catch (IOException e) {
            throw new Exception("Failed to read Excel file: " + e.getMessage(), e);
        }
    }

    /**
     * Validate that the Excel file and sheet are accessible
     */
    public void validateExcelFile(app.krista.model.base.File excelFile, String sheetName) throws Exception {
        if (excelFile == null) {
            throw new IllegalArgumentException("Excel file cannot be null");
        }

        try (FileHandle fileHandle = fileRepository.getFile(excelFile);
             InputStream inputStream = fileHandle.getContent();
             Workbook workbook = WorkbookFactory.create(inputStream)) {

            // Try to get the specified sheet
            Sheet sheet = getSheet(workbook, sheetName);

            logger.info("Excel file validation successful. Sheet '{}' found with {} rows",
                    sheet.getSheetName(), sheet.getLastRowNum() + 1);

        } catch (IOException e) {
            throw new Exception("Invalid Excel file format: " + e.getMessage(), e);
        }
    }

    /**
     * Get sheet by name, with fallback to first sheet and helpful error messages
     */
    private Sheet getSheet(Workbook workbook, String sheetName) throws Exception {
        Sheet sheet = workbook.getSheet(sheetName);

        if (sheet == null) {
            // Provide helpful error message with available sheet names
            List<String> availableSheets = new ArrayList<>();
            for (int i = 0; i < workbook.getNumberOfSheets(); i++) {
                availableSheets.add(workbook.getSheetAt(i).getSheetName());
            }

            throw new Exception("Sheet '" + sheetName + "' not found. Available sheets: " + availableSheets);
        }

        return sheet;
    }

    /**
     * Quick check to see if a row is completely empty (optimization)
     */
    private boolean isRowEmpty(Row row) {
        if (row == null) {
            return true;
        }

        // Check if all cells in the row are empty
        for (int i = row.getFirstCellNum(); i < row.getLastCellNum(); i++) {
            Cell cell = row.getCell(i);
            if (cell != null && cell.getCellType() != CellType.BLANK) {
                String cellValue = cell.toString().trim();
                if (!cellValue.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Process a single Excel row and extract mapped column values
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
     * Extract and convert cell value to appropriate Java type based on expected data type
     * This method fixes the decimal/date formatting issue by using Apache POI's DateUtil
     * and respecting the expected database column data type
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
                return stringValue != null ? stringValue.trim() : null;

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
     * Handle numeric cells with proper decimal/date detection using Apache POI's DateUtil
     * This is the core fix for the decimal/date formatting issue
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
                    return dateValue != null ? dateValue.toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null;
                } catch (Exception e) {
                    logger.warn("Failed to parse date from cell at column {}: {}. Treating as numeric.",
                            mapping.getExcelColumnIndex(), e.getMessage());
                    double numericValue = cell.getNumericCellValue();
                    return BigDecimal.valueOf(numericValue);
                }
            } else {
                // Not date-formatted, treat as numeric
                double numericValue = cell.getNumericCellValue();
                return BigDecimal.valueOf(numericValue);
            }

        } else {
            // No specific data type or VARCHAR - use default logic
            if (isCellDateFormatted) {
                try {
                    Date dateValue = cell.getDateCellValue();
                    return dateValue != null ? dateValue.toInstant().atZone(ZoneId.systemDefault()).toLocalDate() : null;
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
     * Convert CellValue (from formula evaluation) to Java object with data type awareness
     */
    private Object getCellValueFromCellValue(CellValue cellValue, String expectedDataType, ColumnMapping mapping) {
        if (cellValue == null) {
            return null;
        }

        switch (cellValue.getCellType()) {
            case STRING:
                return cellValue.getStringValue().trim();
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

    /**
     * Backward compatibility method for getCellValue without data type
     *
     * @deprecated Use getCellValue(Row, int, ColumnMapping) instead
     */
    @Deprecated
    private Object getCellValue(Row row, int columnIndex) {
        // Create a dummy mapping without data type for backward compatibility
        ColumnMapping dummyMapping = new ColumnMapping(String.valueOf(columnIndex), "unknown");
        return getCellValue(row, columnIndex, dummyMapping);
    }

    /**
     * Check if a numeric cell contains a date value
     * This is a simplified version without DateUtil dependency
     */
    private boolean isDateCell(Cell cell) {
        if (cell.getCellType() != CellType.NUMERIC) {
            return false;
        }

        // Check if the cell has a date format
        CellStyle cellStyle = cell.getCellStyle();
        if (cellStyle == null) {
            return false;
        }

        short formatIndex = cellStyle.getDataFormat();
        String formatString = cellStyle.getDataFormatString();

        // Common date format patterns
        if (formatString != null) {
            String lowerFormat = formatString.toLowerCase();
            return lowerFormat.contains("d") || lowerFormat.contains("m") || lowerFormat.contains("y") ||
                    lowerFormat.contains("h") || lowerFormat.contains("s") ||
                    formatIndex == 14 || formatIndex == 15 || formatIndex == 16 || formatIndex == 17 ||
                    formatIndex == 18 || formatIndex == 19 || formatIndex == 20 || formatIndex == 21 ||
                    formatIndex == 22;
        }

        return false;
    }
}
