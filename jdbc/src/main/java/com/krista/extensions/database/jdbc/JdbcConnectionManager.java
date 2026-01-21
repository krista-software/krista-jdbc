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

import app.krista.ksdk.files.FileRepository;
import app.krista.model.base.File;
import com.krista.extensions.database.jdbc.pool.ConnectionPoolManager;
import com.krista.extensions.database.jdbc.utils.KristaMediaClient;
import com.krista.extensions.database.jdbc.utils.ZipJarExtractor;
import org.jvnet.hk2.annotations.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class JdbcConnectionManager {

    private static final Logger log = LoggerFactory.getLogger(JdbcConnectionManager.class);

    // Cache for loaded drivers to avoid reloading
    private final Map<String, Driver> driverCache = new ConcurrentHashMap<>();

    // Cache for class loaders
    private final Map<String, URLClassLoader> classLoaderCache = new ConcurrentHashMap<>();

    private final KristaMediaClient mediaClient;

    @Inject
    public JdbcConnectionManager(FileRepository fileRepository) {
        this.mediaClient = new KristaMediaClient(fileRepository);
    }

    public JdbcConnectionManager() {
        this(null);
    }

    /**
     * Tests a database connection using the provided JDBC attributes.
     * Validates the attributes, loads the JDBC driver, establishes a connection,
     * and verifies the connection is usable before closing it.
     *
     * @param attributes the JDBC connection attributes containing URL, credentials, and driver information
     * @throws IllegalArgumentException if the provided attributes are invalid or incomplete
     * @throws Exception if the connection test fails due to driver loading issues, network problems, or authentication failures
     */
    public void testConnection(JdbcAttributes attributes) throws Exception {
        log.info("Testing JDBC connection for: {}", attributes.getMaskedJdbcUrl());

        // Validate attributes first
        if (!attributes.isValid()) {
            String error = attributes.getValidationError();
            log.error("Invalid attributes: {}", error);
            throw new IllegalArgumentException(error);
        }

        Connection connection = null;
        try {
            // Load driver and get connection
            Driver driver = loadDriver(attributes);
            connection = getConnection(driver, attributes);

            // Test the connection
            if (connection != null && !connection.isClosed()) {
                log.info("JDBC connection test successful for URL: {}", attributes.getMaskedJdbcUrl());
            } else {
                throw new SQLException("Connection was established but is not usable. This may indicate a driver compatibility issue.");
            }

        } catch (Exception e) {
            log.error("JDBC connection test failed for URL: {}", attributes.getMaskedJdbcUrl(), e);
            String errorMessage = buildConnectionErrorMessage(e, attributes);
            throw new Exception(errorMessage, e);
        } finally {
            // Always close the test connection
            if (connection != null) {
                try {
                    connection.close();
                } catch (SQLException e) {
                    log.warn("Failed to close test connection", e);
                }
            }
        }
    }

    /**
     * Retrieves a database connection from the HikariCP connection pool.
     * This method is used for actual database operations in catalog requests.
     * The connection pool provides better performance through connection reuse
     * and automatic connection validation.
     *
     * @param attributes the JDBC connection attributes containing URL, credentials, and driver information
     * @return a valid database connection from the pool
     * @throws IllegalArgumentException if the provided attributes are invalid or incomplete
     * @throws Exception if unable to obtain a connection due to pool exhaustion, driver issues, or database unavailability
     */
    public Connection getConnection(JdbcAttributes attributes) throws Exception {
        if (!attributes.isValid()) {
            throw new IllegalArgumentException(attributes.getValidationError());
        }

        log.info("Getting pooled connection for: {}", attributes.getMaskedJdbcUrl());

        try {
            // Load driver first (this handles custom class loading)
            Driver driver = loadDriver(attributes);

            // Get connection from pool using ConnectionPoolManager with pre-loaded driver
            Connection connection = ConnectionPoolManager.getConnection(
                    attributes.getJdbcUrl(),
                    attributes.getUsername(),
                    attributes.getPassword(),
                    attributes.getDriverClass(),
                    driver  // Pass the pre-loaded driver to avoid class loading issues
            );

            log.debug("Successfully retrieved connection from pool");
            return connection;

        } catch (SQLException e) {
            log.error("Failed to get connection from pool for URL: {}", attributes.getMaskedJdbcUrl(), e);
            String errorMessage = buildConnectionErrorMessage(e, attributes);
            throw new Exception(errorMessage, e);
        }
    }

    /**
     * Loads a JDBC driver from an uploaded JAR file.
     * Uses caching to avoid reloading the same driver multiple times.
     * Supports both direct JAR uploads and JAR files extracted from ZIP archives.
     *
     * @param attributes the JDBC attributes containing driver class name and JAR file reference
     * @return the loaded JDBC Driver instance
     * @throws Exception if the driver JAR cannot be downloaded, the driver class cannot be found,
     *                   or the driver cannot be instantiated
     */
    private Driver loadDriver(JdbcAttributes attributes) throws Exception {
        String driverClass = attributes.getDriverClass();

        // Check cache first
        if (driverCache.containsKey(driverClass)) {
            log.debug("Using cached driver for class: {}", driverClass);
            return driverCache.get(driverClass);
        }

        log.info("Loading JDBC driver: {}", driverClass);

        try {
            // Download the driver JAR file
            File driverJarFile = attributes.getDriverJar();
            java.io.File localJarFile = downloadDriverJar(driverJarFile);

            // Create URLClassLoader for the JAR
            URLClassLoader classLoader = getOrCreateClassLoader(localJarFile);

            // Load the driver class
            Class<?> driverClassObj = classLoader.loadClass(driverClass);
            Driver driver = (Driver) driverClassObj.getDeclaredConstructor().newInstance();

            // Register with DriverManager
            DriverManager.registerDriver(new DriverWrapper(driver));

            // Cache the driver
            driverCache.put(driverClass, driver);

            log.info("Successfully loaded JDBC driver: {}", driverClass);
            return driver;

        } catch (Exception e) {
            log.error("Failed to load JDBC driver: {}", driverClass, e);
            throw new Exception("Failed to load JDBC driver '" + driverClass + "': " + e.getMessage(), e);
        }
    }

    /**
     * Downloads a driver JAR file from the media server or extracts it from a ZIP archive.
     * Automatically detects if the uploaded file is a ZIP and extracts the JAR accordingly.
     *
     * @param driverJarFile the Krista File reference to the uploaded driver file
     * @return a local java.io.File pointing to the ready-to-use JAR file
     * @throws IOException if the file cannot be downloaded or is not a valid JAR file
     * @throws Exception if ZIP extraction fails or the file format is unsupported
     */
    private java.io.File downloadDriverJar(File driverJarFile) throws Exception {
        log.info("Processing driver file: {}", driverJarFile.getFileName());

        // Check if the uploaded file is a ZIP file
        if (ZipJarExtractor.isZipFile(driverJarFile)) {
            log.info("Detected ZIP file, extracting JAR: {}", driverJarFile.getFileName());

            // Extract JAR from ZIP
            java.io.File extractedJar = ZipJarExtractor.extractJarFromZip(driverJarFile, mediaClient);

            log.info("Successfully extracted JAR from ZIP: {}",
                    ZipJarExtractor.getExtractedJarDescription(driverJarFile, extractedJar));

            return extractedJar;
        }

        // Handle regular JAR file upload
        java.io.File localFile = mediaClient.toJavaFile(driverJarFile);

        if (localFile == null || !localFile.exists()) {
            throw new IOException("Failed to download driver JAR file: " + driverJarFile.getFileName());
        }

        // Verify it's actually a JAR file
        if (!localFile.getName().toLowerCase().endsWith(".jar")) {
            throw new IOException("Uploaded file is not a JAR file: " + driverJarFile.getFileName());
        }

        log.info("Driver JAR ready: {}", localFile.getAbsolutePath());
        return localFile;
    }

    /**
     * Retrieves an existing URLClassLoader for the JAR file or creates a new one.
     * Uses caching to avoid creating multiple class loaders for the same JAR file,
     * which improves performance and prevents class loading conflicts.
     *
     * @param jarFile the local JAR file to create a class loader for
     * @return a URLClassLoader configured to load classes from the specified JAR
     * @throws Exception if the JAR file URL cannot be created
     */
    private URLClassLoader getOrCreateClassLoader(java.io.File jarFile) throws Exception {
        String jarPath = jarFile.getAbsolutePath();

        // Check cache first
        if (classLoaderCache.containsKey(jarPath)) {
            return classLoaderCache.get(jarPath);
        }

        URL jarUrl = jarFile.toURI().toURL();
        URLClassLoader classLoader = new URLClassLoader(new URL[]{jarUrl}, this.getClass().getClassLoader());

        // Cache the class loader
        classLoaderCache.put(jarPath, classLoader);

        return classLoader;
    }

    /**
     * Creates a database connection using the specified driver and connection attributes.
     * Builds connection properties including credentials and optional parameters,
     * validates timeout parameters, and establishes the connection.
     *
     * @param driver the JDBC driver to use for creating the connection
     * @param attributes the JDBC attributes containing URL, credentials, and connection parameters
     * @return a new database connection
     * @throws SQLException if the connection cannot be established, parameters are invalid,
     *                      or the driver returns a null connection
     */
    private Connection getConnection(Driver driver, JdbcAttributes attributes) throws SQLException {
        String jdbcUrl = attributes.getJdbcUrl();

        // Build connection properties
        Properties props = new Properties();
        props.setProperty("user", attributes.getUsername());
        props.setProperty("password", attributes.getPassword());

        // Add optional connection parameters
        Map<String, String> additionalParams = attributes.parseConnectionParams();
        for (Map.Entry<String, String> entry : additionalParams.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();

            // Validate timeout parameters to prevent malformed values
            if (isTimeoutParameter(key)) {
                if (value.contains(";")) {
                    log.error("Invalid timeout parameter value contains semicolon: {} = {}", key, value);
                    throw new SQLException("Invalid timeout parameter format: " + key + " = " + value +
                            ". Timeout values should not contain semicolons.");
                }
                try {
                    Integer.parseInt(value);
                } catch (NumberFormatException e) {
                    log.error("Invalid timeout parameter value is not a number: {} = {}", key, value);
                    throw new SQLException("Invalid timeout parameter value: " + key + " = " + value +
                            ". Timeout values must be integers.");
                }
            }

            props.setProperty(key, value);
            log.debug("Set connection property: {} = {}", key,
                    key.toLowerCase().contains("password") ? "***" : value);
        }

        // Set default timeout properties for better connection handling
        // Only set if not already specified in connection parameters
        if (!additionalParams.containsKey("loginTimeout") && !additionalParams.containsKey("timeout")) {
            props.setProperty("loginTimeout", String.valueOf(Constants.DEFAULT_CONNECTION_TIMEOUT));
            log.debug("Set default loginTimeout: {}", Constants.DEFAULT_CONNECTION_TIMEOUT);
        }

        log.debug("Connecting to database with URL: {}", attributes.getMaskedJdbcUrl());
        log.debug("Connection properties: {}", sanitizePropertiesForLogging(props));

        // Validate that the JDBC URL doesn't contain malformed timeout parameters
        if (jdbcUrl.contains("timeout") && jdbcUrl.contains(";")) {
            log.warn("JDBC URL contains timeout parameters with semicolons: {}", attributes.getMaskedJdbcUrl());
        }

        // Create connection
        Connection connection;
        try {
            connection = driver.connect(jdbcUrl, props);
        } catch (SQLException e) {
            log.error("Failed to connect to database. URL: {}, Properties: {}",
                    attributes.getMaskedJdbcUrl(), sanitizePropertiesForLogging(props));
            log.error("Connection error details: {}", e.getMessage());
            throw e;
        }

        if (connection == null) {
            throw new SQLException("Driver returned null connection for URL: " + attributes.getMaskedJdbcUrl());
        }

        return connection;
    }

    /**
     * Determines if a connection parameter is timeout-related.
     * Timeout parameters require special validation to ensure they contain valid integer values.
     *
     * @param key the parameter name to check
     * @return true if the parameter is a timeout-related parameter, false otherwise
     */
    private boolean isTimeoutParameter(String key) {
        String lowerKey = key.toLowerCase();
        return lowerKey.contains("timeout") || lowerKey.equals("logintimeout") ||
                lowerKey.equals("sockettimeout") || lowerKey.equals("querytimeout");
    }

    /**
     * Creates a sanitized copy of connection properties for safe logging.
     * Masks sensitive information such as passwords to prevent credential exposure in logs.
     *
     * @param props the original connection properties
     * @return a new Properties object with sensitive values masked
     */
    private Properties sanitizePropertiesForLogging(Properties props) {
        Properties sanitized = new Properties();
        for (String key : props.stringPropertyNames()) {
            if ("password".equalsIgnoreCase(key)) {
                sanitized.setProperty(key, "***");
            } else {
                sanitized.setProperty(key, props.getProperty(key));
            }
        }
        return sanitized;
    }

    /**
     * Clears all cached drivers and class loaders.
     * This method should be called when extension attributes are updated
     * to ensure subsequent connections use the new configuration.
     * Properly closes all cached URLClassLoaders to release resources.
     */
    public void clearCache() {
        log.info("Clearing JDBC driver and class loader caches");
        driverCache.clear();

        // Close class loaders
        for (URLClassLoader classLoader : classLoaderCache.values()) {
            try {
                classLoader.close();
            } catch (IOException e) {
                log.warn("Failed to close class loader", e);
            }
        }
        classLoaderCache.clear();
    }

    /**
     * Performs complete cleanup of all connection manager resources.
     * This method is called when the extension is unloaded and performs:
     * - Clearing all driver and class loader caches
     * - Closing all HikariCP connection pools
     * - Deregistering all wrapped JDBC drivers from DriverManager
     */
    public void cleanup() {
        log.info("Cleaning up JDBC connection manager resources");
        clearCache();

        // Close all connection pools
        try {
            ConnectionPoolManager.closeAllPools();
            log.info("All connection pools closed successfully");
        } catch (Exception e) {
            log.warn("Error closing connection pools during cleanup", e);
        }

        // Deregister any drivers we registered
        try {
            java.util.Enumeration<Driver> drivers = DriverManager.getDrivers();
            while (drivers.hasMoreElements()) {
                Driver driver = drivers.nextElement();
                if (driver instanceof DriverWrapper) {
                    DriverManager.deregisterDriver(driver);
                    log.debug("Deregistered JDBC driver: {}", driver.getClass().getName());
                }
            }
        } catch (SQLException e) {
            log.warn("Failed to deregister JDBC drivers during cleanup", e);
        }
    }

    /**
     * Wrapper class to properly handle driver deregistration
     */
    private static class DriverWrapper implements Driver {
        private final Driver driver;

        public DriverWrapper(Driver driver) {
            this.driver = driver;
        }

        @Override
        public Connection connect(String url, Properties info) throws SQLException {
            return driver.connect(url, info);
        }

        @Override
        public boolean acceptsURL(String url) throws SQLException {
            return driver.acceptsURL(url);
        }

        @Override
        public java.sql.DriverPropertyInfo[] getPropertyInfo(String url, Properties info) throws SQLException {
            return driver.getPropertyInfo(url, info);
        }

        @Override
        public int getMajorVersion() {
            return driver.getMajorVersion();
        }

        @Override
        public int getMinorVersion() {
            return driver.getMinorVersion();
        }

        @Override
        public boolean jdbcCompliant() {
            return driver.jdbcCompliant();
        }

        @Override
        public java.util.logging.Logger getParentLogger() throws java.sql.SQLFeatureNotSupportedException {
            return driver.getParentLogger();
        }
    }

    /**
     * Builds a user-friendly error message for connection failures.
     * Analyzes the exception message to identify common error patterns
     * and provides specific troubleshooting guidance for each scenario.
     *
     * @param e the exception that caused the connection failure
     * @param attributes the JDBC attributes used in the failed connection attempt
     * @return a detailed, user-friendly error message with troubleshooting steps
     */
    private String buildConnectionErrorMessage(Exception e, JdbcAttributes attributes) {
        String errorMsg = e.getMessage() != null ? e.getMessage().toLowerCase() : "";

        // Check for common connection error patterns
        if (errorMsg.contains("communications link failure") || errorMsg.contains("connection refused")) {
            return "Cannot connect to the database server. Please verify:\n" +
                    "1. The database server is running\n" +
                    "2. The hostname and port in the JDBC URL are correct\n" +
                    "3. Network connectivity is available\n" +
                    "4. Firewall rules allow the connection\n" +
                    "Error details: " + e.getMessage();
        }

        if (errorMsg.contains("access denied") || errorMsg.contains("authentication failed")) {
            return "Database authentication failed. Please verify:\n" +
                    "1. The username is correct\n" +
                    "2. The password is correct\n" +
                    "3. The user has permission to access this database\n" +
                    "Error details: " + e.getMessage();
        }

        if (errorMsg.contains("unknown database") || errorMsg.contains("database does not exist")) {
            return "The specified database does not exist. Please verify:\n" +
                    "1. The database name in the JDBC URL is correct\n" +
                    "2. The database has been created on the server\n" +
                    "Error details: " + e.getMessage();
        }

        if (errorMsg.contains("timeout")) {
            return "Connection timeout. The database server is not responding. Please verify:\n" +
                    "1. The database server is running and accessible\n" +
                    "2. Network connectivity is stable\n" +
                    "3. The server is not overloaded\n" +
                    "Error details: " + e.getMessage();
        }

        if (errorMsg.contains("driver") || errorMsg.contains("class not found")) {
            return "JDBC driver error. Please verify:\n" +
                    "1. The correct JDBC driver JAR file is uploaded\n" +
                    "2. The driver class name matches your database type\n" +
                    "3. The driver is compatible with your database version\n" +
                    "Error details: " + e.getMessage();
        }

        // Generic error message
        return "Connection test failed. Please check your database configuration and ensure the database is accessible. Error details: " + e.getMessage();
    }
}
