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

package com.krista.extensions.database.jdbc.model;

/**
 * Represents a mapping between an Excel column and a database table column
 */
public class ColumnMapping {
    private String excelColumnIndex;    // "A", "B", "C" or "0", "1", "2"
    private String tableColumnName;     // Database column name
    private String dataType;            // Expected database data type (e.g., "DECIMAL", "VARCHAR", "DATE")

    public ColumnMapping(String excelColumnIndex, String tableColumnName) {
        this(excelColumnIndex, tableColumnName, null);
    }

    public ColumnMapping(String excelColumnIndex, String tableColumnName, String dataType) {
        if (excelColumnIndex == null || excelColumnIndex.trim().isEmpty()) {
            throw new IllegalArgumentException("Excel column index cannot be null or empty");
        }
        if (tableColumnName == null || tableColumnName.trim().isEmpty()) {
            throw new IllegalArgumentException("Table column name cannot be null or empty");
        }

        this.excelColumnIndex = excelColumnIndex.trim();
        this.tableColumnName = tableColumnName.trim();
        this.dataType = dataType != null ? dataType.trim() : null;
    }

    /**
     * Convert Excel column index to zero-based integer index
     * Supports both letter format ("A", "B", "AA") and numeric format ("0", "1", "2")
     */
    public int getColumnIndex() {
        // Validation is done in constructor, so excelColumnIndex is guaranteed to be valid
        String trimmed = excelColumnIndex;

        // Check if it's numeric format
        if (trimmed.matches("\\d+")) {
            return Integer.parseInt(trimmed);
        } else {
            // Convert letter format to index
            return columnLetterToIndex(trimmed.toUpperCase());
        }
    }

    /**
     * Convert Excel column letters to zero-based index
     * A=0, B=1, ..., Z=25, AA=26, AB=27, etc.
     */
    private static int columnLetterToIndex(String columnLetter) {
        if (columnLetter == null || columnLetter.isEmpty()) {
            throw new IllegalArgumentException("Column letter cannot be null or empty");
        }

        int result = 0;
        for (int i = 0; i < columnLetter.length(); i++) {
            char c = columnLetter.charAt(i);
            if (c < 'A' || c > 'Z') {
                throw new IllegalArgumentException("Invalid column letter: " + columnLetter);
            }
            result = result * 26 + (c - 'A' + 1);
        }
        return result - 1;
    }

    /**
     * Convert zero-based index to Excel column letter
     * 0=A, 1=B, ..., 25=Z, 26=AA, 27=AB, etc.
     */
    public static String indexToColumnLetter(int index) {
        if (index < 0) {
            throw new IllegalArgumentException("Column index cannot be negative");
        }

        StringBuilder result = new StringBuilder();
        while (index >= 0) {
            result.insert(0, (char) ('A' + (index % 26)));
            index = index / 26 - 1;
        }
        return result.toString();
    }

    // Getters and setters
    public String getExcelColumnIndex() {
        return excelColumnIndex;
    }

    public void setExcelColumnIndex(String excelColumnIndex) {
        this.excelColumnIndex = excelColumnIndex;
    }

    public String getTableColumnName() {
        return tableColumnName;
    }

    public void setTableColumnName(String tableColumnName) {
        this.tableColumnName = tableColumnName;
    }

    public String getDataType() {
        return dataType;
    }

    public void setDataType(String dataType) {
        this.dataType = dataType != null ? dataType.trim() : null;
    }

    /**
     * Check if this mapping has a data type specified
     */
    public boolean hasDataType() {
        return dataType != null && !dataType.isEmpty();
    }

    /**
     * Get the base data type without size specifications (e.g., "VARCHAR" from "VARCHAR(255)")
     */
    public String getBaseDataType() {
        if (dataType == null) {
            return null;
        }
        int parenIndex = dataType.indexOf('(');
        return parenIndex > 0 ? dataType.substring(0, parenIndex) : dataType;
    }

    @Override
    public String toString() {
        return "ColumnMapping{" +
                "excelColumnIndex='" + excelColumnIndex + '\'' +
                ", tableColumnName='" + tableColumnName + '\'' +
                ", dataType='" + dataType + '\'' +
                ", resolvedIndex=" + getColumnIndex() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ColumnMapping that = (ColumnMapping) o;

        if (!excelColumnIndex.equals(that.excelColumnIndex)) return false;
        return tableColumnName.equals(that.tableColumnName);
    }

    @Override
    public int hashCode() {
        int result = excelColumnIndex.hashCode();
        result = 31 * result + tableColumnName.hashCode();
        return result;
    }
}
