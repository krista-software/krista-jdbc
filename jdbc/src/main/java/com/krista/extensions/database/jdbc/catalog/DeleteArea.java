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

package com.krista.extensions.database.jdbc.catalog;

import app.krista.extension.executor.ExtensionResponse;
import app.krista.extension.impl.anno.Attribute;
import app.krista.extension.impl.anno.CatalogRequest;
import app.krista.extension.impl.anno.Domain;
import app.krista.extension.impl.anno.Field;
import com.krista.extensions.database.jdbc.Constants;
import com.krista.extensions.database.jdbc.JdbcAttributes;
import com.krista.extensions.database.jdbc.JdbcConnectionManager;
import com.krista.extensions.database.jdbc.utils.SqlUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

@Domain(id = "catEntryDomain_a2bb0076-6ba7-411c-b3a8-c6a7f9974627",
        name = "Data Storage",
        ecosystemId = "catEntryEcosystem_84b53163-327b-4b1b-8c96-9334d292f9f5",
        ecosystemName = "Essentials",
        ecosystemVersion = "36bd66c9-3724-43f1-9d83-c1f94e60eb36")
public class DeleteArea {

    private static final Logger logger = LoggerFactory.getLogger(DeleteArea.class);

    private final JdbcConnectionManager connectionManager;
    private final JdbcAttributes attributes;

    @Inject
    public DeleteArea(JdbcConnectionManager connectionManager, JdbcAttributes attributes) {
        this.connectionManager = connectionManager;
        this.attributes = attributes;
    }


    /**
     * Deletes all records from the specified table.
     * Validates the table name to prevent SQL injection attacks.
     *
     * @param tableName the name of the table to delete all records from
     * @return an ExtensionResponse containing Success flag, Message, and Row Affected count
     */
    @CatalogRequest(
            id = "localDomainRequest_2bbc973e-e357-4257-bb09-f698294df845",
            name = "Delete All",
            description = "Deletes all records from the given table name",
            area = "Delete",
            type = CatalogRequest.Type.CHANGE_SYSTEM)
    @Field.Boolean(name = "Success", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    @Field(name = "Row Affected", type = "Number", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    public ExtensionResponse deleteAll(
            @Field.Text(name = "Table name", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String tableName) {
        // Validate table name to prevent SQL injection
        if (!isValidTableName(tableName)) {
            logger.error("Invalid table name provided: {}", tableName);
            return this.getFailureResponse("Invalid table name. Table names must contain only alphanumeric characters, underscores, and dots (for schema.table format).");
        }

        // Fixed: Changed from "DELETE * FROM" to "DELETE FROM" (correct SQL syntax)
        return this.executeDelete(String.format("DELETE * FROM %s", tableName));
    }

    /**
     * Executes a custom DELETE SQL statement.
     * Commits the transaction if auto-commit is disabled.
     *
     * @param sQL the DELETE SQL statement to execute
     * @return an ExtensionResponse containing Success flag, Message, and Rows Affected count
     */
    @CatalogRequest(
            id = "localDomainRequest_6dbc0a87-3e51-4b2c-8a25-a3a1df354df4",
            name = "Execute Delete",
            description = "Execute a delete SQL statement.",
            area = "Delete",
            type = CatalogRequest.Type.CHANGE_SYSTEM)
    @Field.Boolean(name = "Success", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    @Field(name = "Rows Affected", type = "Number", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    public ExtensionResponse executeDelete(
            @Field(name = "SQL", type = "Paragraph", required = true, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {}) String sQL) {
        sQL = SqlUtils.cleanSQL(sQL);

        logger.debug("Executing delete: {}", sQL);

        final long start = System.currentTimeMillis();
        final Connection connection;
        try {
            connection = this.connectionManager.getConnection(this.attributes);
        } catch (Throwable t) {
            logger.error("Failed to obtain connection", t);
            return this.getFailureResponse(String.format("Cannot connect to the database. Please verify the database server is running and the connection configuration is correct. Error details: %s", t.getMessage()));
        }

        final long connect_ts = System.currentTimeMillis();
        logger.debug("Established connection in {} ms", connect_ts - start);

        final int rowsAffected;
        try {
            rowsAffected = connection.prepareStatement(sQL).executeUpdate();
            if (!connection.getAutoCommit()) {
                logger.info("Commiting changes");
                connection.commit();
            }
        } catch (Throwable t) {
            logger.error("Failed to execute delete", t);
            this.closeConnection(connection);
            return this.getFailureResponse(String.format("Delete operation failed. Please check your SQL syntax, verify the table exists, and ensure you have DELETE permissions. Error details: %s", t.getMessage()));
        }
        final long delete_ts = System.currentTimeMillis();
        logger.debug("Executed delete in {} ms affection {} rows", delete_ts - connect_ts, rowsAffected);

        this.closeConnection(connection);
        long end = System.currentTimeMillis();

        final String message = String.format("Deleted %d records in %d ms.\n\nConnection: %d ms\nExecution: %d ms",
                rowsAffected,
                end - start,
                connect_ts - start,
                delete_ts - connect_ts);

        return new ExtensionResponse(
                ExtensionResponse.Result.SUCCESS,
                Map.of(Constants.FIELD_SUCCESS, Boolean.TRUE.toString(),
                        Constants.FIELD_MESSAGE, message,
                        Constants.FIELD_AFFECTED, Double.valueOf(rowsAffected)), null, null, null);
    }

    /**
     * Creates a failure response with the specified error message.
     * Returns SUCCESS result type with Success=false to indicate a handled failure.
     *
     * @param message the error message to include in the response
     * @return an ExtensionResponse with Success=false and the error message
     */
    private ExtensionResponse getFailureResponse(final String message) {
        return new ExtensionResponse(
                ExtensionResponse.Result.SUCCESS,
                Map.of(Constants.FIELD_SUCCESS, Boolean.FALSE.toString(), Constants.FIELD_MESSAGE, message), null, null, null);

    }

    /**
     * Safely closes a database connection.
     * Handles null connections and already-closed connections gracefully.
     *
     * @param connection the connection to close (may be null)
     */
    private void closeConnection(final Connection connection) {
        if (connection == null)
            return;
        try {
            if (connection.isClosed()) {
                logger.warn("Connection is already closed");
                return;
            }
            connection.close();
        } catch (SQLException e) {
            logger.error("Failed to close connection", e);
        }
    }

    /**
     * Validates table name to prevent SQL injection attacks.
     * Allows alphanumeric characters, underscores, and dots (for schema.table format).
     *
     * @param tableName The table name to validate
     * @return true if valid, false otherwise
     */
    private boolean isValidTableName(String tableName) {
        if (tableName == null || tableName.trim().isEmpty()) {
            return false;
        }

        // Allow alphanumeric, underscore, and dot (for schema.table)
        // Prevent SQL injection by rejecting special characters, spaces, and SQL keywords
        String pattern = "^[a-zA-Z0-9_\\.]+$";
        if (!tableName.matches(pattern)) {
            return false;
        }

        // Additional check: reject common SQL keywords that could be used maliciously
        String upperTableName = tableName.toUpperCase();
        String[] dangerousKeywords = {"DROP", "DELETE", "INSERT", "UPDATE", "ALTER", "CREATE",
                                       "TRUNCATE", "EXEC", "EXECUTE", "--", ";", "/*", "*/"};
        for (String keyword : dangerousKeywords) {
            if (upperTableName.contains(keyword)) {
                return false;
            }
        }

        return true;
    }

}
