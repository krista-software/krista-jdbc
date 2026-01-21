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

package com.krista.extensions.database.jdbc.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for MappingService to verify mapping configurations
 */
public class MappingServiceTest {

    private MappingService mappingService;

    @BeforeEach
    void setUp() {
        mappingService = new MappingService();
    }

    @Test
    void testGetStockStatusMapping() {
        // Test Stock Status mapping
        List<Map<String, Object>> stockMapping = mappingService.getMappingForSheet("Stock Status");

        assertNotNull(stockMapping);
        assertEquals(43, stockMapping.size(), "Stock Status should have 43 columns (A to AQ)");

        // Verify first few mappings
        Map<String, Object> firstMapping = stockMapping.get(0);
        assertEquals("A", firstMapping.get("Excel Column Index"));
        assertEquals("branch", firstMapping.get("Table Column Name"));
        assertEquals("INT", firstMapping.get("Data Type"));

        Map<String, Object> secondMapping = stockMapping.get(1);
        assertEquals("B", secondMapping.get("Excel Column Index"));
        assertEquals("branch_des", secondMapping.get("Table Column Name"));
        assertEquals("VARCHAR(255)", secondMapping.get("Data Type"));

        // Verify last mapping
        Map<String, Object> lastMapping = stockMapping.get(42);
        assertEquals("AQ", lastMapping.get("Excel Column Index"));
        assertEquals("last_activity", lastMapping.get("Table Column Name"));
        assertEquals("DATE", lastMapping.get("Data Type"));
    }

    @Test
    void testGetSCMReportMapping() {
        // Test SCM Report mapping
        List<Map<String, Object>> scmMapping = mappingService.getMappingForSheet("SCM Report");

        assertNotNull(scmMapping);
        assertEquals(85, scmMapping.size(), "SCM Report should have 85 columns (A to CG with duplicate defer_msgs)");

        // Verify first few mappings
        Map<String, Object> firstMapping = scmMapping.get(0);
        assertEquals("A", firstMapping.get("Excel Column Index"));
        assertEquals("item", firstMapping.get("Table Column Name"));
        assertEquals("VARCHAR(100)", firstMapping.get("Data Type"));

        Map<String, Object> secondMapping = scmMapping.get(1);
        assertEquals("B", secondMapping.get("Excel Column Index"));
        assertEquals("peg", secondMapping.get("Table Column Name"));
        assertEquals("VARCHAR(100)", secondMapping.get("Data Type"));

        // Verify some middle mappings
        Map<String, Object> beginningBalanceMapping = scmMapping.get(32); // Should be AG (beginning_balance)
        assertEquals("AG", beginningBalanceMapping.get("Excel Column Index"));
        assertEquals("beginning_balance", beginningBalanceMapping.get("Table Column Name"));
        assertEquals("DECIMAL", beginningBalanceMapping.get("Data Type"));

        // Verify first daily shortage column
        Map<String, Object> dailyMapping = scmMapping.get(33); // Should be AH (curr_shortage_daily1)
        assertEquals("AH", dailyMapping.get("Excel Column Index"));
        assertEquals("curr_shortage_daily1", dailyMapping.get("Table Column Name"));
        assertEquals("DECIMAL", dailyMapping.get("Data Type"));

        // Verify last mapping
        Map<String, Object> lastMapping = scmMapping.get(84);
        assertEquals("CG", lastMapping.get("Excel Column Index"));
        assertEquals("total_for_open_pos", lastMapping.get("Table Column Name"));
        assertEquals("DECIMAL", lastMapping.get("Data Type"));
    }

    @Test
    void testUnsupportedSheetType() {
        // Test unsupported sheet type
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> mappingService.getMappingForSheet("Unknown Sheet")
        );

        assertTrue(exception.getMessage().contains("Unsupported sheet type"));
        assertTrue(exception.getMessage().contains("Unknown Sheet"));
    }

    @Test
    void testNullSheetName() {
        // Test null sheet name
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> mappingService.getMappingForSheet(null)
        );

        assertEquals("Sheet name is required", exception.getMessage());
    }

    @Test
    void testEmptySheetName() {
        // Test empty sheet name
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> mappingService.getMappingForSheet("   ")
        );

        assertEquals("Sheet name is required", exception.getMessage());
    }

    @Test
    void testGetCRPMapping() {
        // Test CRP mapping
        List<Map<String, Object>> crpMapping = mappingService.getMappingForSheet("CRP");

        assertNotNull(crpMapping);
        assertEquals(23, crpMapping.size(), "CRP should have 23 columns (A to W)");

        // Verify first few mappings
        Map<String, Object> firstMapping = crpMapping.get(0);
        assertEquals("A", firstMapping.get("Excel Column Index"));
        assertEquals("document_number", firstMapping.get("Table Column Name"));
        assertEquals("VARCHAR(50)", firstMapping.get("Data Type"));

        // Verify a middle mapping
        Map<String, Object> middleMapping = crpMapping.get(9); // Column J
        assertEquals("J", middleMapping.get("Excel Column Index"));
        assertEquals("component_description", middleMapping.get("Table Column Name"));
        assertEquals("TEXT", middleMapping.get("Data Type"));

        // Verify last mapping
        Map<String, Object> lastMapping = crpMapping.get(22); // Column W
        assertEquals("W", lastMapping.get("Excel Column Index"));
        assertEquals("setup_by", lastMapping.get("Table Column Name"));
        assertEquals("INTEGER", lastMapping.get("Data Type"));
    }

    @Test
    void testGetSupportedSheetTypes() {
        // Test supported sheet types
        List<String> supportedTypes = mappingService.getSupportedSheetTypes();

        assertNotNull(supportedTypes);
        assertEquals(3, supportedTypes.size());
        assertTrue(supportedTypes.contains("Stock Status"));
        assertTrue(supportedTypes.contains("SCM Report"));
        assertTrue(supportedTypes.contains("CRP"));
    }
}
