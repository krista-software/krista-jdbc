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

import com.krista.extensions.database.jdbc.config.ProcessingConstants;
import org.slf4j.Logger;

/**
 * Centralized performance monitoring utilities for JDBC extension.
 * Provides memory tracking, performance metrics, and monitoring capabilities.
 */
public class PerformanceMonitor {

    /**
     * Get current memory usage information as formatted string
     */
    public static String getMemoryUsageInfo() {
        Runtime runtime = Runtime.getRuntime();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory();

        double usedMB = usedMemory / (1024.0 * 1024.0);
        double maxMB = maxMemory / (1024.0 * 1024.0);
        double freeMB = (maxMemory - usedMemory) / (1024.0 * 1024.0);
        double usagePercent = (usedMemory * 100.0) / maxMemory;

        return String.format("Memory: %.1f/%.1f MB (%.1f%% used, %.1f MB free)",
                usedMB, maxMB, usagePercent, freeMB);
    }

    /**
     * Get memory usage as percentage
     */
    public static double getMemoryUsagePercent() {
        Runtime runtime = Runtime.getRuntime();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory();

        return (usedMemory * 100.0) / maxMemory;
    }

    /**
     * Check if memory usage is high (above warning threshold)
     */
    public static boolean isMemoryUsageHigh() {
        return getMemoryUsagePercent() > ProcessingConstants.MEMORY_WARNING_THRESHOLD_PERCENT;
    }

    /**
     * Get memory usage details for debugging
     */
    public static MemoryInfo getDetailedMemoryInfo() {
        Runtime runtime = Runtime.getRuntime();
        long totalMemory = runtime.totalMemory();
        long freeMemory = runtime.freeMemory();
        long usedMemory = totalMemory - freeMemory;
        long maxMemory = runtime.maxMemory();

        return new MemoryInfo(usedMemory, totalMemory, maxMemory, freeMemory);
    }

    /**
     * Calculate records per second
     */
    public static double calculateRecordsPerSecond(int records, long durationMs) {
        if (durationMs <= 0) return 0.0;
        return (double) records / (durationMs / 1000.0);
    }

    /**
     * Format records per second for display
     */
    public static String formatRecordsPerSecond(int records, long durationMs) {
        double recordsPerSecond = calculateRecordsPerSecond(records, durationMs);
        return String.format("%.2f", recordsPerSecond);
    }

    /**
     * Log performance metrics with consistent format
     */
    public static void logPerformanceMetrics(Logger logger, String operation,
                                             long durationMs, int records) {
        double recordsPerSecond = calculateRecordsPerSecond(records, durationMs);
        String memoryInfo = getMemoryUsageInfo();

        logger.info("{} {} completed: {} records in {}ms ({} records/second). {}",
                ProcessingConstants.STATUS_SUCCESS,
                operation,
                records,
                durationMs,
                formatRecordsPerSecond(records, durationMs),
                memoryInfo);
    }

    /**
     * Log performance metrics for chunk processing
     */
    public static void logChunkPerformance(Logger logger, int chunkNumber,
                                           int records, long durationMs,
                                           int successfulRecords, int failedRecords) {
        double recordsPerSecond = calculateRecordsPerSecond(records, durationMs);
        String memoryInfo = getMemoryUsageInfo();
        String statusIcon = failedRecords == 0 ? ProcessingConstants.STATUS_SUCCESS :
                successfulRecords > 0 ? ProcessingConstants.STATUS_WARNING :
                        ProcessingConstants.STATUS_ERROR;

        logger.info("{} Completed chunk {}: {} successful, {} failed in {}ms ({} rec/sec). {}",
                statusIcon,
                chunkNumber,
                successfulRecords,
                failedRecords,
                durationMs,
                formatRecordsPerSecond(records, durationMs),
                memoryInfo);
    }

    /**
     * Log memory warning if usage is high
     */
    public static void checkAndLogMemoryWarning(Logger logger, String context) {
        if (isMemoryUsageHigh()) {
            double usagePercent = getMemoryUsagePercent();
            logger.warn("{} High memory usage detected in {}: {:.1f}% - {}",
                    ProcessingConstants.STATUS_WARNING,
                    context,
                    usagePercent,
                    getMemoryUsageInfo());
        }
    }

    /**
     * Force garbage collection and log memory improvement
     */
    public static void forceGarbageCollectionAndLog(Logger logger, String context) {
        String beforeMemory = getMemoryUsageInfo();

        System.gc();

        // Give GC a moment to work
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        String afterMemory = getMemoryUsageInfo();
        logger.info("Garbage collection triggered in {}: Before: {}, After: {}",
                context, beforeMemory, afterMemory);
    }

    /**
     * Calculate processing rate (records per minute)
     */
    public static double calculateRecordsPerMinute(int records, long durationMs) {
        if (durationMs <= 0) return 0.0;
        return (double) records / (durationMs / 60000.0);
    }

    /**
     * Estimate remaining time based on current progress
     */
    public static long estimateRemainingTime(int processedRecords, int totalRecords, long elapsedMs) {
        if (processedRecords <= 0 || totalRecords <= processedRecords) {
            return 0;
        }

        double progressRatio = (double) processedRecords / totalRecords;
        double estimatedTotalTime = elapsedMs / progressRatio;
        return (long) (estimatedTotalTime - elapsedMs);
    }

    /**
     * Format duration in human-readable format
     */
    public static String formatDuration(long durationMs) {
        if (durationMs < 1000) {
            return durationMs + "ms";
        } else if (durationMs < 60000) {
            return String.format("%.1fs", durationMs / 1000.0);
        } else {
            long minutes = durationMs / 60000;
            long seconds = (durationMs % 60000) / 1000;
            return String.format("%dm %ds", minutes, seconds);
        }
    }

    /**
     * Memory information container
     */
    public static class MemoryInfo {
        public final long usedMemory;
        public final long totalMemory;
        public final long maxMemory;
        public final long freeMemory;
        public final double usagePercent;

        public MemoryInfo(long usedMemory, long totalMemory, long maxMemory, long freeMemory) {
            this.usedMemory = usedMemory;
            this.totalMemory = totalMemory;
            this.maxMemory = maxMemory;
            this.freeMemory = freeMemory;
            this.usagePercent = (usedMemory * 100.0) / maxMemory;
        }

        @Override
        public String toString() {
            return String.format("MemoryInfo[used=%.1fMB, max=%.1fMB, usage=%.1f%%]",
                    usedMemory / (1024.0 * 1024.0),
                    maxMemory / (1024.0 * 1024.0),
                    usagePercent);
        }
    }
}
