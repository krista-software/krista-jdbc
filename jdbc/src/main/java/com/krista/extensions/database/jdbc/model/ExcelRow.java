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

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * Represents a single row of data from an Excel file.
 * Stores column values mapped by database column names.
 */
public class ExcelRow {
    private final Map<String, Object> data;
    private final int rowNumber;

    public ExcelRow(int rowNumber) {
        this.rowNumber = rowNumber;
        this.data = new LinkedHashMap<>();
    }

    /**
     * Set a value for a specific column
     */
    public void setValue(String columnName, Object value) {
        if (columnName == null || columnName.trim().isEmpty()) {
            throw new IllegalArgumentException("Column name cannot be null or empty");
        }
        data.put(columnName.trim(), value);
    }

    /**
     * Get a value for a specific column
     */
    public Object getValue(String columnName) {
        if (columnName == null) {
            return null;
        }
        return data.get(columnName.trim());
    }

    /**
     * Get the Excel row number (1-based)
     */
    public int getRowNumber() {
        return rowNumber;
    }

    /**
     * Check if this row contains any non-null data
     */
    public boolean hasData() {
        return data.values().stream().anyMatch(value -> value != null && !value.toString().trim().isEmpty());
    }

    /**
     * Get all column names that have data
     */
    public Set<String> getColumnNames() {
        return data.keySet();
    }

    /**
     * Get all data as a map
     */
    public Map<String, Object> getData() {
        return new HashMap<>(data);
    }

    /**
     * Get the number of columns with data
     */
    public int getColumnCount() {
        return data.size();
    }

    /**
     * Check if a specific column has data
     */
    public boolean hasColumn(String columnName) {
        return columnName != null && data.containsKey(columnName.trim());
    }

    /**
     * Remove a column from this row
     */
    public void removeColumn(String columnName) {
        if (columnName != null) {
            data.remove(columnName.trim());
        }
    }

    /**
     * Clear all data from this row
     */
    public void clear() {
        data.clear();
    }

    @Override
    public String toString() {
        return "ExcelRow{" +
                "rowNumber=" + rowNumber +
                ", columnCount=" + data.size() +
                ", data=" + data +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        ExcelRow excelRow = (ExcelRow) o;
        return rowNumber == excelRow.rowNumber && data.equals(excelRow.data);
    }

    @Override
    public int hashCode() {
        return java.util.Objects.hash(data, rowNumber);
    }
}
