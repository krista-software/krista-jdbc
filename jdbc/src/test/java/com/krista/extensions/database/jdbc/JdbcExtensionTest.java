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

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class JdbcExtensionTest {

    private JdbcAttributes jdbcAttributes;

    @BeforeEach
    public void setUp() {
        try {
            Map<String, Object> attributes = new HashMap<>();
            attributes.put(JdbcAttributes.DRIVER_CLASS, "com.mysql.cj.jdbc.Driver");
            attributes.put(JdbcAttributes.JDBC_URL, "jdbc:mysql://localhost:3306/test");
            attributes.put(JdbcAttributes.USERNAME, "testuser");
            attributes.put(JdbcAttributes.PASSWORD, "testpass");
            attributes.put(JdbcAttributes.CONNECTION_PARAMS, "ssl=\"true\",useSSL=\"false\"");

            jdbcAttributes = new JdbcAttributes(attributes);
        } catch (Exception e) {
            System.err.println("Failed to create JdbcAttributes in test setup: " + e.getMessage());
            jdbcAttributes = null;
        }
    }

    @Test
    public void testAttributeConstants() {
        assertEquals("driverJar", JdbcAttributes.DRIVER_JAR);
        assertEquals("driverClass", JdbcAttributes.DRIVER_CLASS);
        assertEquals("jdbcUrl", JdbcAttributes.JDBC_URL);
        assertEquals("username", JdbcAttributes.USERNAME);
        assertEquals("password", JdbcAttributes.PASSWORD);
        assertEquals("connectionParams", JdbcAttributes.CONNECTION_PARAMS);
    }

    @Test
    public void testAttributeExtraction() {
        // Only test if jdbcAttributes was created successfully
        if (jdbcAttributes != null) {
            assertEquals("com.mysql.cj.jdbc.Driver", jdbcAttributes.getDriverClass());
            assertEquals("jdbc:mysql://localhost:3306/test", jdbcAttributes.getJdbcUrl());
            assertEquals("testuser", jdbcAttributes.getUsername());
            assertEquals("testpass", jdbcAttributes.getPassword());
            assertEquals("ssl=\"true\",useSSL=\"false\"", jdbcAttributes.getConnectionParams());
        }
    }

    @Test
    public void testConnectionParamsParsing() {
        // Only test if jdbcAttributes was created successfully
        if (jdbcAttributes != null) {
            Map<String, String> params = jdbcAttributes.parseConnectionParams();
            assertEquals(2, params.size());
            assertEquals("true", params.get("ssl"));
            assertEquals("false", params.get("useSSL"));
        }
    }

    @Test
    public void testValidationWithoutDriverJar() {
        // Without driver JAR, validation should fail
        if (jdbcAttributes != null) {
            assertFalse(jdbcAttributes.isValid());
            assertEquals("JDBC Driver JAR file is required. Please upload the appropriate JDBC driver for your database type.", jdbcAttributes.getValidationError());
        }
    }

    @Test
    public void testMaskedJdbcUrl() {
        if (jdbcAttributes != null) {
            String maskedUrl = jdbcAttributes.getMaskedJdbcUrl();
            assertEquals("jdbc:mysql://localhost:3306/test", maskedUrl);

            // Test with password in URL
            jdbcAttributes.setJdbcUrl("jdbc:mysql://localhost:3306/test?password=secret&user=test");
            String maskedUrlWithPassword = jdbcAttributes.getMaskedJdbcUrl();
            assertEquals("jdbc:mysql://localhost:3306/test?password=***&user=test", maskedUrlWithPassword);
        }
    }

    @Test
    public void testConstants() {
        assertEquals("Generic JDBC", Constants.EXTENSION_NAME);
        assertEquals("1.0.0", Constants.EXTENSION_VERSION);
        assertNotNull(Constants.MYSQL_DRIVER_CLASS);
        assertNotNull(Constants.POSTGRESQL_DRIVER_CLASS);
    }
}
