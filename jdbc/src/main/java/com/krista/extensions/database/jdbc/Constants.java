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

/**
 * Constants for the JDBC Extension
 */
public class Constants {

    // Extension metadata
    public static final String EXTENSION_NAME = "Generic JDBC";
    public static final String EXTENSION_VERSION = "1.0.0";
    public static final String EXTENSION_DESCRIPTION = "Generic JDBC Database Extension for connecting to any JDBC-compatible database";

    // Connection timeout settings
    public static final int DEFAULT_CONNECTION_TIMEOUT = 30; // seconds
    public static final int DEFAULT_QUERY_TIMEOUT = 60; // seconds

    // Error messages - User-friendly and actionable
    public static final String ERROR_DRIVER_LOAD_FAILED = "Unable to load the JDBC driver. Please verify the driver JAR file is correct and the driver class name matches your database type. See the Database Setup guide for help.";
    public static final String ERROR_CONNECTION_FAILED = "Cannot connect to the database. Please check that the database server is running, the JDBC URL is correct, and network connectivity is available.";
    public static final String ERROR_INVALID_ATTRIBUTES = "The connection configuration is incomplete or invalid. Please review all required fields in the Extension Configuration.";
    public static final String ERROR_DRIVER_JAR_MISSING = "JDBC Driver JAR file is required. Please upload the appropriate JDBC driver for your database type.";
    public static final String ERROR_DRIVER_CLASS_MISSING = "JDBC Driver Class Name is required. Please enter the fully qualified driver class name (e.g., com.mysql.cj.jdbc.Driver for MySQL).";
    public static final String ERROR_JDBC_URL_MISSING = "JDBC URL is required. Please enter the database connection URL in the format: jdbc:database://hostname:port/database_name";
    public static final String ERROR_USERNAME_MISSING = "Database username is required. Please enter the username for database authentication.";
    public static final String ERROR_PASSWORD_MISSING = "Database password is required. Please enter the password for database authentication.";

    // Success messages
    public static final String SUCCESS_CONNECTION_TEST = "Database connection test successful";
    public static final String SUCCESS_DRIVER_LOADED = "JDBC driver loaded successfully";

    // Log messages
    public static final String LOG_TESTING_CONNECTION = "Testing database connection";
    public static final String LOG_LOADING_DRIVER = "Loading JDBC driver";
    public static final String LOG_DRIVER_CACHED = "Using cached JDBC driver";
    public static final String LOG_CLEARING_CACHE = "Clearing driver cache";
    public static final String LOG_EXTENSION_LOADED = "JDBC Extension loaded";
    public static final String LOG_EXTENSION_UNLOADED = "JDBC Extension unloaded";
    public static final String LOG_ATTRIBUTES_UPDATED = "Extension attributes updated";

    // Common JDBC driver classes (for reference/documentation)
    public static final String MYSQL_DRIVER_CLASS = "com.mysql.cj.jdbc.Driver";
    public static final String POSTGRESQL_DRIVER_CLASS = "org.postgresql.Driver";
    public static final String ORACLE_DRIVER_CLASS = "oracle.jdbc.driver.OracleDriver";
    public static final String SQL_SERVER_DRIVER_CLASS = "com.microsoft.sqlserver.jdbc.SQLServerDriver";
    public static final String H2_DRIVER_CLASS = "org.h2.Driver";
    public static final String SQLITE_DRIVER_CLASS = "org.sqlite.JDBC";

    // Common JDBC URL patterns (for reference/documentation)
    public static final String MYSQL_URL_PATTERN = "jdbc:mysql://hostname:port/database";
    public static final String POSTGRESQL_URL_PATTERN = "jdbc:postgresql://hostname:port/database";
    public static final String ORACLE_URL_PATTERN = "jdbc:oracle:thin:@hostname:port:sid";
    public static final String SQL_SERVER_URL_PATTERN = "jdbc:sqlserver://hostname:port;databaseName=database";
    public static final String H2_URL_PATTERN = "jdbc:h2:mem:database or jdbc:h2:file:path";
    public static final String SQLITE_URL_PATTERN = "jdbc:sqlite:path/to/database.db";

    //Common field names
    public static final String FIELD_SUCCESS = "Success";
    public static final String FIELD_MESSAGE = "Message";
    public static final String FIELD_ENTITIES = "Entities";
    public static final String FIELD_NUMBER_VALUE = "Number Value";
    public static final String FIELD_TEXT_VALUE = "Text Value";
    public static final String FIELD_AFFECTED = "Rows Affected";
    public static final String FIELD_VALUES = "Values";


    private Constants() {
        // Utility class - prevent instantiation
    }
}
