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

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Represents the result of processing a single chunk of Excel data.
 * Used for tracking progress and errors in streaming Excel processing.
 */
public class ChunkResult {
    private int chunkNumber;
    private int startRow;
    private int endRow;
    private int successfulRecords;
    private int failedRecords;
    private String status; // SUCCESS, PARTIAL, FAILED
    private List<String> errors;
    private List<Map<String, Object>> failedRecordDetails;
    private String loadIdentifier;

    public ChunkResult(int chunkNumber, int startRow, int endRow, String loadIdentifier) {
        this.chunkNumber = chunkNumber;
        this.startRow = startRow;
        this.endRow = endRow;
        this.loadIdentifier = loadIdentifier;
        this.errors = new ArrayList<>();
        this.failedRecordDetails = new ArrayList<>();
        this.successfulRecords = 0;
        this.failedRecords = 0;
        this.status = "SUCCESS"; // Default to success
    }

    /**
     * Set the final status based on success/failure counts
     */
    public void setFinalStatus() {
        int totalRecords = successfulRecords + failedRecords;

        if (totalRecords == 0) {
            status = "FAILED";
        } else if (failedRecords == 0) {
            status = "SUCCESS";
        } else if (successfulRecords > 0) {
            status = "PARTIAL";
        } else {
            status = "FAILED";
        }
    }

    /**
     * Add an error message for this chunk
     */
    public void addError(String error) {
        if (error != null && !error.trim().isEmpty()) {
            errors.add(error.trim());
        }
    }

    /**
     * Add a failed record to this chunk result
     */
    public void addFailedRecord(int rowNumber, String reason) {
        Map<String, Object> failedRecord = new HashMap<>();
        failedRecord.put("Row Number", rowNumber);
        failedRecord.put("Reason", reason);
        failedRecordDetails.add(failedRecord);
    }

    /**
     * Set the final counts and update status
     */
    public void setFinalCounts(int total, int successful) {
        this.successfulRecords = successful;
        this.failedRecords = total - successful;
        setFinalStatus();
    }

    /**
     * Get total records processed in this chunk
     */
    public int getTotalRecords() {
        return successfulRecords + failedRecords;
    }

    /**
     * Check if this chunk was completely successful
     */
    public boolean isSuccess() {
        return "SUCCESS".equals(status);
    }

    /**
     * Check if this chunk was partially successful
     */
    public boolean isPartial() {
        return "PARTIAL".equals(status);
    }

    /**
     * Check if this chunk completely failed
     */
    public boolean isFailed() {
        return "FAILED".equals(status);
    }

    // Getters and setters
    public int getChunkNumber() {
        return chunkNumber;
    }

    public void setChunkNumber(int chunkNumber) {
        this.chunkNumber = chunkNumber;
    }

    public int getStartRow() {
        return startRow;
    }

    public void setStartRow(int startRow) {
        this.startRow = startRow;
    }

    public int getEndRow() {
        return endRow;
    }

    public void setEndRow(int endRow) {
        this.endRow = endRow;
    }

    public int getSuccessfulRecords() {
        return successfulRecords;
    }

    public void setSuccessfulRecords(int successfulRecords) {
        this.successfulRecords = successfulRecords;
    }

    public int getFailedRecords() {
        return failedRecords;
    }

    public void setFailedRecords(int failedRecords) {
        this.failedRecords = failedRecords;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getErrors() {
        return new ArrayList<>(errors);
    }

    public void setErrors(List<String> errors) {
        this.errors = errors != null ? new ArrayList<>(errors) : new ArrayList<>();
    }

    public String getLoadIdentifier() {
        return loadIdentifier;
    }

    public void setLoadIdentifier(String loadIdentifier) {
        this.loadIdentifier = loadIdentifier;
    }

    /**
     * Get failed record details for aggregation
     */
    public List<Map<String, Object>> getFailedRecordDetails() {
        return new ArrayList<>(failedRecordDetails);
    }

    @Override
    public String toString() {
        return "ChunkResult{" +
                "chunkNumber=" + chunkNumber +
                ", startRow=" + startRow +
                ", endRow=" + endRow +
                ", successfulRecords=" + successfulRecords +
                ", failedRecords=" + failedRecords +
                ", status='" + status + '\'' +
                ", errors=" + errors.size() +
                ", loadIdentifier='" + loadIdentifier + '\'' +
                '}';
    }
}
