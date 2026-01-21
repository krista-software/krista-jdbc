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

package com.krista.extensions.database.jdbc;

import com.krista.extensions.database.jdbc.model.ColumnMapping;
import com.krista.extensions.database.jdbc.model.LoadResult;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Simple test to verify basic functionality
 */
public class SimpleTest {

    @Test
    public void testColumnMappingBasic() {
        ColumnMapping mapping = new ColumnMapping("A", "test_column");
        assertEquals(0, mapping.getColumnIndex());
        assertEquals("A", mapping.getExcelColumnIndex());
        assertEquals("test_column", mapping.getTableColumnName());
    }

    @Test
    public void testLoadResultBasic() {
        LoadResult result = new LoadResult("TEST_LOAD");
        result.setTotalRecords(10);
        result.setSuccessfulRecords(8);
        result.addFailedRecord(5, "Test error");
        result.setFinalStatus();

        assertEquals("Partial", result.getResult());
        assertEquals(10, result.getTotalRecords());
        assertEquals(8, result.getSuccessfulRecords());
        assertEquals(1, result.getFailedRecords().size());
    }

    @Test
    public void testConstants() {
        assertEquals("driverJar", JdbcAttributes.DRIVER_JAR);
        assertEquals("driverClass", JdbcAttributes.DRIVER_CLASS);
        assertEquals("jdbcUrl", JdbcAttributes.JDBC_URL);
    }
}
