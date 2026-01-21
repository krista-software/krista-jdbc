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

package com.krista.extensions.database.jdbc.pool;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.sql.DataSource;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.Driver;
import java.sql.SQLException;
import java.sql.SQLFeatureNotSupportedException;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
// Import for java.util.logging.Logger - used in DriverDataSource.getParentLogger()

/**
 * Connection Pool Manager using HikariCP for robust database connection management.
 * <p>
 * This class provides:
 * 1. Connection pooling for better performance and reliability
 * 2. Automatic connection recovery when connections die
 * 3. Connection validation to ensure healthy connections
 * 4. Proper resource management and cleanup
 * <p>
 * How it works:
 * - Creates a pool of database connections (default: 10 connections)
 * - Validates connections before giving them to your code
 * - Automatically replaces dead connections
 * - Handles connection timeouts and network issues
 */
public class ConnectionPoolManager {
    private static final Logger logger = LoggerFactory.getLogger(ConnectionPoolManager.class);

    // Connection pool configuration constants
    private static final int MIN_IDLE_CONNECTIONS = 2;
    private static final int MAX_POOL_SIZE = 10;
    private static final int CONNECTION_TIMEOUT_MS = 30000;  // 30 seconds
    private static final int VALIDATION_TIMEOUT_MS = 5000;   // 5 seconds
    private static final int MAX_LIFETIME_MS = 1800000;      // 30 minutes
    private static final int IDLE_TIMEOUT_MS = 600000;       // 10 minutes
    private static final int LEAK_DETECTION_THRESHOLD_MS = 60000; // 1 minute

    // SQL Server specific timeouts
    private static final String SQLSERVER_SOCKET_TIMEOUT_MS = "600000";  // 10 minutes
    private static final String SQLSERVER_QUERY_TIMEOUT_MS = "600000";   // 10 minutes
    private static final String SQLSERVER_LOGIN_TIMEOUT_SEC = "30";      // 30 seconds

    // Store multiple pools for different database configurations
    private static final ConcurrentMap<String, HikariDataSource> dataSources = new ConcurrentHashMap<>();

    /**
     * Get a connection from the pool for the given database configuration.
     * This version works with pre-loaded JDBC drivers from custom class loaders.
     *
     * @param jdbcUrl     Database URL (e.g., "jdbc:sqlserver://server:1433;databaseName=mydb")
     * @param username    Database username
     * @param password    Database password
     * @param driverClass JDBC driver class (e.g., "com.microsoft.sqlserver.jdbc.SQLServerDriver")
     * @param driver      Pre-loaded JDBC driver instance (to avoid class loading issues)
     * @return A healthy database connection from the pool
     * @throws SQLException if unable to get a connection
     */
    public static Connection getConnection(String jdbcUrl, String username, String password, String driverClass, Driver driver)
            throws SQLException {

        // Create a unique key for this database configuration
        String poolKey = createPoolKey(jdbcUrl, username, driverClass);

        // Get or create the connection pool for this configuration
        HikariDataSource dataSource = dataSources.computeIfAbsent(poolKey, key -> {
            logger.info("Creating new connection pool for: {}", maskUrl(jdbcUrl));
            return createDataSource(jdbcUrl, username, password, driver);
        });

        // Get a connection from the pool
        Connection connection = dataSource.getConnection();
        return connection;
    }

    /**
     * Backward compatibility method - tries to use DriverManager
     *
     * @deprecated Use getConnection(jdbcUrl, username, password, driverClass, driver) instead
     */
    @Deprecated
    public static Connection getConnection(String jdbcUrl, String username, String password, String driverClass)
            throws SQLException {

        logger.warn("Using deprecated getConnection method without pre-loaded driver. This may fail with custom class loaders.");

        // Create a unique key for this database configuration
        String poolKey = createPoolKey(jdbcUrl, username, driverClass);

        // Get or create the connection pool for this configuration
        HikariDataSource dataSource = dataSources.computeIfAbsent(poolKey, key -> {
            logger.info("Creating new connection pool for: {}", maskUrl(jdbcUrl));
            return createDataSource(jdbcUrl, username, password, driverClass);
        });

        // Get a connection from the pool
        Connection connection = dataSource.getConnection();
        return connection;
    }

    /**
     * Creates a new HikariCP data source using a pre-loaded Driver instance.
     * This avoids class loading issues with custom class loaders.
     *
     * @param jdbcUrl the JDBC connection URL
     * @param username the database username
     * @param password the database password
     * @param driver the pre-loaded JDBC driver instance
     * @return a configured HikariDataSource
     */
    private static HikariDataSource createDataSource(String jdbcUrl, String username, String password, Driver driver) {
        HikariConfig config = new HikariConfig();

        // Basic connection settings - use DataSource instead of driver class
        config.setJdbcUrl(jdbcUrl);
        config.setUsername(username);
        config.setPassword(password);

        // Don't set driver class name - we'll use the DataSource approach
        // config.setDriverClassName(driverClass); // This causes the class loading issue

        // Create a custom DataSource that uses our pre-loaded driver
        javax.sql.DataSource customDataSource = new DriverDataSource(jdbcUrl, username, password, driver);
        config.setDataSource(customDataSource);

        // Pool size settings (optimized for large data processing)
        config.setMinimumIdle(MIN_IDLE_CONNECTIONS);
        config.setMaximumPoolSize(MAX_POOL_SIZE);
        config.setConnectionTimeout(CONNECTION_TIMEOUT_MS);

        // Connection validation settings (prevents dead connection issues)
        config.setValidationTimeout(VALIDATION_TIMEOUT_MS);
        config.setConnectionTestQuery("SELECT 1"); // Simple query to test if connection is alive

        // Connection lifetime settings (prevents long-running connection issues)
        config.setMaxLifetime(MAX_LIFETIME_MS);
        config.setIdleTimeout(IDLE_TIMEOUT_MS);

        // Performance settings
        config.setLeakDetectionThreshold(LEAK_DETECTION_THRESHOLD_MS);
        config.setAutoCommit(false);        // We want to control transactions manually

        // Pool name for monitoring
        config.setPoolName("JDBC-Extension-Pool-" + System.currentTimeMillis());

        logger.info("Creating HikariCP pool with custom DataSource: minIdle={}, maxPool={}, maxLifetime={}ms",
                config.getMinimumIdle(), config.getMaximumPoolSize(), config.getMaxLifetime());

        return new HikariDataSource(config);
    }

    /**
     * Create a new HikariCP data source with optimized settings for large data processing.
     *
     * @deprecated Use createDataSource(jdbcUrl, username, password, driver) instead
     */
    @Deprecated
    private static HikariDataSource createDataSource(String jdbcUrl, String username, String password, String driverClass) {
        HikariConfig config = new HikariConfig();

        // Basic connection settings
        config.setJdbcUrl(jdbcUrl);
        config.setUsername(username);
        config.setPassword(password);
        config.setDriverClassName(driverClass);

        // Pool size settings (optimized for large data processing)
        config.setMinimumIdle(MIN_IDLE_CONNECTIONS);
        config.setMaximumPoolSize(MAX_POOL_SIZE);
        config.setConnectionTimeout(CONNECTION_TIMEOUT_MS);

        // Connection validation settings (prevents dead connection issues)
        config.setValidationTimeout(VALIDATION_TIMEOUT_MS);
        config.setConnectionTestQuery("SELECT 1"); // Simple query to test if connection is alive

        // Connection lifetime settings (prevents long-running connection issues)
        config.setMaxLifetime(MAX_LIFETIME_MS);
        config.setIdleTimeout(IDLE_TIMEOUT_MS);

        // Performance settings
        config.setLeakDetectionThreshold(LEAK_DETECTION_THRESHOLD_MS);
        config.setAutoCommit(false);        // We want to control transactions manually

        // Pool name for monitoring
        config.setPoolName("JDBC-Extension-Pool-" + System.currentTimeMillis());

        // Additional SQL Server specific settings
        if (jdbcUrl.contains("sqlserver")) {
            // Add SQL Server specific connection properties
            config.addDataSourceProperty("socketTimeout", SQLSERVER_SOCKET_TIMEOUT_MS);
            config.addDataSourceProperty("queryTimeout", SQLSERVER_QUERY_TIMEOUT_MS);
            config.addDataSourceProperty("loginTimeout", SQLSERVER_LOGIN_TIMEOUT_SEC);

            // Only trust server certificate if explicitly set in JDBC URL
            // For production, use proper SSL certificates or set encrypt=false in JDBC URL
            if (!jdbcUrl.contains("trustServerCertificate=")) {
                logger.warn("trustServerCertificate not specified in JDBC URL. For production, configure proper SSL certificates or add trustServerCertificate parameter to JDBC URL.");
            }
        }

        logger.info("Creating HikariCP pool with settings: minIdle={}, maxPool={}, maxLifetime={}ms",
                config.getMinimumIdle(), config.getMaximumPoolSize(), config.getMaxLifetime());

        return new HikariDataSource(config);
    }

    /**
     * Creates a unique key for the connection pool based on database configuration.
     *
     * @param jdbcUrl the JDBC connection URL
     * @param username the database username
     * @param driverClass the JDBC driver class name
     * @return a unique pool key string
     */
    private static String createPoolKey(String jdbcUrl, String username, String driverClass) {
        return String.format("%s|%s|%s", jdbcUrl, username, driverClass);
    }

    /**
     * Masks sensitive information in the URL for safe logging.
     * Replaces password values with asterisks.
     *
     * @param jdbcUrl the JDBC URL to mask
     * @return the masked URL string
     */
    private static String maskUrl(String jdbcUrl) {
        if (jdbcUrl == null) return "null";

        // Hide password if present in URL
        return jdbcUrl.replaceAll("password=[^;]+", "password=***");
    }

    /**
     * Retrieves pool statistics for monitoring and debugging.
     * Returns active, idle, total connections, and waiting threads.
     *
     * @param jdbcUrl the JDBC connection URL
     * @param username the database username
     * @param driverClass the JDBC driver class name
     * @return a formatted string with pool statistics
     */
    public static String getPoolStats(String jdbcUrl, String username, String driverClass) {
        String poolKey = createPoolKey(jdbcUrl, username, driverClass);
        HikariDataSource dataSource = dataSources.get(poolKey);

        if (dataSource == null) {
            return "Pool not found for key: " + maskUrl(jdbcUrl);
        }

        return String.format("Pool Stats - Active: %d, Idle: %d, Total: %d, Waiting: %d",
                dataSource.getHikariPoolMXBean().getActiveConnections(),
                dataSource.getHikariPoolMXBean().getIdleConnections(),
                dataSource.getHikariPoolMXBean().getTotalConnections(),
                dataSource.getHikariPoolMXBean().getThreadsAwaitingConnection());
    }

    /**
     * Closes a specific connection pool and removes it from the pool registry.
     *
     * @param jdbcUrl the JDBC connection URL
     * @param username the database username
     * @param driverClass the JDBC driver class name
     */
    public static void closePool(String jdbcUrl, String username, String driverClass) {
        String poolKey = createPoolKey(jdbcUrl, username, driverClass);
        HikariDataSource dataSource = dataSources.remove(poolKey);

        if (dataSource != null) {
            logger.info("Closing connection pool for: {}", maskUrl(jdbcUrl));
            dataSource.close();
        }
    }

    /**
     * Closes all connection pools and clears the pool registry.
     * Should be called during application shutdown.
     */
    public static void closeAllPools() {
        logger.info("Closing all connection pools. Total pools: {}", dataSources.size());

        dataSources.values().forEach(dataSource -> {
            try {
                dataSource.close();
            } catch (Exception e) {
                logger.warn("Error closing connection pool: {}", e.getMessage());
            }
        });

        dataSources.clear();
        logger.info("All connection pools closed");
    }

    /**
     * Tests if a healthy connection can be obtained from the pool.
     * Uses a 5-second timeout for connection validation.
     *
     * @param jdbcUrl the JDBC connection URL
     * @param username the database username
     * @param password the database password
     * @param driverClass the JDBC driver class name
     * @return true if a valid connection can be obtained, false otherwise
     */
    public static boolean testConnection(String jdbcUrl, String username, String password, String driverClass) {
        try (Connection connection = getConnection(jdbcUrl, username, password, driverClass)) {
            // Test the connection with a simple query
            return connection.isValid(5); // 5 second timeout
        } catch (SQLException e) {
            logger.error("Connection test failed for {}: {}", maskUrl(jdbcUrl), e.getMessage());
            return false;
        }
    }

    /**
     * Custom DataSource implementation that uses a pre-loaded JDBC Driver.
     * This solves the class loading issue with HikariCP and custom class loaders.
     */
    private static class DriverDataSource implements DataSource {
        private final String jdbcUrl;
        private final String username;
        private final String password;
        private final Driver driver;

        public DriverDataSource(String jdbcUrl, String username, String password, Driver driver) {
            this.jdbcUrl = jdbcUrl;
            this.username = username;
            this.password = password;
            this.driver = driver;
        }

        @Override
        public Connection getConnection() throws SQLException {
            return getConnection(username, password);
        }

        @Override
        public Connection getConnection(String username, String password) throws SQLException {
            Properties props = new Properties();
            props.setProperty("user", username);
            props.setProperty("password", password);

            // Use the pre-loaded driver to create connection
            Connection connection = driver.connect(jdbcUrl, props);
            if (connection == null) {
                throw new SQLException("Driver returned null connection for URL: " + jdbcUrl);
            }

            return connection;
        }

        @Override
        public PrintWriter getLogWriter() throws SQLException {
            return null;
        }

        @Override
        public void setLogWriter(PrintWriter out) throws SQLException {
            // Not implemented
        }

        @Override
        public void setLoginTimeout(int seconds) throws SQLException {
            // Not implemented
        }

        @Override
        public int getLoginTimeout() throws SQLException {
            return 0;
        }

        @Override
        public java.util.logging.Logger getParentLogger() throws SQLFeatureNotSupportedException {
            throw new SQLFeatureNotSupportedException();
        }

        @Override
        public <T> T unwrap(Class<T> iface) throws SQLException {
            throw new SQLException("Not a wrapper");
        }

        @Override
        public boolean isWrapperFor(Class<?> iface) throws SQLException {
            return false;
        }
    }
}
