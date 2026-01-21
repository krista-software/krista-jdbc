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
import org.apache.poi.hssf.eventusermodel.HSSFListener;
import org.apache.poi.hssf.record.*;
import org.apache.poi.ss.usermodel.DateUtil;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class XlsReader implements HSSFListener {

    private static final Logger logger = LoggerFactory.getLogger(XlsReader.class);

    private final int chunkSize;
    private final ChunkCallback callback;
    private final List<ExcelRow> currentChunk = new LinkedList<>();

    private ExcelRow currentRow = null;

    // For strings stored in the Shared String Table
    private SSTRecord sstRecord;

    //Looking for target sheet only.
    private final String targetSheetName;
    private final List<String> sheetNames = new java.util.ArrayList<>();
    private int targetSheetIndex = -1;
    private Boolean inTargetSheet = false;
    private int currentSheetIndex = -1;

    // For formulas that return strings, a StringRecord follows the FormulaRecord
    private boolean formulaStringPending = false;
    private int formulaStringColumn = -1;

    //Tracking format records to determine if something is a date
    final Map<Integer, FormatRecord> formatRecordMap = new HashMap<>();
    final List<ExtendedFormatRecord> extendedFormatRecords = new ArrayList<>();

    private final int skip;
    private boolean done = false;


    private final Map<Integer, String> colNameMapping;

    public XlsReader(int chunkSize, ChunkCallback callback, String sheetName, int skip, Map<Integer, String> colNameMapping) {
        this.chunkSize = chunkSize;
        this.callback = callback;
        this.targetSheetName = sheetName;
        this.skip = skip;
        this.colNameMapping = colNameMapping;
    }


    @Override
    public void processRecord(org.apache.poi.hssf.record.Record record) {

        if (record instanceof CellValueRecordInterface && inTargetSheet) {
            final CellValueRecordInterface cellValueRecordInterface = (CellValueRecordInterface) record;
            if (22 == cellValueRecordInterface.getColumn()) {
                logger.debug("Processing Cell[{}] [{},{}]", record.getGenericRecordType(), cellValueRecordInterface.getRow(), cellValueRecordInterface.getColumn());
                logger.debug("[{}]{} - [{}] - {}", cellValueRecordInterface.getColumn(), this.colNameMapping.get(new Integer(cellValueRecordInterface.getColumn())), record.getSid(), record.toString());
                if (this.extendedFormatRecords.contains(cellValueRecordInterface.getXFIndex())) {
                    ExtendedFormatRecord xfr = this.extendedFormatRecords.get(cellValueRecordInterface.getXFIndex());
                    logger.debug("Extended Format: {}", xfr.toString());
                    FormatRecord fr = this.formatRecordMap.get(xfr.getFormatIndex());
                    if (fr != null) {
                        logger.debug("Format: {}", xfr.toString());
                    }
                }

            }
            if (inTargetSheet) {

                if (this.currentRow == null || cellValueRecordInterface.getRow() != this.currentRow.getRowNumber()) {
                    // Flush previous row (if any)
                    if (this.currentRow != null) {
                        this.processRow(currentRow);
                    }
                    this.currentRow = new ExcelRow(cellValueRecordInterface.getRow());
                }
            } else {

            }

        }


        switch (record.getSid()) {
            case BoundSheetRecord.sid: {
                BoundSheetRecord bsr = (BoundSheetRecord) record;
                logger.info("Found sheet[{}] with index {}", bsr.getSheetname(), this.sheetNames.size());
                sheetNames.add(bsr.getSheetname());
                if (this.targetSheetName.equals(bsr.getSheetname())) {
                    this.targetSheetIndex = this.sheetNames.size() - 1;
                    logger.info("Found Target sheet index: {}", this.targetSheetIndex);
                }

                break;
            }
            case BOFRecord.sid: {
                BOFRecord bof = (BOFRecord) record;
                if (((BOFRecord) record).getType() == BOFRecord.TYPE_WORKSHEET) {
                    this.currentSheetIndex++;
                    logger.info("BOF - Current Index: {} ", this.currentSheetIndex);
                    if (this.currentSheetIndex == this.targetSheetIndex) {
                        logger.info("Starting to process sheet data [{}]{}", this.currentSheetIndex, this.targetSheetName);
                        this.inTargetSheet = true;
                    } else {
                        if (this.inTargetSheet) {
                            this.done = true;
                        }
                        this.inTargetSheet = false;
                    }

                }
                break;
            }

            case SSTRecord.sid: {
                sstRecord = (SSTRecord) record;
                break;
            }
            case LabelSSTRecord.sid: {
                if (!inTargetSheet) break;
                LabelSSTRecord ls = (LabelSSTRecord) record;
                String text = sstRecord != null ? sstRecord.getString(ls.getSSTIndex()).toString() : "";
                putCellValue(ls.getColumn(), text);
                break;
            }
            case LabelRecord.sid: { // Non-SST string
                if (!inTargetSheet) break;
                LabelRecord lr = (LabelRecord) record;
                putCellValue(lr.getColumn(), lr.getValue());
                break;
            }
            case NumberRecord.sid: {
                if (!inTargetSheet) break;
                NumberRecord nr = (NumberRecord) record;
                putCellValue(nr.getColumn(), this.getFormattedValue(nr.getValue(), nr.getXFIndex()));
                break;
            }
            case BoolErrRecord.sid: {
                if (!inTargetSheet) break;
                BoolErrRecord be = (BoolErrRecord) record;
                if (be.isBoolean()) {
                    putCellValue(be.getColumn(), be.getBooleanValue());
                } else {
                    putCellValue(be.getColumn(), "#ERROR");
                }
                break;
            }
            case FormulaRecord.sid: {
                if (!inTargetSheet) break;
                FormulaRecord fr = (FormulaRecord) record;
                if (this.handleFormulaRecord(fr)) { // String result will follow in a StringRecord
                    formulaStringPending = true;
                    formulaStringColumn = fr.getColumn();
                }
                break;
            }
            case StringRecord.sid: {
                if (!inTargetSheet) break;
                if (formulaStringPending) {
                    StringRecord sr = (StringRecord) record;
                    putCellValue(formulaStringColumn, sr.getString());
                    formulaStringPending = false;
                    formulaStringColumn = -1;
                }
                break;
            }

            case FormatRecord.sid: {
                final FormatRecord fr = (FormatRecord) record;
                this.formatRecordMap.put(fr.getIndexCode(), fr);
                break;
            }
            case ExtendedFormatRecord.sid: {
                final ExtendedFormatRecord fr = (ExtendedFormatRecord) record;
                this.extendedFormatRecords.add(fr);
                break;
            }

            case MulBlankRecord.sid: {
                if (!inTargetSheet) break;
                final MulBlankRecord mulBlankRecord = (MulBlankRecord) record;
                for (int i = 0; i < mulBlankRecord.getNumColumns(); i++) {
                    this.putCellValue(mulBlankRecord.getFirstColumn() + i, null);
                }
                break;
            }
            case BlankRecord.sid: {
                if (inTargetSheet) break;
                final BlankRecord blankRecord = (BlankRecord) record;
                this.putCellValue(blankRecord.getColumn(), null);
                break;
            }
            case EOFRecord.sid: {
                logger.info("EOF Record found");

                if (this.currentRow != null && this.currentRow.hasData() && this.inTargetSheet) {
                    logger.info("Found row {} that has not been added to current chunk", this.currentRow.getRowNumber());
                    this.processRow(this.currentRow);
                }
                // Flush last rows on worksheet end if any are present
                if (!this.currentChunk.isEmpty())
                    this.flushChunk(true);
                break;
            }
            default:
                if (this.inTargetSheet && record instanceof CellValueRecordInterface) {
                    CellValueRecordInterface valueCell = (CellValueRecordInterface) record;
                    logger.warn("{}{}: [{}]{}", getColName(valueCell.getColumn()), valueCell.getRow(), record.getClass(), record.getSid());
                }
                break;
        }
    }


    private boolean handleFormulaRecord(FormulaRecord formulaRec) {
        int row = formulaRec.getRow();
        int col = formulaRec.getColumn();

        logger.trace("Formula at [" + row + "," + col + "]:");

        // Check if the formula result is cached
        if (formulaRec.hasCachedResultString()) {
            // Result is a string - will be followed by StringRecord
            logger.trace(" - Has cached string result (see next StringRecord)");
            return true;
        } else {
            // Result is numeric, boolean, or error
            double value = formulaRec.getValue();

            if (Double.isNaN(value)) {
                logger.trace(" Had no calculated value");
            } else {
                switch (formulaRec.getCachedResultTypeEnum()) {
                    case BOOLEAN:
                        logger.trace("  Boolean result: {}", formulaRec.getCachedBooleanValue());
                        this.putCellValue(col, formulaRec.getCachedBooleanValue());
                        break;
                    case BLANK:
                        logger.trace("  Blank result");
                        this.putCellValue(col, "");
                        break;
                    case STRING:
                        logger.trace("  String result");
                        return true;
                    case NUMERIC:
                    default:
                        Object valueObject = this.getFormattedValue(value, formulaRec.getXFIndex());
                        logger.trace("  Numeric result: {}", valueObject);
                        this.putCellValue(col, valueObject);
                }

            }
        }
        return false;
    }

    private String getErrorString(int errorCode) {
        switch (errorCode) {
            case 0x00:
                return "#NULL!";
            case 0x07:
                return "#DIV/0!";
            case 0x0F:
                return "#VALUE!";
            case 0x17:
                return "#REF!";
            case 0x1D:
                return "#NAME?";
            case 0x24:
                return "#NUM!";
            case 0x2A:
                return "#N/A";
            default:
                return "#ERROR(" + errorCode + ")";
        }
    }

    private void putCellValue(int zeroBasedColIndex, Object value) {
        String colname = getColName(zeroBasedColIndex);
        if (StringUtils.isEmpty(colname)) {
            logger.error("No col name found for index:{}. Dropping value: {}", zeroBasedColIndex, value);
            logger.error("Mapping Table Present: ");
            for (Map.Entry<Integer, String> mapping : this.colNameMapping.entrySet()) {
                logger.error("{} - {}", mapping.getKey(), mapping.getValue());
            }
            return;
        }
        if (this.currentRow == null) {
            logger.error("Trying to put a value to row while no row is present!! colname: {}, value: {}. Current rows in chunk: {}", colname, value, this.currentChunk.stream()
                    .map(ExcelRow::getRowNumber)         // Map each object to its row number (an Integer)
                    .map(String::valueOf)             // Map each integer to a string
                    .collect(Collectors.joining(",")));
            return;
        }

        this.currentRow.setValue(colname, value);
    }

    /**
     * Determines if a numeric value should be treated as a date.
     */
    private Object getFormattedValue(double value, short xfIndex) {
        ExtendedFormatRecord xf = this.extendedFormatRecords.get(xfIndex);
        if (xf != null) {
            Integer formatIndex = (int) xf.getFormatIndex();
            FormatRecord fr = this.formatRecordMap.get(formatIndex);
            if (fr == null) {
                logger.trace("No format record found for index {}. Total format records: {}. Keys: {}", formatIndex, this.formatRecordMap.size(), this.formatRecordMap.keySet().stream().map(Object::toString).collect(Collectors.joining(",")));
            }
            String formatString = fr != null ? fr.getFormatString() : null;

            if (DateUtil.isADateFormat(formatIndex, formatString)) {
                // Convert to Java Date
                return new SimpleDateFormat("yyyy-MM-dd").format(DateUtil.getJavaDate(value));
            }
        } else {
            logger.trace("No XF record found for index {}. Total xf records: {}", xfIndex, this.extendedFormatRecords.size());

        }
        return Double.valueOf(value); // numeric value
    }

    public String getColName(int colIndex) {
        final String colName = this.colNameMapping.get(colIndex);
        //logger.debug("Resolve col index {} to {}", colIndex, colName);
        return colName;
    }


    /**
     * Handle the finished row map (e.g., persist, send downstream, etc.)
     */
    protected void processRow(ExcelRow currentRow) {

        if (!inTargetSheet) {
            logger.info("Ignoring row from other sheet: {}", this.currentSheetIndex > -1 ? this.sheetNames.get(this.currentSheetIndex) : "NULL");
            return;
        }

        if (currentRow.getRowNumber() < this.skip) {
            logger.info("Skipping {} rows. current row: {}", this.skip, currentRow.getRowNumber());
            return;
        }

        if (this.currentChunk.isEmpty()) {
            /*logger.info("Adding first to chunk. Row {} with {} values:", currentRow.getRowNumber(), currentRow.getColumnCount());
            for(final Map.Entry<String, Object> entry:this.currentRow.getData().entrySet()){
                logger.info(" {}[{}]", entry.getKey(), entry.getValue());
            }*/
        }
        this.currentChunk.add(currentRow);
        if (this.currentChunk.size() % this.chunkSize == 0) {
            logger.info("Chunk Size reached for row: {}", currentRow.getRowNumber());
            this.flushChunk(false);
        }


    }

    private void flushChunk(boolean last) {
        final LinkedList<ExcelRow> existingChunk = new LinkedList<>(this.currentChunk);
        this.currentChunk.clear();
        this.callback.handleChunk(existingChunk);

        if (last)
            this.done = true;

    }

    public interface ChunkCallback {

        void handleChunk(final List<ExcelRow> rows);
    }

    public int getChunkSize() {
        return chunkSize;
    }

    public ChunkCallback getCallback() {
        return callback;
    }

    public List<ExcelRow> getCurrentChunk() {
        return currentChunk;
    }

    public ExcelRow getCurrentRow() {
        return currentRow;
    }

    public void setCurrentRow(ExcelRow currentRow) {
        this.currentRow = currentRow;
    }

    public SSTRecord getSstRecord() {
        return sstRecord;
    }

    public void setSstRecord(SSTRecord sstRecord) {
        this.sstRecord = sstRecord;
    }

    public String getTargetSheetName() {
        return targetSheetName;
    }

    public List<String> getSheetNames() {
        return sheetNames;
    }

    public int getTargetSheetIndex() {
        return targetSheetIndex;
    }

    public void setTargetSheetIndex(int targetSheetIndex) {
        this.targetSheetIndex = targetSheetIndex;
    }

    public Boolean getInTargetSheet() {
        return inTargetSheet;
    }

    public void setInTargetSheet(Boolean inTargetSheet) {
        this.inTargetSheet = inTargetSheet;
    }

    public int getCurrentSheetIndex() {
        return currentSheetIndex;
    }

    public void setCurrentSheetIndex(int currentSheetIndex) {
        this.currentSheetIndex = currentSheetIndex;
    }

    public boolean isFormulaStringPending() {
        return formulaStringPending;
    }

    public void setFormulaStringPending(boolean formulaStringPending) {
        this.formulaStringPending = formulaStringPending;
    }

    public int getFormulaStringColumn() {
        return formulaStringColumn;
    }

    public void setFormulaStringColumn(int formulaStringColumn) {
        this.formulaStringColumn = formulaStringColumn;
    }

    public int getSkip() {
        return skip;
    }

    public boolean isDone() {
        return done;
    }

    public void setDone(boolean done) {
        this.done = done;
    }
}
