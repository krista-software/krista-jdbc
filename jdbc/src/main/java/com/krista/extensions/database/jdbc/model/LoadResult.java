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

package com.krista.extensions.database.jdbc.model;

import app.krista.extension.executor.ExtensionResponse;
import com.krista.extensions.database.jdbc.catalog.extresp.ExtensionResponseFactory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the result of an Excel-to-Database load operation.
 * Tracks success/failure status, error messages, and failed record details.
 */
public class LoadResult {
    private String result;                          // "Success", "Partial", "Failure"
    private String message;                         // Overall status message
    private List<Map<String, Object>> failedRecords; // Failed record details
    private int totalRecords;
    private int successfulRecords;
    private String loadIdentifier;

    // New chunk-based tracking for streaming support
    private int totalChunks;
    private int processedChunks;
    private List<ChunkResult> chunkResults;

    public LoadResult() {
        this.failedRecords = new ArrayList<>();
        this.totalRecords = 0;
        this.successfulRecords = 0;
        this.totalChunks = 0;
        this.processedChunks = 0;
        this.chunkResults = new ArrayList<>();
    }

    public LoadResult(String loadIdentifier) {
        this();
        this.loadIdentifier = loadIdentifier;
    }

    /**
     * Add a failed record with row number and reason
     */
    public void addFailedRecord(int rowNumber, String reason) {
        Map<String, Object> failedRecord = new HashMap<>();
        failedRecord.put("Row Number", rowNumber);
        failedRecord.put("Reason", reason != null ? reason : "Unknown error");
        failedRecords.add(failedRecord);
    }

    /**
     * Set the final status based on success/failure counts
     */
    public void setFinalStatus() {
        if (totalRecords == 0) {
            result = "Failure";
            message = "No records were processed";
        } else if (successfulRecords == totalRecords) {
            result = "Success";
            message = String.format("Successfully loaded %d records", successfulRecords);
        } else if (successfulRecords > 0) {
            result = "Partial";
            message = String.format("Partially loaded %d of %d records (%d failed)",
                    successfulRecords, totalRecords, totalRecords - successfulRecords);
        } else {
            result = "Failure";
            message = String.format("Failed to load any records (%d total)", totalRecords);
        }

        // Add load identifier to message if available
        if (loadIdentifier != null) {
            message += " (Load ID: " + loadIdentifier + ")";
        }
    }

    /**
     * Convert to ExtensionResponse format for catalog request return
     */
    public ExtensionResponse toExtensionResponse() {
        // Ensure final status is set
        if (result == null) {
            setFinalStatus();
        }

        // Create response using the ExtensionResponseFactory
        Map<String, Object> values = new HashMap<>();
        values.put("Result", result);
        values.put("Message", message);
        values.put("Failed Records", failedRecords);

        return ExtensionResponseFactory.create(values);
    }

    /**
     * Increment the total record count
     */
    public void incrementTotalRecords() {
        totalRecords++;
    }

    /**
     * Increment the successful record count
     */
    public void incrementSuccessfulRecords() {
        successfulRecords++;
    }

    /**
     * Add multiple records to total count
     */
    public void addTotalRecords(int count) {
        totalRecords += count;
    }

    /**
     * Add multiple records to successful count
     */
    public void addSuccessfulRecords(int count) {
        successfulRecords += count;
    }

    /**
     * Get the number of failed records
     */
    public int getFailedRecordCount() {
        return totalRecords - successfulRecords;
    }

    /**
     * Check if the load was completely successful
     */
    public boolean isSuccess() {
        return "Success".equals(result);
    }

    /**
     * Check if the load was partially successful
     */
    public boolean isPartial() {
        return "Partial".equals(result);
    }

    /**
     * Check if the load completely failed
     */
    public boolean isFailure() {
        return "Failure".equals(result);
    }

    /**
     * Add a chunk result to the aggregated results (for streaming support)
     */
    public void addChunkResult(ChunkResult chunkResult) {
        if (chunkResult != null) {
            chunkResults.add(chunkResult);
            processedChunks++;

            // Aggregate the chunk's statistics
            addTotalRecords(chunkResult.getTotalRecords());
            addSuccessfulRecords(chunkResult.getSuccessfulRecords());

            // Add any failed records from this chunk
            if (chunkResult.getFailedRecordDetails() != null) {
                failedRecords.addAll(chunkResult.getFailedRecordDetails());
            }
        }
    }

    /**
     * Check if there are partial failures across chunks
     */
    public boolean hasPartialFailures() {
        return chunkResults.stream().anyMatch(chunk -> chunk.getFailedRecords() > 0);
    }

    /**
     * Get all chunk-level error messages
     */
    public List<String> getChunkErrors() {
        return chunkResults.stream()
                .filter(chunk -> chunk.getErrors() != null && !chunk.getErrors().isEmpty())
                .flatMap(chunk -> chunk.getErrors().stream())
                .collect(java.util.stream.Collectors.toList());
    }

    // Getters and Setters
    public String getResult() {
        return result;
    }

    public void setResult(String result) {
        this.result = result;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<Map<String, Object>> getFailedRecords() {
        return failedRecords;
    }

    public void setFailedRecords(List<Map<String, Object>> failedRecords) {
        this.failedRecords = failedRecords != null ? failedRecords : new ArrayList<>();
    }

    public int getTotalRecords() {
        return totalRecords;
    }

    public void setTotalRecords(int totalRecords) {
        this.totalRecords = totalRecords;
    }

    public int getSuccessfulRecords() {
        return successfulRecords;
    }

    public void setSuccessfulRecords(int successfulRecords) {
        this.successfulRecords = successfulRecords;
    }

    public String getLoadIdentifier() {
        return loadIdentifier;
    }

    public void setLoadIdentifier(String loadIdentifier) {
        this.loadIdentifier = loadIdentifier;
    }

    public int getTotalChunks() {
        return totalChunks;
    }

    public void setTotalChunks(int totalChunks) {
        this.totalChunks = totalChunks;
    }

    public int getProcessedChunks() {
        return processedChunks;
    }

    public void setProcessedChunks(int processedChunks) {
        this.processedChunks = processedChunks;
    }

    public List<ChunkResult> getChunkResults() {
        return new ArrayList<>(chunkResults);
    }

    @Override
    public String toString() {
        return "LoadResult{" +
                "result='" + result + '\'' +
                ", message='" + message + '\'' +
                ", totalRecords=" + totalRecords +
                ", successfulRecords=" + successfulRecords +
                ", failedRecords=" + failedRecords.size() +
                ", loadIdentifier='" + loadIdentifier + '\'' +
                ", totalChunks=" + totalChunks +
                ", processedChunks=" + processedChunks +
                '}';
    }
}
