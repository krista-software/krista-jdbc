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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ColumnMapping class
 */
public class ColumnMappingTest {

    @Test
    public void testColumnLetterToIndex() {
        // Test single letters
        ColumnMapping mapping1 = new ColumnMapping("A", "col1");
        assertEquals(0, mapping1.getColumnIndex());

        ColumnMapping mapping2 = new ColumnMapping("B", "col2");
        assertEquals(1, mapping2.getColumnIndex());

        ColumnMapping mapping3 = new ColumnMapping("Z", "col3");
        assertEquals(25, mapping3.getColumnIndex());

        // Test double letters
        ColumnMapping mapping4 = new ColumnMapping("AA", "col4");
        assertEquals(26, mapping4.getColumnIndex());

        ColumnMapping mapping5 = new ColumnMapping("AB", "col5");
        assertEquals(27, mapping5.getColumnIndex());
    }

    @Test
    public void testNumericColumnIndex() {
        ColumnMapping mapping1 = new ColumnMapping("0", "col1");
        assertEquals(0, mapping1.getColumnIndex());

        ColumnMapping mapping2 = new ColumnMapping("1", "col2");
        assertEquals(1, mapping2.getColumnIndex());

        ColumnMapping mapping3 = new ColumnMapping("25", "col3");
        assertEquals(25, mapping3.getColumnIndex());
    }

    @Test
    public void testCaseInsensitive() {
        ColumnMapping mapping1 = new ColumnMapping("a", "col1");
        assertEquals(0, mapping1.getColumnIndex());

        ColumnMapping mapping2 = new ColumnMapping("aa", "col2");
        assertEquals(26, mapping2.getColumnIndex());
    }

    @Test
    public void testInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            new ColumnMapping(null, "col1");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new ColumnMapping("A", null);
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new ColumnMapping("", "col1");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            new ColumnMapping("A", "");
        });
    }

    @Test
    public void testInvalidColumnLetter() {
        assertThrows(IllegalArgumentException.class, () -> {
            ColumnMapping mapping = new ColumnMapping("1A", "col1");
            mapping.getColumnIndex(); // This should throw when trying to parse
        });
    }

    @Test
    public void testEqualsAndHashCode() {
        ColumnMapping mapping1 = new ColumnMapping("A", "col1");
        ColumnMapping mapping2 = new ColumnMapping("A", "col1");
        ColumnMapping mapping3 = new ColumnMapping("B", "col1");

        assertEquals(mapping1, mapping2);
        assertNotEquals(mapping1, mapping3);
        assertEquals(mapping1.hashCode(), mapping2.hashCode());
    }

    @Test
    public void testToString() {
        ColumnMapping mapping = new ColumnMapping("A", "col1");
        String toString = mapping.toString();
        assertTrue(toString.contains("A"));
        assertTrue(toString.contains("col1"));
        assertTrue(toString.contains("0")); // resolved index
    }

    @Test
    public void testDataTypeHandling() {
        // Test with data type
        ColumnMapping mappingWithType = new ColumnMapping("A", "col1", "DECIMAL");
        assertEquals("DECIMAL", mappingWithType.getDataType());
        assertEquals("DECIMAL", mappingWithType.getBaseDataType());
        assertTrue(mappingWithType.hasDataType());

        // Test with data type containing size
        ColumnMapping mappingWithSize = new ColumnMapping("B", "col2", "VARCHAR(255)");
        assertEquals("VARCHAR(255)", mappingWithSize.getDataType());
        assertEquals("VARCHAR", mappingWithSize.getBaseDataType());
        assertTrue(mappingWithSize.hasDataType());

        // Test without data type
        ColumnMapping mappingWithoutType = new ColumnMapping("C", "col3");
        assertNull(mappingWithoutType.getDataType());
        assertNull(mappingWithoutType.getBaseDataType());
        assertFalse(mappingWithoutType.hasDataType());

        // Test with null data type
        ColumnMapping mappingNullType = new ColumnMapping("D", "col4", null);
        assertNull(mappingNullType.getDataType());
        assertNull(mappingNullType.getBaseDataType());
        assertFalse(mappingNullType.hasDataType());
    }
}
