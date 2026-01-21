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

import app.krista.extension.executor.ExtensionResponse;
import com.krista.extensions.database.jdbc.catalog.extresp.ExtensionResponseFactory;
import com.krista.extensions.database.jdbc.config.ProcessingConstants;
import org.slf4j.Logger;

import java.sql.SQLException;

/**
 * Centralized error handling utilities for JDBC extension.
 * Provides consistent error categorization, retry logic, and response creation.
 */
public class ErrorHandlingUtils {

    /**
     * Checks if an exception is retryable (typically connection-related issues).
     * Retryable exceptions include connection resets, timeouts, and network errors.
     *
     * @param e the exception to check
     * @return true if the exception is retryable, false otherwise
     */
    public static boolean isRetryableException(Exception e) {
        if (e == null) return false;

        String message = e.getMessage();
        if (message == null) return false;

        String lowerMessage = message.toLowerCase();

        // Connection-related errors that are typically retryable
        return lowerMessage.contains("connection reset") ||
                lowerMessage.contains("connection closed") ||
                lowerMessage.contains("connection timeout") ||
                lowerMessage.contains("network error") ||
                lowerMessage.contains("socket") ||
                lowerMessage.contains("broken pipe") ||
                lowerMessage.contains("connection lost") ||
                lowerMessage.contains("connection aborted");
    }

    /**
     * Checks if an exception is specifically a connection error.
     * Identifies SQL Server connection error codes and communication link failures.
     *
     * @param e the exception to check
     * @return true if the exception is a connection error, false otherwise
     */
    public static boolean isConnectionError(Exception e) {
        if (e instanceof SQLException) {
            SQLException sqlEx = (SQLException) e;
            String sqlState = sqlEx.getSQLState();
            int errorCode = sqlEx.getErrorCode();

            // SQL Server connection error codes
            return "08S01".equals(sqlState) ||  // Communication link failure
                    "08001".equals(sqlState) ||  // Unable to connect
                    errorCode == 2 ||            // Timeout expired
                    errorCode == 10060;          // Connection timeout
        }

        return isRetryableException(e);
    }

    /**
     * Categorizes an error type for logging and handling.
     * Returns categories: CONNECTION, SQL, VALIDATION, TIMEOUT, PERMISSION, FILE, or GENERAL.
     *
     * @param e the exception to categorize
     * @return the error category string
     */
    public static String categorizeError(Exception e) {
        if (e == null) return "UNKNOWN";

        if (isConnectionError(e)) {
            return "CONNECTION";
        }

        if (e instanceof SQLException) {
            return "SQL";
        }

        if (e instanceof IllegalArgumentException) {
            return "VALIDATION";
        }

        String message = e.getMessage();
        if (message != null) {
            String lowerMessage = message.toLowerCase();
            if (lowerMessage.contains("timeout")) {
                return "TIMEOUT";
            }
            if (lowerMessage.contains("permission") || lowerMessage.contains("access")) {
                return "PERMISSION";
            }
            if (lowerMessage.contains("file") || lowerMessage.contains("path")) {
                return "FILE";
            }
        }

        return "GENERAL";
    }

    /**
     * Creates a standardized error response with categorized error information.
     *
     * @param e the exception that occurred
     * @param context the context or operation where the error occurred
     * @return an ExtensionResponse containing the formatted error message
     */
    public static ExtensionResponse createErrorResponse(Exception e, String context) {
        String errorCategory = categorizeError(e);
        String errorMessage = String.format("[%s] %s: %s",
                errorCategory,
                context,
                e.getMessage());

        // Use appropriate exception type based on error category
        app.krista.extension.executor.ExtensionResponse.Error.ExceptionType exceptionType =
                getExceptionType(e);

        return ExtensionResponseFactory.create(errorMessage, exceptionType);
    }

    /**
     * Creates an error response with additional details for debugging.
     *
     * @param e the exception that occurred
     * @param context the context or operation where the error occurred
     * @param details additional details about the error
     * @return an ExtensionResponse containing the formatted error message with details
     */
    public static ExtensionResponse createDetailedErrorResponse(Exception e, String context, String details) {
        String errorCategory = categorizeError(e);
        String errorMessage = String.format("[%s] %s: %s. Details: %s",
                errorCategory,
                context,
                e.getMessage(),
                details);

        // Use appropriate exception type based on error category
        app.krista.extension.executor.ExtensionResponse.Error.ExceptionType exceptionType =
                getExceptionType(e);

        return ExtensionResponseFactory.create(errorMessage, exceptionType);
    }

    /**
     * Logs an error with consistent format and categorization.
     *
     * @param logger the logger to use
     * @param operation the operation that failed
     * @param e the exception that occurred
     */
    public static void logError(Logger logger, String operation, Exception e) {
        String errorCategory = categorizeError(e);
        logger.error("{} {} failed ({}): {}",
                ProcessingConstants.STATUS_ERROR,
                operation,
                errorCategory,
                e.getMessage());
    }

    /**
     * Logs an error with additional context information.
     *
     * @param logger the logger to use
     * @param operation the operation that failed
     * @param e the exception that occurred
     * @param context additional context about where the error occurred
     */
    public static void logError(Logger logger, String operation, Exception e, String context) {
        String errorCategory = categorizeError(e);
        logger.error("{} {} failed ({}) in {}: {}",
                ProcessingConstants.STATUS_ERROR,
                operation,
                errorCategory,
                context,
                e.getMessage());
    }

    /**
     * Logs a retry attempt with consistent format and calculates next retry delay.
     *
     * @param logger the logger to use
     * @param operation the operation being retried
     * @param attempt the current attempt number
     * @param maxAttempts the maximum number of attempts allowed
     * @param e the exception that triggered the retry
     */
    public static void logRetryAttempt(Logger logger, String operation, int attempt, int maxAttempts, Exception e) {
        String errorCategory = categorizeError(e);
        logger.warn("{} {} attempt {} failed ({}): {}",
                ProcessingConstants.STATUS_WARNING,
                operation,
                attempt,
                errorCategory,
                e.getMessage());

        if (attempt < maxAttempts) {
            long retryDelay = ProcessingConstants.INITIAL_RETRY_DELAY_MS *
                    (long) Math.pow(ProcessingConstants.RETRY_DELAY_MULTIPLIER, attempt - 1);
            logger.info("Retrying {} in {}ms (attempt {} of {})",
                    operation, retryDelay, attempt + 1, maxAttempts);
        } else {
            logger.error("{} {} failed after {} attempts",
                    ProcessingConstants.STATUS_ERROR,
                    operation,
                    maxAttempts);
        }
    }

    /**
     * Checks if an error should trigger immediate failure (non-retryable critical errors).
     * Includes validation errors, file not found, and permission denied errors.
     *
     * @param e the exception to check
     * @return true if the error should fail immediately without retry, false otherwise
     */
    public static boolean shouldFailImmediately(Exception e) {
        if (e instanceof IllegalArgumentException) {
            return true; // Validation errors shouldn't be retried
        }

        String message = e.getMessage();
        if (message != null) {
            String lowerMessage = message.toLowerCase();
            // File not found, permission denied, etc.
            if (lowerMessage.contains("file not found") ||
                    lowerMessage.contains("access denied") ||
                    lowerMessage.contains("permission denied") ||
                    lowerMessage.contains("invalid file") ||
                    lowerMessage.contains("table does not exist")) {
                return true;
            }
        }

        return false;
    }

    /**
     * Calculates the retry delay for a given attempt number using exponential backoff.
     *
     * @param attemptNumber the current attempt number (1-based)
     * @return the delay in milliseconds before the next retry
     */
    public static long getRetryDelay(int attemptNumber) {
        return ProcessingConstants.INITIAL_RETRY_DELAY_MS *
                (long) Math.pow(ProcessingConstants.RETRY_DELAY_MULTIPLIER, attemptNumber - 1);
    }

    /**
     * Determines the appropriate ExtensionResponse.Error.ExceptionType based on exception type.
     * Returns INPUT_ERROR for IllegalArgumentException, SYSTEM_ERROR for all others.
     *
     * @param e the exception to analyze
     * @return the appropriate ExceptionType for the response
     */
    public static app.krista.extension.executor.ExtensionResponse.Error.ExceptionType getExceptionType(Exception e) {
        if (e instanceof IllegalArgumentException) {
            return app.krista.extension.executor.ExtensionResponse.Error.ExceptionType.INPUT_ERROR;
        }

        // For all other exceptions (connection, SQL, etc.), use SYSTEM_ERROR
        return app.krista.extension.executor.ExtensionResponse.Error.ExceptionType.SYSTEM_ERROR;
    }

    // Overloaded methods for Throwable (includes both Exception and Error)

    /**
     * Categorizes an error type for logging and handling (supports both Exception and Error).
     * Returns MEMORY for OutOfMemoryError, SYSTEM_ERROR for other Errors.
     *
     * @param t the throwable to categorize
     * @return the error category string
     */
    public static String categorizeError(Throwable t) {
        if (t == null) return "UNKNOWN";

        if (t instanceof OutOfMemoryError) {
            return "MEMORY";
        }

        if (t instanceof Exception) {
            return categorizeError((Exception) t);
        }

        if (t instanceof Error) {
            return "SYSTEM_ERROR";
        }

        return "UNKNOWN";
    }

    /**
     * Checks if an error should trigger immediate failure (supports both Exception and Error).
     * OutOfMemoryError and most Errors trigger immediate failure.
     *
     * @param t the throwable to check
     * @return true if the error should fail immediately without retry, false otherwise
     */
    public static boolean shouldFailImmediately(Throwable t) {
        if (t instanceof OutOfMemoryError) {
            return true; // Memory errors need immediate attention
        }

        if (t instanceof Exception) {
            return shouldFailImmediately((Exception) t);
        }

        if (t instanceof Error) {
            return true; // Most errors should fail immediately
        }

        return false;
    }
}
