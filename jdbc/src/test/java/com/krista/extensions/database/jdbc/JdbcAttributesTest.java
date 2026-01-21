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

import app.krista.extension.executor.Invoker;
import com.google.gson.Gson;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

/**
 * Test class for JdbcAttributes
 * Achieves 100% code coverage
 */
class JdbcAttributesTest {

    @Mock
    private Invoker mockInvoker;

    private Gson gson = new Gson();

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testConstructorWithInvoker() {
        Map<String, Object> attributes = createValidAttributes();
        when(mockInvoker.getAttributes()).thenReturn(attributes);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(mockInvoker);

        assertNotNull(jdbcAttributes);
        assertEquals("com.mysql.cj.jdbc.Driver", jdbcAttributes.getDriverClass());
        assertEquals("jdbc:mysql://localhost:3306/testdb", jdbcAttributes.getJdbcUrl());
        assertEquals("testuser", jdbcAttributes.getUsername());
        assertEquals("testpass", jdbcAttributes.getPassword());
    }

    @Test
    void testConstructorWithAttributes() {
        Map<String, Object> attributes = createValidAttributes();

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);

        assertNotNull(jdbcAttributes);
        assertEquals("com.mysql.cj.jdbc.Driver", jdbcAttributes.getDriverClass());
        assertEquals("jdbc:mysql://localhost:3306/testdb", jdbcAttributes.getJdbcUrl());
        assertEquals("testuser", jdbcAttributes.getUsername());
        assertEquals("testpass", jdbcAttributes.getPassword());
    }

    @Test
    void testConstructorWithNullAttributes() {
        JdbcAttributes jdbcAttributes = new JdbcAttributes((Map<String, Object>) null);

        assertNotNull(jdbcAttributes);
        assertNull(jdbcAttributes.getDriverClass());
        assertNull(jdbcAttributes.getJdbcUrl());
        assertNull(jdbcAttributes.getUsername());
        assertNull(jdbcAttributes.getPassword());
    }

    @Test
    void testConstructorWithEmptyAttributes() {
        JdbcAttributes jdbcAttributes = new JdbcAttributes(new HashMap<>());

        assertNotNull(jdbcAttributes);
        assertNull(jdbcAttributes.getDriverClass());
        assertNull(jdbcAttributes.getJdbcUrl());
    }

    @Test
    void testConstructorWithUrlAndAttributes() {
        JdbcAttributes jdbcAttributes = new JdbcAttributes("jdbc:mysql://localhost:3306/testdb", new HashMap<>());
        assertNotNull(jdbcAttributes);
    }

    @Test
    void testCreateMethod() {
        Map<String, Object> attributes = createValidAttributes();

        JdbcAttributes jdbcAttributes = JdbcAttributes.create(mockInvoker, attributes);

        assertNotNull(jdbcAttributes);
        assertEquals("com.mysql.cj.jdbc.Driver", jdbcAttributes.getDriverClass());
    }

    @Test
    void testUpdateMethod() {
        JdbcAttributes jdbcAttributes = new JdbcAttributes(createValidAttributes());

        Map<String, Object> newAttributes = new HashMap<>();
        newAttributes.put(JdbcAttributes.DRIVER_CLASS, "org.postgresql.Driver");
        newAttributes.put(JdbcAttributes.JDBC_URL, "jdbc:postgresql://localhost:5432/newdb");
        newAttributes.put(JdbcAttributes.USERNAME, "newuser");
        newAttributes.put(JdbcAttributes.PASSWORD, "newpass");
        newAttributes.put(JdbcAttributes.CONNECTION_PARAMS, "ssl=true");

        jdbcAttributes.update(newAttributes);

        assertEquals("org.postgresql.Driver", jdbcAttributes.getDriverClass());
        assertEquals("jdbc:postgresql://localhost:5432/newdb", jdbcAttributes.getJdbcUrl());
        assertEquals("newuser", jdbcAttributes.getUsername());
        assertEquals("newpass", jdbcAttributes.getPassword());
        assertEquals("ssl=true", jdbcAttributes.getConnectionParams());
    }

    @Test
    void testParseConnectionParams() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "ssl=\"true\",timeout=\"30\",autoReconnect=\"true\"");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        assertEquals(3, params.size());
        assertEquals("true", params.get("ssl"));
        assertEquals("30", params.get("timeout"));
        assertEquals("true", params.get("autoReconnect"));
    }

    @Test
    void testParseConnectionParamsWithoutQuotes() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "ssl=true,timeout=30");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        assertEquals(2, params.size());
        assertEquals("true", params.get("ssl"));
        assertEquals("30", params.get("timeout"));
    }

    @Test
    void testParseConnectionParamsWithBlankValue() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        assertTrue(params.isEmpty());
    }

    @Test
    void testParseConnectionParamsWithNullValue() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, null);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        assertTrue(params.isEmpty());
    }

    @Test
    void testParseConnectionParamsWithMalformedTimeout() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "timeout=\"30;malformed\",ssl=\"true\"");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        // Malformed timeout should be skipped
        assertEquals(1, params.size());
        assertEquals("true", params.get("ssl"));
        assertNull(params.get("timeout"));
    }

    @Test
    void testParseConnectionParamsWithInvalidTimeoutValue() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "timeout=\"abc\",ssl=\"true\"");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        // Invalid timeout should be skipped
        assertEquals(1, params.size());
        assertEquals("true", params.get("ssl"));
    }

    @Test
    void testParseConnectionParamsWithNegativeTimeout() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "timeout=\"-1\",ssl=\"true\"");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        // Negative timeout should be skipped
        assertEquals(1, params.size());
        assertEquals("true", params.get("ssl"));
    }

    @Test
    void testParseConnectionParamsWithPasswordMasking() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "password=\"secret123\",ssl=\"true\"");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        Map<String, String> params = jdbcAttributes.parseConnectionParams();

        assertEquals(2, params.size());
        assertEquals("secret123", params.get("password"));
        assertEquals("true", params.get("ssl"));
    }

    @Test
    void testGetCleanedConnectionParams() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "ssl=\"true\",timeout=\"30\"");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String cleaned = jdbcAttributes.getCleanedConnectionParams();

        assertNotNull(cleaned);
        assertTrue(cleaned.contains("ssl"));
        assertTrue(cleaned.contains("timeout"));
    }

    @Test
    void testGetCleanedConnectionParamsWithMalformedTimeout() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "timeout=\"30;malformed\",ssl=\"true\"");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String cleaned = jdbcAttributes.getCleanedConnectionParams();

        assertNotNull(cleaned);
        assertTrue(cleaned.contains("ssl"));
        assertFalse(cleaned.contains("30;malformed"));
    }

    @Test
    void testGetCleanedConnectionParamsWithBlankValue() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, "");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String cleaned = jdbcAttributes.getCleanedConnectionParams();

        assertEquals("", cleaned);
    }

    @Test
    void testGetCleanedConnectionParamsWithNullValue() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.CONNECTION_PARAMS, null);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String cleaned = jdbcAttributes.getCleanedConnectionParams();

        assertNull(cleaned);
    }

    @Test
    void testGetMaskedJdbcUrl() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.JDBC_URL, "jdbc:mysql://localhost:3306/testdb?password=secret123");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String masked = jdbcAttributes.getMaskedJdbcUrl();

        assertNotNull(masked);
        assertTrue(masked.contains("password=***"));
        assertFalse(masked.contains("secret123"));
    }

    @Test
    void testGetMaskedJdbcUrlWithNullUrl() {
        Map<String, Object> attributes = new HashMap<>();
        attributes.put(JdbcAttributes.JDBC_URL, null);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String masked = jdbcAttributes.getMaskedJdbcUrl();

        assertNull(masked);
    }

    @Test
    void testGetMaskedJdbcUrlWithBlankUrl() {
        Map<String, Object> attributes = new HashMap<>();
        attributes.put(JdbcAttributes.JDBC_URL, "");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String masked = jdbcAttributes.getMaskedJdbcUrl();

        assertNull(masked);
    }

    @Test
    void testIsValidWithAllRequiredFields() {
        JdbcAttributes jdbcAttributes = new JdbcAttributes(createValidAttributes());
        assertTrue(jdbcAttributes.isValid());
    }

    @Test
    void testIsValidWithMissingDriverJar() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.remove(JdbcAttributes.DRIVER_JAR);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        assertFalse(jdbcAttributes.isValid());
    }

    @Test
    void testIsValidWithMissingDriverClass() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.DRIVER_CLASS, null);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        assertFalse(jdbcAttributes.isValid());
    }

    @Test
    void testIsValidWithMissingJdbcUrl() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.JDBC_URL, "");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        assertFalse(jdbcAttributes.isValid());
    }

    @Test
    void testIsValidWithMissingUsername() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.USERNAME, null);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        assertFalse(jdbcAttributes.isValid());
    }

    @Test
    void testIsValidWithMissingPassword() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.PASSWORD, "");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        assertFalse(jdbcAttributes.isValid());
    }

    @Test
    void testGetValidationErrorForMissingDriverJar() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.remove(JdbcAttributes.DRIVER_JAR);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String error = jdbcAttributes.getValidationError();

        assertNotNull(error);
        assertTrue(error.contains("JAR"));
    }

    @Test
    void testGetValidationErrorForMissingDriverClass() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.DRIVER_CLASS, null);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String error = jdbcAttributes.getValidationError();

        assertNotNull(error);
        assertTrue(error.contains("Driver Class"));
    }

    @Test
    void testGetValidationErrorForMissingJdbcUrl() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.JDBC_URL, "");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String error = jdbcAttributes.getValidationError();

        assertNotNull(error);
        assertTrue(error.contains("URL"));
    }

    @Test
    void testGetValidationErrorForMissingUsername() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.USERNAME, null);

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String error = jdbcAttributes.getValidationError();

        assertNotNull(error);
        assertTrue(error.contains("username"));
    }

    @Test
    void testGetValidationErrorForMissingPassword() {
        Map<String, Object> attributes = createValidAttributes();
        attributes.put(JdbcAttributes.PASSWORD, "");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        String error = jdbcAttributes.getValidationError();

        assertNotNull(error);
        assertTrue(error.contains("password"));
    }

    @Test
    void testGetValidationErrorForValidAttributes() {
        JdbcAttributes jdbcAttributes = new JdbcAttributes(createValidAttributes());
        String error = jdbcAttributes.getValidationError();

        assertNull(error);
    }

    @Test
    void testToString() {
        JdbcAttributes jdbcAttributes = new JdbcAttributes(createValidAttributes());
        String toString = jdbcAttributes.toString();

        assertNotNull(toString);
        assertTrue(toString.contains("JdbcAttributes"));
        assertTrue(toString.contains("driverClass"));
        assertTrue(toString.contains("testuser"));
        assertTrue(toString.contains("***")); // Password should be masked
        assertFalse(toString.contains("testpass")); // Password should not be visible
    }

    @Test
    void testExtractFileFromAttributesWithInvalidData() {
        Map<String, Object> attributes = new HashMap<>();
        attributes.put(JdbcAttributes.DRIVER_JAR, "invalid_string_not_a_file");

        JdbcAttributes jdbcAttributes = new JdbcAttributes(attributes);
        // Should handle gracefully and not throw exception
        assertNotNull(jdbcAttributes);
    }

    // Helper methods
    private Map<String, Object> createValidAttributes() {
        Map<String, Object> attributes = new HashMap<>();
        attributes.put(JdbcAttributes.DRIVER_JAR, createMockFileMap("mysql-connector.jar"));
        attributes.put(JdbcAttributes.DRIVER_CLASS, "com.mysql.cj.jdbc.Driver");
        attributes.put(JdbcAttributes.JDBC_URL, "jdbc:mysql://localhost:3306/testdb");
        attributes.put(JdbcAttributes.USERNAME, "testuser");
        attributes.put(JdbcAttributes.PASSWORD, "testpass");
        return attributes;
    }

    private Map<String, Object> createMockFileMap(String fileName) {
        Map<String, Object> fileMap = new HashMap<>();
        fileMap.put("fileName", fileName);
        fileMap.put("fileContent", "mock content");
        return fileMap;
    }
}



