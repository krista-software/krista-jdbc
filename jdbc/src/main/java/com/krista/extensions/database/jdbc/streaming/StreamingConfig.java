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

package com.krista.extensions.database.jdbc.streaming;

/**
 * Configuration class for streaming Excel processing.
 * Provides optimal chunk sizes and thresholds for different file sizes.
 */
public class StreamingConfig {

    // Chunk size configuration - Balanced for performance and stability
    public static final int DEFAULT_CHUNK_SIZE = 5000;  // Optimal balance of speed and stability
    public static final int SMALL_CHUNK_SIZE = 2000;    // For smaller files
    public static final int LARGE_CHUNK_SIZE = 8000;    // For very large files (conservative)
    public static final int MEMORY_CONSERVATIVE_CHUNK_SIZE = 1000; // Fallback if memory issues

    // File size thresholds
    public static final int SMALL_FILE_THRESHOLD = 10000; // rows
    public static final int LARGE_FILE_THRESHOLD = 100000; // rows

    // Memory management
    public static final double HIGH_MEMORY_THRESHOLD = 0.8; // 80% memory usage
    public static final double LOW_MEMORY_THRESHOLD = 0.4;  // 40% memory usage

    // Processing limits
    public static final int MAX_CHUNK_SIZE = 10000;
    public static final int MIN_CHUNK_SIZE = 100;

    /**
     * Get optimal chunk size based on estimated file size
     */
    public static int getOptimalChunkSize(long estimatedRows) {
        if (estimatedRows < SMALL_FILE_THRESHOLD) {
            // For small files, process in one chunk (but we'll use regular ExcelReader anyway)
            return (int) Math.min(estimatedRows, DEFAULT_CHUNK_SIZE);
        } else if (estimatedRows > LARGE_FILE_THRESHOLD) {
            // For very large files, use larger chunks for efficiency
            return LARGE_CHUNK_SIZE;
        } else {
            // For medium files, use default chunk size
            return DEFAULT_CHUNK_SIZE;
        }
    }

    /**
     * Determine if file should use streaming based on estimated size
     */
    public static boolean shouldUseStreaming(long estimatedRows) {
        return estimatedRows >= SMALL_FILE_THRESHOLD;
    }

    /**
     * Adjust chunk size based on current memory usage
     */
    public static int adjustChunkSizeBasedOnMemory(int currentChunkSize) {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        long maxMemory = runtime.maxMemory();
        double memoryUsagePercent = (double) usedMemory / maxMemory;

        if (memoryUsagePercent > HIGH_MEMORY_THRESHOLD) {
            // High memory usage - reduce chunk size
            int newSize = Math.max(MIN_CHUNK_SIZE, currentChunkSize / 2);
            return newSize;
        } else if (memoryUsagePercent < LOW_MEMORY_THRESHOLD) {
            // Low memory usage - can increase chunk size
            int newSize = Math.min(MAX_CHUNK_SIZE, currentChunkSize * 2);
            return newSize;
        }

        // Memory usage is acceptable - keep current size
        return currentChunkSize;
    }

    /**
     * Get memory usage information for logging
     */
    public static String getMemoryUsageInfo() {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        long maxMemory = runtime.maxMemory();
        long freeMemory = runtime.freeMemory();

        double usedMB = usedMemory / (1024.0 * 1024.0);
        double maxMB = maxMemory / (1024.0 * 1024.0);
        double freeMB = freeMemory / (1024.0 * 1024.0);
        double usagePercent = (double) usedMemory / maxMemory * 100;

        return String.format("Memory: %.1f/%.1f MB (%.1f%% used, %.1f MB free)",
                usedMB, maxMB, usagePercent, freeMB);
    }

    /**
     * Check if memory usage is critical
     */
    public static boolean isMemoryUsageCritical() {
        Runtime runtime = Runtime.getRuntime();
        long usedMemory = runtime.totalMemory() - runtime.freeMemory();
        long maxMemory = runtime.maxMemory();
        double memoryUsagePercent = (double) usedMemory / maxMemory;

        return memoryUsagePercent > HIGH_MEMORY_THRESHOLD;
    }

    /**
     * Force garbage collection and return memory info
     */
    public static String forceGCAndGetMemoryInfo() {
        System.gc();
        try {
            Thread.sleep(100); // Give GC a moment to work
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return getMemoryUsageInfo();
    }
}
