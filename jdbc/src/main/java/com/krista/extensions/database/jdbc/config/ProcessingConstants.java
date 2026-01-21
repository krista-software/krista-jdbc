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

package com.krista.extensions.database.jdbc.config;

/**
 * Central configuration constants for JDBC extension processing.
 * Consolidates all magic numbers and configuration values in one place.
 */
public class ProcessingConstants {

    // File size estimation constants
    public static final int XLSX_BYTES_PER_ROW = 750;  // Conservative estimate for .xlsx files
    public static final int XLSX_BYTES_PER_CELL = 75;  // Conservative estimate for .xlsx files
    public static final int XLS_BYTES_PER_CELL = 25;  // Conservative estimate for .xlsx files

    // Row processing limits
    public static final long MIN_ESTIMATED_ROWS = 100;        // Minimum row estimate
    public static final long MAX_ESTIMATED_ROWS = 1_000_000;  // Maximum row estimate (1M)
    public static final long DEFAULT_ESTIMATED_ROWS = 1000;   // Default when estimation fails

    // Retry configuration
    public static final int MAX_RETRIES = 3;                  // Maximum retry attempts
    public static final int INITIAL_RETRY_DELAY_MS = 1000;    // Initial retry delay (1 second)
    public static final int RETRY_DELAY_MULTIPLIER = 2;       // Exponential backoff multiplier

    // Memory and performance monitoring
    public static final int MEMORY_WARNING_THRESHOLD_PERCENT = 90;    // Warn at 90% memory usage

    // Supported file formats
    public static final String FORMAT_XLSX = "xlsx";
    public static final String FORMAT_XLSM = "xlsm";
    public static final String FORMAT_XLS = "xls";
    public static final String FORMAT_UNKNOWN = "unknown";

    // Log message templates for consistency
    public static final String LOG_FILE_ANALYSIS = "File analysis: {} rows estimated, format: {}";
    public static final String LOG_STREAMING_START = "Using streaming approach for {} file (estimated {} rows)";
    public static final String LOG_REGULAR_START = "Using regular approach for {} (estimated {} rows)";
    public static final String LOG_CHUNK_PROCESSING = "📦 Processing chunk {} with {} rows";
    public static final String LOG_CHUNK_COMPLETED = "✅ Completed chunk {}: {} successful, {} failed. Memory: {}";
    public static final String LOG_BULK_COPY_START = "Starting BULK COPY for {} records to table '{}'";
    public static final String LOG_BULK_COPY_COMPLETED = "BULK COPY COMPLETED: {} records in {}ms ({} records/second)";

    // Status indicators for logging
    public static final String STATUS_SUCCESS = "✅";
    public static final String STATUS_WARNING = "⚠️";
    public static final String STATUS_ERROR = "❌";
    public static final String STATUS_PROCESSING = "📦";

    // Private constructor to prevent instantiation
    private ProcessingConstants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * Get bytes per row estimate based on file format
     */
    public static int getBytesPerRow(String fileExtension, int columns) {
        switch (fileExtension) {
            case FORMAT_XLS:
                return columns * XLS_BYTES_PER_CELL;
            case FORMAT_XLSX:
            case FORMAT_XLSM:
            default:
                return columns * XLSX_BYTES_PER_CELL; // Default to xlsx estimate
        }
    }

    /**
     * Check if file format supports streaming
     */
    public static boolean isStreamableFormat(String fileExtension) {
        return FORMAT_XLSX.equals(fileExtension) || FORMAT_XLSM.equals(fileExtension) || FORMAT_XLS.equals(fileExtension);
    }

    /**
     * Apply bounds to estimated row count
     */
    public static long applyRowBounds(long estimatedRows) {
        return Math.max(MIN_ESTIMATED_ROWS, Math.min(MAX_ESTIMATED_ROWS, estimatedRows));
    }
}
