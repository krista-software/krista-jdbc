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

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for Constants
 * Achieves 100% code coverage
 */
class ConstantsTest {

    @Test
    void testExtensionMetadataConstants() {
        assertEquals("Generic JDBC", Constants.EXTENSION_NAME);
        assertEquals("1.0.0", Constants.EXTENSION_VERSION);
        assertEquals("Generic JDBC Database Extension for connecting to any JDBC-compatible database",
                Constants.EXTENSION_DESCRIPTION);
    }

    @Test
    void testConnectionTimeoutConstants() {
        assertEquals(30, Constants.DEFAULT_CONNECTION_TIMEOUT);
        assertEquals(60, Constants.DEFAULT_QUERY_TIMEOUT);
    }

    @Test
    void testErrorMessageConstants() {
        assertNotNull(Constants.ERROR_DRIVER_LOAD_FAILED);
        assertTrue(Constants.ERROR_DRIVER_LOAD_FAILED.contains("JDBC driver"));

        assertNotNull(Constants.ERROR_CONNECTION_FAILED);
        assertTrue(Constants.ERROR_CONNECTION_FAILED.contains("database"));

        assertNotNull(Constants.ERROR_INVALID_ATTRIBUTES);
        assertNotNull(Constants.ERROR_DRIVER_JAR_MISSING);
        assertNotNull(Constants.ERROR_DRIVER_CLASS_MISSING);
        assertNotNull(Constants.ERROR_JDBC_URL_MISSING);
        assertNotNull(Constants.ERROR_USERNAME_MISSING);
        assertNotNull(Constants.ERROR_PASSWORD_MISSING);
    }

    @Test
    void testSuccessMessageConstants() {
        assertEquals("Database connection test successful", Constants.SUCCESS_CONNECTION_TEST);
        assertEquals("JDBC driver loaded successfully", Constants.SUCCESS_DRIVER_LOADED);
    }

    @Test
    void testLogMessageConstants() {
        assertEquals("Testing database connection", Constants.LOG_TESTING_CONNECTION);
        assertEquals("Loading JDBC driver", Constants.LOG_LOADING_DRIVER);
        assertEquals("Using cached JDBC driver", Constants.LOG_DRIVER_CACHED);
        assertEquals("Clearing driver cache", Constants.LOG_CLEARING_CACHE);
        assertEquals("JDBC Extension loaded", Constants.LOG_EXTENSION_LOADED);
        assertEquals("JDBC Extension unloaded", Constants.LOG_EXTENSION_UNLOADED);
        assertEquals("Extension attributes updated", Constants.LOG_ATTRIBUTES_UPDATED);
    }

    @Test
    void testCommonDriverClassConstants() {
        assertEquals("com.mysql.cj.jdbc.Driver", Constants.MYSQL_DRIVER_CLASS);
        assertEquals("org.postgresql.Driver", Constants.POSTGRESQL_DRIVER_CLASS);
        assertEquals("oracle.jdbc.driver.OracleDriver", Constants.ORACLE_DRIVER_CLASS);
        assertEquals("com.microsoft.sqlserver.jdbc.SQLServerDriver", Constants.SQL_SERVER_DRIVER_CLASS);
        assertEquals("org.h2.Driver", Constants.H2_DRIVER_CLASS);
        assertEquals("org.sqlite.JDBC", Constants.SQLITE_DRIVER_CLASS);
    }

    @Test
    void testCommonUrlPatternConstants() {
        assertEquals("jdbc:mysql://hostname:port/database", Constants.MYSQL_URL_PATTERN);
        assertEquals("jdbc:postgresql://hostname:port/database", Constants.POSTGRESQL_URL_PATTERN);
        assertEquals("jdbc:oracle:thin:@hostname:port:sid", Constants.ORACLE_URL_PATTERN);
        assertEquals("jdbc:sqlserver://hostname:port;databaseName=database", Constants.SQL_SERVER_URL_PATTERN);
        assertEquals("jdbc:h2:mem:database or jdbc:h2:file:path", Constants.H2_URL_PATTERN);
        assertEquals("jdbc:sqlite:path/to/database.db", Constants.SQLITE_URL_PATTERN);
    }

    @Test
    void testCommonFieldNameConstants() {
        assertEquals("Success", Constants.FIELD_SUCCESS);
        assertEquals("Message", Constants.FIELD_MESSAGE);
        assertEquals("Entities", Constants.FIELD_ENTITIES);
        assertEquals("Number Value", Constants.FIELD_NUMBER_VALUE);
        assertEquals("Text Value", Constants.FIELD_TEXT_VALUE);
        assertEquals("Rows Affected", Constants.FIELD_AFFECTED);
        assertEquals("Values", Constants.FIELD_VALUES);
    }

    @Test
    void testAllConstantsAreNotNull() {
        // Verify all constants are properly initialized
        assertNotNull(Constants.EXTENSION_NAME);
        assertNotNull(Constants.EXTENSION_VERSION);
        assertNotNull(Constants.EXTENSION_DESCRIPTION);
        assertNotNull(Constants.ERROR_DRIVER_LOAD_FAILED);
        assertNotNull(Constants.ERROR_CONNECTION_FAILED);
        assertNotNull(Constants.ERROR_INVALID_ATTRIBUTES);
        assertNotNull(Constants.ERROR_DRIVER_JAR_MISSING);
        assertNotNull(Constants.ERROR_DRIVER_CLASS_MISSING);
        assertNotNull(Constants.ERROR_JDBC_URL_MISSING);
        assertNotNull(Constants.ERROR_USERNAME_MISSING);
        assertNotNull(Constants.ERROR_PASSWORD_MISSING);
        assertNotNull(Constants.SUCCESS_CONNECTION_TEST);
        assertNotNull(Constants.SUCCESS_DRIVER_LOADED);
        assertNotNull(Constants.LOG_TESTING_CONNECTION);
        assertNotNull(Constants.LOG_LOADING_DRIVER);
        assertNotNull(Constants.LOG_DRIVER_CACHED);
        assertNotNull(Constants.LOG_CLEARING_CACHE);
        assertNotNull(Constants.LOG_EXTENSION_LOADED);
        assertNotNull(Constants.LOG_EXTENSION_UNLOADED);
        assertNotNull(Constants.LOG_ATTRIBUTES_UPDATED);
    }
}

