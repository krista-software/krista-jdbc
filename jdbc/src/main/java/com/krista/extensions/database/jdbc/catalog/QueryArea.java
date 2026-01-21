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

import app.krista.extension.executor.*;
import app.krista.extension.impl.anno.CatalogRequest;
import app.krista.extension.impl.anno.*;
import app.krista.model.base.FreeForm;
import com.krista.extensions.database.jdbc.Constants;
import com.krista.extensions.database.jdbc.JdbcAttributes;
import com.krista.extensions.database.jdbc.JdbcConnectionManager;
import com.krista.extensions.database.jdbc.utils.SqlUtils;
import org.apache.commons.text.StringEscapeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.sql.*;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.time.OffsetTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Domain(id = "catEntryDomain_a2bb0076-6ba7-411c-b3a8-c6a7f9974627",
        name = "Data Storage",
        ecosystemId = "catEntryEcosystem_84b53163-327b-4b1b-8c96-9334d292f9f5",
        ecosystemName = "Essentials",
        ecosystemVersion = "056c3e32-111e-44e4-8aeb-2237faee57b5")
public class QueryArea {

    private static final Logger logger = LoggerFactory.getLogger(QueryArea.class);

    private final JdbcConnectionManager connectionManager;
    private final JdbcAttributes attributes;

    @Inject
    public QueryArea(JdbcConnectionManager connectionManager, JdbcAttributes attributes) {
        this.connectionManager = connectionManager;
        this.attributes = attributes;
    }

    /**
     * Executes a SELECT query and returns results as a list of FreeForm entities.
     * Automatically maps SQL column types to appropriate Krista field types.
     * Validates the SQL to prevent dangerous operations like DROP, DELETE, or UPDATE.
     *
     * @param sQL the SELECT SQL query to execute
     * @return an ExtensionResponse containing Success flag, Message, and Entities list
     */
    @CatalogRequest(
            id = "localDomainRequest_d11fa2a5-6925-4395-8813-2c13ba1e6989",
            name = "Query For Entities",
            description = "Select a set of records from a table and convert them to unknown entities",
            area = "Query",
            type = CatalogRequest.Type.QUERY_SYSTEM)
    @Field.Boolean(name = "Success", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    @Field.Desc(name = "Entities", type = "[ Composite ]", required = false)
    public ExtensionResponse queryForEntities(
            @Field(name = "SQL", type = "Paragraph", required = true, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {}) String sQL) {
        sQL = SqlUtils.cleanSQL(sQL);

        // Validate SQL to prevent dangerous operations
        if (!isValidQuerySQL(sQL)) {
            logger.error("Invalid or potentially dangerous SQL query provided");
            return this.getFailureResponse("Invalid SQL query. Only SELECT statements are allowed. Queries containing DROP, DELETE, INSERT, UPDATE, ALTER, TRUNCATE, or EXEC are not permitted.");
        }

        logger.debug("Executing query for entities: {}", sQL);

        final long start = System.currentTimeMillis();
        final Connection connection;
        try {
            connection = this.connectionManager.getConnection(this.attributes);

            // Validate connection before use
            if (connection == null || connection.isClosed()) {
                logger.error("Invalid connection: connection is null or closed");
                return this.getFailureResponse("Invalid database connection. Please verify the connection configuration and try again.");
            }
        } catch (Throwable t) {
            logger.error("Failed to obtain connection", t);
            return this.getFailureResponse(String.format("Cannot connect to the database. Please verify the database server is running and the connection configuration is correct. Error details: %s", t.getMessage()));
        }

        final long connect_ts = System.currentTimeMillis();
        logger.debug("Established connection in {} ms", connect_ts - start);

        final ResultSet rs;
        try {
            rs = connection.prepareStatement(sQL).executeQuery();
        } catch (Throwable t) {
            logger.error("Failed to execute query", t);
            this.closeConnection(connection);
            return this.getFailureResponse(String.format("Query execution failed. Please check your SQL syntax, verify that all tables and columns exist, and ensure you have SELECT permissions. Error details: %s", t.getMessage()));
        }
        final long query_ts = System.currentTimeMillis();
        logger.debug("Executed query in {} ms.", query_ts - connect_ts);

        final List<FreeForm> entities = new ArrayList<>();
        try {

            final ResultSetMetaData metaData = rs.getMetaData();
            final Map<String, Integer> cols = new HashMap<>();
            for (int i = 1; i <= metaData.getColumnCount(); i++) {
                cols.put(metaData.getColumnName(i), metaData.getColumnType(i));
            }


            while (rs.next()) {

                final FreeForm freeForm = new FreeForm();
                for (final Map.Entry<String, Integer> col : cols.entrySet()) {

                    final String name = col.getKey();
                    final String type;
                    final Object value;

                    switch (col.getValue()) {

                        //Yes/No
                        case Types.BOOLEAN:
                            type = "Switch";
                            value = rs.getBoolean(name);
                            break;

                        //Number
                        case Types.BIT:
                        case Types.BIGINT:
                        case Types.TINYINT:
                        case Types.SMALLINT:
                        case Types.INTEGER:
                        case Types.FLOAT:
                        case Types.REAL:
                        case Types.DOUBLE:
                        case Types.NUMERIC:
                        case Types.DECIMAL:
                            type = "Number";
                            value = rs.getDouble(name);
                            break;

                        //Paragraph
                        case Types.LONGVARCHAR:
                        case Types.LONGNVARCHAR:
                        case Types.CLOB:
                        case Types.NCLOB:
                        case Types.SQLXML:
                            type = "Paragraph";
                            value = rs.getString(name);
                            break;

                        //Identifier
                        case Types.ROWID:
                            type = "Identifier";
                            value = rs.getRowId(name).toString();
                            break;

                        //Date
                        case Types.DATE:
                            type = "Date";
                            Date date = rs.getDate(name);
                            value = date != null ? date.getTime() : null;
                            break;
                        case Types.TIMESTAMP:
                            type = "Date";
                            Timestamp ts = rs.getTimestamp(name);
                            value = ts != null ? ts.getTime() : null;
                            break;
                        case Types.TIME:
                            type = "Date";
                            Time time = rs.getTime(name);
                            value = time != null ? time.getTime() : null;
                            break;
                        case Types.TIME_WITH_TIMEZONE:
                            type = "Date";
                            OffsetTime ot = rs.getObject(name, OffsetTime.class);
                            final LocalDate localDate = LocalDate.ofEpochDay(0);
                            value = ot != null ? ot.toEpochSecond(localDate) : null;
                            break;
                        case Types.TIMESTAMP_WITH_TIMEZONE:
                            type = "Date";
                            OffsetDateTime odt = rs.getObject(name, OffsetDateTime.class);
                            value = odt != null ? odt.toInstant().toEpochMilli() : null;
                            break;

                        //Unsupported
                        case Types.BINARY:
                            type = "Text";
                            value = "BINARY data type is unsupported";
                            break;
                        case Types.VARBINARY:
                            type = "Text";
                            value = "VARBINARY data type is unsupported";
                            break;
                        case Types.LONGVARBINARY:
                            type = "Text";
                            value = "LONGVARBINARY data type is unsupported";
                            break;
                        case Types.NULL:
                            type = "Text";
                            value = "NULL";
                            break;
                        case Types.JAVA_OBJECT:
                            type = "Text";
                            value = "JAVA_OBJECT data type is unsupported";
                            break;
                        case Types.DISTINCT:
                            type = "Text";
                            value = "DISTINCT data type is unsupported";
                            break;
                        case Types.STRUCT:
                            type = "Text";
                            value = "STRUCT data type is unsupported";
                            break;
                        case Types.ARRAY:
                            type = "Text";
                            value = "ARRAY data type is unsupported";
                            break;
                        case Types.BLOB:
                            type = "Text";
                            value = "BLOB data type is unsupported";
                            break;
                        //Text
                        case Types.CHAR:
                        case Types.VARCHAR:
                        case Types.OTHER:
                        case Types.REF:
                        case Types.DATALINK:
                        case Types.NCHAR:
                        case Types.NVARCHAR:
                        case Types.REF_CURSOR:
                        default:

                            type = "Text";
                            value = rs.getString(name);

                    }

                    if (logger.isTraceEnabled()) {
                        logger.trace("Adding value to free form | {}[{}] ->{}[{}]", name, col.getValue(), value != null ? value.getClass().getSimpleName() : "NULL", value);
                    }

                    freeForm.put(name, type, value);

                }

                entities.add(freeForm);

            }
        } catch (Throwable t) {
            logger.warn("Failed to process query results", t);
            this.closeConnection(connection);
            return this.getFailureResponse(String.format("Unable to process query results: %s", t.getMessage()));
        }
        long processing_ts = System.currentTimeMillis();
        logger.info("Used {} ms to process {} records", processing_ts - query_ts, entities.size());

        this.closeConnection(connection);
        long end = System.currentTimeMillis();

        final String message = String.format("Processed %d records in %d ms.\n\nConnection: %d ms\nExecution: %d ms\nProcessing: %d ms",
                entities.size(),
                end - start,
                connect_ts - start,
                query_ts - connect_ts,
                processing_ts - query_ts);

        return new ExtensionResponse(
                ExtensionResponse.Result.SUCCESS,
                Map.of(Constants.FIELD_SUCCESS, Boolean.TRUE.toString(),
                        Constants.FIELD_MESSAGE, message,
                        Constants.FIELD_ENTITIES, entities), null, null, null);

    }

    /**
     * Executes a SELECT query that returns a single column and converts results to a list of text values.
     * Validates the SQL to prevent dangerous operations.
     *
     * @param sQL the SELECT SQL query to execute (should return a single column)
     * @return an ExtensionResponse containing Success flag, Message, and Values list
     */
    @CatalogRequest(
            id = "localDomainRequest_3e1431b3-fefa-4e6a-b2a9-68f5860cf309",
            name = "Query for list of text",
            description = "Execute a query that produces a single column that is converted to a list of text",
            area = "Query",
            type = CatalogRequest.Type.QUERY_SYSTEM)
    @Field.Boolean(name = "Success", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    @Field.Desc(name = "Values", type = "[ Text ]", required = false)
    public ExtensionResponse queryForListOfText(
            @Field(name = "SQL", type = "Paragraph", required = true, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {}) String sQL) {
        sQL = SqlUtils.cleanSQL(sQL);

        // Validate SQL to prevent dangerous operations
        if (!isValidQuerySQL(sQL)) {
            logger.error("Invalid or potentially dangerous SQL query provided");
            return this.getFailureResponse("Invalid SQL query. Only SELECT statements are allowed. Queries containing DROP, DELETE, INSERT, UPDATE, ALTER, TRUNCATE, or EXEC are not permitted.");
        }

        logger.debug("Executing query for list of text: {}", sQL);

        final long start = System.currentTimeMillis();
        final Connection connection;
        try {
            connection = this.connectionManager.getConnection(this.attributes);

            // Validate connection before use
            if (connection == null || connection.isClosed()) {
                logger.error("Invalid connection: connection is null or closed");
                return this.getFailureResponse("Invalid database connection. Please verify the connection configuration and try again.");
            }
        } catch (Throwable t) {
            logger.error("Failed to obtain connection", t);
            return this.getFailureResponse(String.format("Cannot connect to the database. Please verify the database server is running and the connection configuration is correct. Error details: %s", t.getMessage()));
        }

        final long connect_ts = System.currentTimeMillis();
        logger.debug("Established connection in {} ms", connect_ts - start);

        final ResultSet rs;
        try {
            rs = connection.prepareStatement(sQL).executeQuery();
        } catch (Throwable t) {
            logger.error("Failed to execute query", t);
            this.closeConnection(connection);
            return this.getFailureResponse(String.format("Query execution failed. Please check your SQL syntax, verify that all tables and columns exist, and ensure you have SELECT permissions. Error details: %s", t.getMessage()));
        }
        final long query_ts = System.currentTimeMillis();
        logger.debug("Executed query in {} ms.", query_ts - connect_ts);


        final List<String> values = new ArrayList<>();

        try {
            while (rs.next()) {
                values.add(rs.getString(1));
            }

        } catch (Throwable t) {
            logger.warn("processing query results failed", t);
            this.closeConnection(connection);
            return this.getFailureResponse(String.format("Unable to process query results: %s", t.getMessage()));
        }
        long processing_ts = System.currentTimeMillis();
        logger.info("Used {} ms to process query results producing {} values", processing_ts - query_ts, values.size());
        this.closeConnection(connection);

        long end = System.currentTimeMillis();

        final StringBuilder messageBuffer = new StringBuilder()
                .append("Processed query in ")
                .append(end - start)
                .append(" ms\n\nConnection: ")
                .append(connect_ts - start)
                .append("\nExecution: ")
                .append(query_ts - connect_ts)
                .append(" ms\nProcessing: ")
                .append(processing_ts - query_ts)
                .append("\n");


        Map<String, Object> result = new HashMap<>();
        result.put(Constants.FIELD_SUCCESS, Boolean.TRUE.toString());
        result.put(Constants.FIELD_MESSAGE, messageBuffer.toString());
        result.put(Constants.FIELD_VALUES, values);

        return new ExtensionResponse(
                ExtensionResponse.Result.SUCCESS,
                result,
                null,
                null,
                null);

    }

    /**
     * Executes a SELECT query that returns a single value (first column of first row).
     * Returns the value as either Text Value or Number Value depending on the column type.
     * Validates the SQL to prevent dangerous operations.
     *
     * @param sQL the SELECT SQL query to execute (should return a single value)
     * @return an ExtensionResponse containing Success flag, Message, and either Text Value or Number Value
     */
    @CatalogRequest(
            id = "localDomainRequest_b44b4d26-87ab-44d5-b141-d328e91bb937",
            name = "Query For Single Value",
            description = "Execute an SQL query for a single value.",
            area = "Query",
            type = CatalogRequest.Type.QUERY_SYSTEM)
    @Field.Text(name = "Text Value", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Number Value", type = "Number", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field.Boolean(name = "Success", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    public ExtensionResponse queryForSingleValue(
            @Field(name = "SQL", type = "Paragraph", required = true, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {}) String sQL) {

        sQL = SqlUtils.cleanSQL(sQL);

        // Validate SQL to prevent dangerous operations
        if (!isValidQuerySQL(sQL)) {
            logger.error("Invalid or potentially dangerous SQL query provided");
            return this.getFailureResponse("Invalid SQL query. Only SELECT statements are allowed. Queries containing DROP, DELETE, INSERT, UPDATE, ALTER, TRUNCATE, or EXEC are not permitted.");
        }

        logger.debug("Executing query for single value: {}", sQL);


        final long start = System.currentTimeMillis();
        final Connection connection;
        try {
            connection = this.connectionManager.getConnection(this.attributes);

            // Validate connection before use
            if (connection == null || connection.isClosed()) {
                logger.error("Invalid connection: connection is null or closed");
                return this.getFailureResponse("Invalid database connection. Please verify the connection configuration and try again.");
            }
        } catch (Throwable t) {
            logger.error("Failed to obtain connection", t);
            return this.getFailureResponse(String.format("Cannot connect to the database. Please verify the database server is running and the connection configuration is correct. Error details: %s", t.getMessage()));
        }

        final long connect_ts = System.currentTimeMillis();
        logger.debug("Established connection in {} ms", connect_ts - start);

        final ResultSet rs;
        try {
            rs = connection.prepareStatement(sQL).executeQuery();
        } catch (Throwable t) {
            logger.error("Failed to execute query", t);
            this.closeConnection(connection);
            return this.getFailureResponse(String.format("Query execution failed. Please check your SQL syntax, verify that all tables and columns exist, and ensure you have SELECT permissions. Error details: %s", t.getMessage()));
        }
        final long query_ts = System.currentTimeMillis();
        logger.debug("Executed query in {} ms.", query_ts - connect_ts);

        final String textValue;
        final Double numberValue;
        final boolean hasMore;

        try {
            final ResultSetMetaData metaData = rs.getMetaData();

            if (metaData.getColumnCount() == 0) {
                logger.error("ResultSet contains no columns!");
                this.closeConnection(connection);
                return this.getFailureResponse("Results contains no columns!");
            }

            if (!rs.next()) {
                logger.error("ResultSet contains no records!");
                this.closeConnection(connection);
                return this.getFailureResponse("Query results contains no records!");

            }

            switch (metaData.getColumnType(1)) {
                //Number
                case Types.BIT:
                case Types.BIGINT:
                case Types.TINYINT:
                case Types.SMALLINT:
                case Types.INTEGER:
                case Types.FLOAT:
                case Types.REAL:
                case Types.DOUBLE:
                case Types.NUMERIC:
                case Types.DECIMAL:
                    logger.debug("Extracting value as number");
                    numberValue = rs.getDouble(1);
                    textValue = null;
                    break;
                //Text
                case Types.LONGVARCHAR:
                case Types.LONGNVARCHAR:
                case Types.CLOB:
                case Types.NCLOB:
                case Types.SQLXML:
                case Types.CHAR:
                case Types.VARCHAR:
                case Types.OTHER:
                case Types.REF:
                case Types.DATALINK:
                case Types.NCHAR:
                case Types.NVARCHAR:
                case Types.REF_CURSOR:
                    logger.debug("Extracting value as text");
                    textValue = rs.getString(1);
                    numberValue = null;
                    break;

                default:
                    logger.warn("Unable to extract value as its neither a number or a text type. SQL Type: {}", metaData.getColumnType(1));
                    textValue = null;
                    numberValue = null;
            }
            hasMore = rs.next();
        } catch (Throwable t) {
            logger.warn("processing query results failed", t);
            this.closeConnection(connection);
            return this.getFailureResponse(String.format("Unable to process query results: %s", t.getMessage()));
        }
        long processing_ts = System.currentTimeMillis();
        logger.info("Used {} ms to process query results", processing_ts - query_ts);
        this.closeConnection(connection);

        long end = System.currentTimeMillis();

        final StringBuilder messageBuffer = new StringBuilder()
                .append("Processed query in ")
                .append(end - start)
                .append(" ms\n\nConnection: ")
                .append(connect_ts - start)
                .append("\nExecution: ")
                .append(query_ts - connect_ts)
                .append(" ms\nProcessing: ")
                .append(processing_ts - query_ts)
                .append("\n");

        if (hasMore) {
            messageBuffer.append("\n Warning: More than 1 record found in query response. The first record was to obtain the value");
        }
        if (numberValue == null && textValue == null) {
            messageBuffer.append("\n Warning: Unable to extract value from query result due to data type that is incompatible with text and number values.");
        }

        Map<String, Object> result = new HashMap<>();
        result.put(Constants.FIELD_SUCCESS, Boolean.TRUE.toString());
        result.put(Constants.FIELD_MESSAGE, messageBuffer.toString());

        if (numberValue != null)
            result.put(Constants.FIELD_NUMBER_VALUE, numberValue);

        if (textValue != null)
            result.put(Constants.FIELD_TEXT_VALUE, textValue);

        return new ExtensionResponse(
                ExtensionResponse.Result.SUCCESS,
                result,
                null,
                null,
                null);


    }

    /**
     * Queries all records from a specified table.
     * Convenience method that generates a SELECT * query for the given table name.
     *
     * @param tableName the name of the table to query
     * @return an ExtensionResponse containing Success flag, Message, and Entities list
     */
    @CatalogRequest(
            id = "localDomainRequest_e2cff3fe-cb65-4aa0-a2a2-bfd93234ad18",
            name = "Query Table",
            description = "Request Description",
            area = "Query",
            type = CatalogRequest.Type.QUERY_SYSTEM)
    @Field.Boolean(name = "Success", required = false, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {})
    @Field(name = "Message", type = "Paragraph", required = false, attributes = {@Attribute(name = "visualWidth", value = "L")}, options = {})
    @Field.Desc(name = "Entities", type = "[ Composite ]", required = false)
    public ExtensionResponse queryTable(
            @Field.Text(name = "Table Name", required = true, attributes = {@Attribute(name = "visualWidth", value = "S")}, options = {}) String tableName) {
        return this.queryForEntities(String.format("SELECT * FROM %s", tableName));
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
     * Validates SQL query to prevent dangerous operations.
     * Only SELECT statements are allowed to prevent SQL injection and data modification.
     *
     * @param sql The SQL query to validate
     * @return true if valid SELECT query, false otherwise
     */
    private boolean isValidQuerySQL(String sql) {
        if (sql == null || sql.trim().isEmpty()) {
            return false;
        }

        String trimmedSql = sql.trim().toUpperCase();

        // Must start with SELECT
        if (!trimmedSql.startsWith("SELECT")) {
            logger.warn("SQL query must start with SELECT. Provided: {}", sql.substring(0, Math.min(50, sql.length())));
            return false;
        }

        // Reject dangerous SQL keywords that could modify data or structure
        String[] dangerousKeywords = {
            "DROP ", "DELETE ", "INSERT ", "UPDATE ", "ALTER ", "CREATE ",
            "TRUNCATE ", "EXEC ", "EXECUTE ", "GRANT ", "REVOKE ",
            "MERGE ", "CALL ", "REPLACE ", "RENAME ", "COMMENT ",
            "LOCK ", "UNLOCK ", "SHUTDOWN ", "KILL "
        };

        for (String keyword : dangerousKeywords) {
            if (trimmedSql.contains(keyword)) {
                logger.warn("SQL query contains dangerous keyword '{}'. Query rejected.", keyword.trim());
                return false;
            }
        }

        // Additional check for SQL injection patterns
        String[] injectionPatterns = {"--", "/*", "*/", ";DROP", ";DELETE", ";INSERT", ";UPDATE", "UNION SELECT"};
        for (String pattern : injectionPatterns) {
            if (trimmedSql.contains(pattern)) {
                logger.warn("SQL query contains potential injection pattern '{}'. Query rejected.", pattern);
                return false;
            }
        }

        return true;
    }

}