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

import app.krista.extension.executor.ExtensionResponse;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for LoadResult class
 */
public class LoadResultTest {

    @Test
    public void testSuccessfulLoad() {
        LoadResult result = new LoadResult("LOAD_123");
        result.setTotalRecords(100);
        result.setSuccessfulRecords(100);
        result.setFinalStatus();

        assertEquals("Success", result.getResult());
        assertTrue(result.getMessage().contains("Successfully loaded 100 records"));
        assertTrue(result.getMessage().contains("LOAD_123"));
        assertTrue(result.isSuccess());
        assertFalse(result.isPartial());
        assertFalse(result.isFailure());
    }

    @Test
    public void testPartialLoad() {
        LoadResult result = new LoadResult("LOAD_456");
        result.setTotalRecords(100);
        result.setSuccessfulRecords(75);
        result.addFailedRecord(10, "Data type mismatch");
        result.addFailedRecord(25, "Constraint violation");
        result.setFinalStatus();

        assertEquals("Partial", result.getResult());
        assertTrue(result.getMessage().contains("Partially loaded 75 of 100 records"));
        assertTrue(result.getMessage().contains("25 failed"));
        assertTrue(result.getMessage().contains("LOAD_456"));
        assertFalse(result.isSuccess());
        assertTrue(result.isPartial());
        assertFalse(result.isFailure());
        assertEquals(2, result.getFailedRecords().size());
    }

    @Test
    public void testFailedLoad() {
        LoadResult result = new LoadResult("LOAD_789");
        result.setTotalRecords(100);
        result.setSuccessfulRecords(0);
        result.setFinalStatus();

        assertEquals("Failure", result.getResult());
        assertTrue(result.getMessage().contains("Failed to load any records"));
        assertTrue(result.getMessage().contains("100 total"));
        assertFalse(result.isSuccess());
        assertFalse(result.isPartial());
        assertTrue(result.isFailure());
    }

    @Test
    public void testNoRecords() {
        LoadResult result = new LoadResult();
        result.setTotalRecords(0);
        result.setSuccessfulRecords(0);
        result.setFinalStatus();

        assertEquals("Failure", result.getResult());
        assertTrue(result.getMessage().contains("No records were processed"));
    }

    @Test
    public void testIncrementMethods() {
        LoadResult result = new LoadResult();

        result.incrementTotalRecords();
        result.incrementTotalRecords();
        result.incrementSuccessfulRecords();

        assertEquals(2, result.getTotalRecords());
        assertEquals(1, result.getSuccessfulRecords());
        assertEquals(1, result.getFailedRecordCount());
    }

    @Test
    public void testAddMethods() {
        LoadResult result = new LoadResult();

        result.addTotalRecords(50);
        result.addSuccessfulRecords(30);

        assertEquals(50, result.getTotalRecords());
        assertEquals(30, result.getSuccessfulRecords());
        assertEquals(20, result.getFailedRecordCount());
    }

    @Test
    public void testAddFailedRecord() {
        LoadResult result = new LoadResult();

        result.addFailedRecord(5, "Error message");
        result.addFailedRecord(10, null); // Should handle null reason

        assertEquals(2, result.getFailedRecords().size());
        assertEquals(5, result.getFailedRecords().get(0).get("Row Number"));
        assertEquals("Error message", result.getFailedRecords().get(0).get("Reason"));
        assertEquals(10, result.getFailedRecords().get(1).get("Row Number"));
        assertEquals("Unknown error", result.getFailedRecords().get(1).get("Reason"));
    }

    @Test
    public void testToExtensionResponse() {
        LoadResult result = new LoadResult("LOAD_TEST");
        result.setTotalRecords(10);
        result.setSuccessfulRecords(8);
        result.addFailedRecord(3, "Test error");
        result.setFinalStatus();

        ExtensionResponse response = result.toExtensionResponse();

        assertNotNull(response);
        // Note: We can't easily test the actual field values without knowing the internal structure
        // of ExtensionResponse, but we can verify the method doesn't throw exceptions
    }
}
