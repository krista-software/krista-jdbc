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

package com.krista.extensions.database.jdbc.utils;

import com.krista.extensions.database.jdbc.JdbcAttributes;
import com.krista.extensions.database.jdbc.JdbcConnectionManager;
import com.krista.extensions.database.jdbc.config.ProcessingConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Centralized connection management utilities for JDBC extension.
 * Provides consistent connection lifecycle management and resource cleanup.
 */
public class ConnectionUtils {

    private static final Logger logger = LoggerFactory.getLogger(ConnectionUtils.class);

    /**
     * Get database connection with retry logic
     */
    public static Connection getConnectionWithRetry(JdbcConnectionManager connectionManager,
                                                    JdbcAttributes jdbcAttributes,
                                                    int maxRetries) throws Exception {
        Exception lastException = null;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                Connection connection = connectionManager.getConnection(jdbcAttributes);
                if (validateConnection(connection)) {
                    return connection;
                } else {
                    throw new SQLException("Connection validation failed");
                }
            } catch (Exception e) {
                lastException = e;

                if (ErrorHandlingUtils.shouldFailImmediately(e)) {
                    throw e; // Don't retry validation errors, etc.
                }

                if (attempt < maxRetries) {
                    long retryDelay = ErrorHandlingUtils.getRetryDelay(attempt);
                    logger.warn("Connection attempt {} failed, retrying in {}ms: {}",
                            attempt, retryDelay, e.getMessage());

                    try {
                        Thread.sleep(retryDelay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new Exception("Connection retry interrupted", ie);
                    }
                } else {
                    ErrorHandlingUtils.logError(logger, "Connection establishment", e);
                }
            }
        }

        throw new Exception("Failed to establish connection after " + maxRetries + " attempts", lastException);
    }

    /**
     * Validate that connection is usable
     */
    public static boolean validateConnection(Connection connection) {
        if (connection == null) {
            return false;
        }

        try {
            // Check if connection is closed
            if (connection.isClosed()) {
                return false;
            }

            // Test connection with a simple query
            return connection.isValid(5); // 5 second timeout

        } catch (SQLException e) {
            logger.debug("Connection validation failed: {}", e.getMessage());
            return false;
        }
    }

    /**
     * Close connection safely with proper error handling
     */
    public static void closeConnectionSafely(Connection connection, String context) {
        if (connection == null) {
            return;
        }

        try {
            if (!connection.isClosed()) {
                connection.close();
                logger.debug("Connection closed successfully for {}", context);
            }
        } catch (SQLException e) {
            logger.warn("Failed to close connection for {}: {}", context, e.getMessage());
        }
    }

    /**
     * Close connection safely with detailed logging
     */
    public static void closeConnectionSafely(Connection connection, String context, Logger contextLogger) {
        if (connection == null) {
            return;
        }

        try {
            if (!connection.isClosed()) {
                connection.close();
                contextLogger.debug("Connection closed successfully for {}", context);
            }
        } catch (SQLException e) {
            contextLogger.warn("Failed to close connection for {}: {}", context, e.getMessage());
        }
    }

    /**
     * Prepare connection for bulk operations
     */
    public static void prepareConnectionForBulkOperations(Connection connection) throws SQLException {
        if (connection == null) {
            throw new IllegalArgumentException("Connection cannot be null");
        }

        // Disable auto-commit for better performance
        connection.setAutoCommit(false);

        // Set transaction isolation level for bulk operations
        connection.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
    }

    /**
     * Restore connection to default state
     */
    public static void restoreConnectionDefaults(Connection connection) {
        if (connection == null) {
            return;
        }

        try {
            if (!connection.isClosed()) {
                // Restore auto-commit
                connection.setAutoCommit(true);
            }
        } catch (SQLException e) {
            logger.warn("Failed to restore connection defaults: {}", e.getMessage());
        }
    }

    /**
     * Execute connection operation with automatic retry
     */
    public static <T> T executeWithRetry(ConnectionOperation<T> operation,
                                         JdbcConnectionManager connectionManager,
                                         JdbcAttributes jdbcAttributes,
                                         String operationName) throws Exception {
        Exception lastException = null;

        for (int attempt = 1; attempt <= ProcessingConstants.MAX_RETRIES; attempt++) {
            Connection connection = null;
            try {
                connection = getConnectionWithRetry(connectionManager, jdbcAttributes, 1);
                return operation.execute(connection);

            } catch (Exception e) {
                lastException = e;

                if (ErrorHandlingUtils.shouldFailImmediately(e)) {
                    throw e;
                }

                if (attempt < ProcessingConstants.MAX_RETRIES) {
                    ErrorHandlingUtils.logRetryAttempt(logger, operationName, attempt,
                            ProcessingConstants.MAX_RETRIES, e);

                    long retryDelay = ErrorHandlingUtils.getRetryDelay(attempt);
                    try {
                        Thread.sleep(retryDelay);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new Exception("Operation retry interrupted", ie);
                    }
                }
            } finally {
                closeConnectionSafely(connection, operationName + " (attempt " + attempt + ")");
            }
        }

        throw new Exception("Operation '" + operationName + "' failed after " +
                ProcessingConstants.MAX_RETRIES + " attempts", lastException);
    }

    /**
     * Functional interface for connection operations
     */
    @FunctionalInterface
    public interface ConnectionOperation<T> {
        T execute(Connection connection) throws Exception;
    }

    /**
     * Check if connection error indicates pool exhaustion
     */
    public static boolean isPoolExhaustionError(Exception e) {
        if (e == null) return false;

        String message = e.getMessage();
        if (message == null) return false;

        String lowerMessage = message.toLowerCase();
        return lowerMessage.contains("pool") &&
                (lowerMessage.contains("exhausted") ||
                        lowerMessage.contains("timeout") ||
                        lowerMessage.contains("maximum"));
    }

    /**
     * Get connection info for debugging
     */
    public static String getConnectionInfo(Connection connection) {
        if (connection == null) {
            return "null";
        }

        try {
            return String.format("Connection[closed=%s, autoCommit=%s, isolation=%d]",
                    connection.isClosed(),
                    connection.getAutoCommit(),
                    connection.getTransactionIsolation());
        } catch (SQLException e) {
            return "Connection[error retrieving info: " + e.getMessage() + "]";
        }
    }
}
