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

import com.krista.extensions.database.jdbc.model.ExcelRow;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

public class XlsParser {

    private static final Logger logger = LoggerFactory.getLogger(XlsParser.class);

    private static final DateFormat df = new SimpleDateFormat("yyyy-MM-dd");

    private final HSSFWorkbook workbook;
    private final FormulaEvaluator evaluator;
    private final HSSFSheet sheet;
    private final XlsReader.ChunkCallback callback;
    private final Integer chunkSize;
    private final Integer skip;

    private final Map<Integer, String> colNameMapping;

    private int chunks = 0;
    private int chunkStartRow = 1;
    private long chunkStartTime = -1;

    public XlsParser(final File excelFile, final String sheetName, final Integer chunkSize, final XlsReader.ChunkCallback callback, Integer skip, Map<Integer, String> colNameMapping) {
        this.callback = callback;
        this.chunkSize = chunkSize;
        this.skip = skip;
        this.colNameMapping = colNameMapping;

        final FileInputStream in;
        try {
            in = new FileInputStream(excelFile);
        } catch (FileNotFoundException e) {
            logger.error("Failed to open input stream to xls file", e);
            throw new RuntimeException(e);
        }
        try {
            workbook = new HSSFWorkbook(in);
        } catch (IOException e) {
            logger.error("Failed to open xls workbook", e);
            throw new RuntimeException(e);
        }
        this.evaluator = workbook.getCreationHelper().createFormulaEvaluator();
        this.sheet = workbook.getSheet(sheetName);
        if (this.sheet == null) {
            throw new IllegalArgumentException(String.format("Sheet %s not found in xls file: %s", sheet, excelFile));
        }


    }

    public void parse() {

        logger.info("Processing {} rows from sheet {}", this.sheet.getPhysicalNumberOfRows(), this.sheet.getSheetName());

        final List<ExcelRow> chunk = new ArrayList<>();
        this.chunkStartTime = System.currentTimeMillis();

        logger.debug("First Row Num: {}", this.sheet.getFirstRowNum());
        logger.debug("Last Row Num: {}", this.sheet.getLastRowNum());


        for (int i = 0; i <= sheet.getLastRowNum(); i++) {
            final Row row = sheet.getRow(i);
            if (row == null || row.getRowNum() < this.skip) {
                logger.debug("{} Skip {}. Current row is {}", i, this.skip, row == null ? "NULL" : row.getRowNum());
                continue;
            } else if (this.chunkStartRow == -1) {
                this.chunkStartRow = row.getRowNum();
            }
            final long rowStartTime = System.currentTimeMillis();
            final ExcelRow excelRow = new ExcelRow(row.getRowNum());

            for (final Cell cell : row) {
                final Object value;

                switch (cell.getCellType()) {
                    case STRING:
                        value = cell.getStringCellValue();
                        break;
                    case NUMERIC:
                        value = cell.getNumericCellValue();
                        break;
                    case BLANK:
                        value = null;
                        break;
                    case BOOLEAN:
                        value = cell.getBooleanCellValue();
                        break;
                    case FORMULA:
                        final CellValue cellValue = evaluator.evaluate(cell);
                        value = formatCellValue(cell, cellValue);
                        break;
                    default:
                        logger.warn("{}[{},{}]{} -> Unknown cell type. Dropping value", this.sheet.getSheetName(), row.getRowNum(), cell.getAddress().getColumn(), cell.getCellType());
                        continue;
                }
                final String colName = this.getColName(cell.getColumnIndex());
                if (colName == null) {
                    logger.trace("{}[{},{}]{}: Value {} for cell {} ignored as there is no column name for index: {}", this.sheet.getSheetName(), cell.getRowIndex(), cell.getColumnIndex(), cell.getCellType(), value, cell.getAddress(), cell.getColumnIndex());
                } else {
                    excelRow.setValue(colName, value);
                    logger.trace("{}[{},{}]{}:{}", this.sheet.getSheetName(), row.getRowNum(), cell.getAddress().getColumn(), cell.getCellType(), value);
                }
            }
            logger.trace("Processed Row: [{}]{} in {} ms", i, row.getRowNum(), System.currentTimeMillis() - rowStartTime);

            boolean empty = true;
            for (Map.Entry<String, Object> col : excelRow.getData().entrySet()) {
                if (col.getValue() == null) {
                    continue;
                } else if (col.getValue() instanceof String && StringUtils.isEmpty((CharSequence) col.getValue())) {
                    continue;
                }
                empty = false;

            }
            if (empty) {
                logger.debug("Ignoring empty row: {}", excelRow.getRowNumber());
            } else {
                chunk.add(excelRow);
            }
            if (chunk.size() >= chunkSize) {
                handleChunck(chunk);
                chunkStartRow = row.getRowNum() + 1;
            }

        }
        if (!chunk.isEmpty()) {
            this.handleChunck(chunk);
        }
    }

    private void handleChunck(final List<ExcelRow> chunk) {
        this.chunks++;
        logger.info("Processed Chunk[{}]  with Rows {} - {} in {} ms", chunks, chunkStartRow, chunkStartRow + chunk.size(), System.currentTimeMillis() - chunkStartTime);
        callback.handleChunk(chunk);
        chunk.clear();
        this.chunkStartTime = System.currentTimeMillis();

    }

    public String getColName(int colIndex) {
        final String colName = this.colNameMapping.get(colIndex);
        //logger.debug("Resolve col index {} to {}", colIndex, colName);
        return colName;
    }


    private String formatCellValue(Cell cell, CellValue cellValue) {
        switch (cellValue.getCellType()) {
            case STRING:
                return cellValue.getStringValue();
            case NUMERIC:
                double value = cellValue.getNumberValue();
                if (DateUtil.isValidExcelDate(value) && DateUtil.isADateFormat(ExcelNumberFormat.from(cell.getCellStyle()))) {
                    final Date date = DateUtil.getJavaDate(cellValue.getNumberValue());
                    return df.format(date);
                } else {
                    return String.valueOf(value);
                }

            case BOOLEAN:
                return String.valueOf(cellValue.getBooleanValue());
            case ERROR:
                return "ERROR=" + FormulaError.forInt(cellValue.getErrorValue()).getString();
            default:
                return "";
        }
    }
}
