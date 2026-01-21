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

package com.krista.extensions.database.jdbc;

import app.krista.extension.executor.Invoker;
import app.krista.extension.impl.anno.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.util.Map;

@Field.File(value = JdbcAttributes.DRIVER_JAR, required = true)
@Field.Text(value = JdbcAttributes.DRIVER_CLASS, required = true)
@Field.Text(value = JdbcAttributes.JDBC_URL, required = true)
@Field.Text(value = JdbcAttributes.USERNAME, required = true)
@Field.Text(value = JdbcAttributes.PASSWORD, isSecured = true, required = true)
@Field.Text(value = JdbcAttributes.CONNECTION_PARAMS, required = false)
@Java(version = Java.Version.JAVA_21)
@Extension(version = "1.0.2", name = "JDBC", description = "Generic JDBC Database Extension")
@StaticResource(path = "docs", file = "docs")
public class JdbcExtension {

    private static final Logger log = LoggerFactory.getLogger(JdbcExtension.class);

    private final Invoker invoker;
    private final JdbcAttributes jdbcAttributes;
    private final JdbcConnectionManager connectionManager;

    @Inject
    public JdbcExtension(Invoker invoker, JdbcAttributes jdbcAttributes, JdbcConnectionManager connectionManager) {
        this.invoker = invoker;
        this.jdbcAttributes = jdbcAttributes;
        this.connectionManager = connectionManager;
        log.info("JdbcExtension initialized");
    }

    /**
     * Provides custom tab configuration for the extension UI.
     * Adds a "Documentation" tab that links to the static documentation resources.
     *
     * @return a map containing tab name to resource path mappings
     */
    @InvokerRequest(InvokerRequest.Type.CUSTOM_TABS)
    public Map<String, String> customTabs() {
        return Map.of("Documentation", "static/docs");
    }

    /**
     * Validates a database connection using the provided connection attributes.
     * This method is invoked when the user tests the connection from the extension configuration UI.
     *
     * @param connectionAttributes a map containing connection parameters such as URL, username, password, and driver path
     * @throws Exception if the connection validation fails due to invalid credentials, unreachable server, or driver issues
     */
    @InvokerRequest(InvokerRequest.Type.VALIDATE_ATTRIBUTES)
    public void validateConnection(Map<String, Object> connectionAttributes) throws Exception {
        log.info("validateConnection with attributes");

        JdbcAttributes localJdbcAttributes = JdbcAttributes.create(invoker, connectionAttributes);

        // Test the connection with provided attributes
        connectionManager.testConnection(localJdbcAttributes);

        log.info("Connection validation successful");
    }

    /**
     * Tests the database connection using the currently configured extension attributes.
     * This method verifies that the extension can successfully connect to the database
     * with the stored configuration.
     *
     * @throws Exception if the connection test fails due to invalid credentials, unreachable server, or driver issues
     */
    @InvokerRequest(InvokerRequest.Type.TEST_CONNECTION)
    public void testConnection() throws Exception {
        log.info("Testing JDBC connection");

        connectionManager.testConnection(jdbcAttributes);

        log.info("Connection test successful");
    }

    /**
     * Handles updates to the extension's configuration attributes.
     * Updates the internal JdbcAttributes instance and clears any cached connections
     * to ensure subsequent operations use the new configuration.
     *
     * @param oldAttributes the previous attribute values before the update
     * @param newAttributes the new attribute values after the update
     */
    @InvokerRequest(InvokerRequest.Type.INVOKER_UPDATED)
    public void attributesUpdated(Map<String, Object> oldAttributes, Map<String, Object> newAttributes) {
        log.info("Attributes updated");
        jdbcAttributes.update(newAttributes);

        // Clear any cached connections when attributes change
        connectionManager.clearCache();
    }

    /**
     * Lifecycle hook invoked when the extension is loaded.
     * Performs any necessary initialization when the extension becomes active.
     */
    @InvokerRequest(InvokerRequest.Type.INVOKER_LOADED)
    public void onInvokerLoad() {
        log.info("JDBC Extension loaded");
    }

    /**
     * Lifecycle hook invoked when the extension is unloaded.
     * Performs cleanup of resources including closing database connections
     * and releasing any cached drivers or class loaders.
     */
    @InvokerRequest(InvokerRequest.Type.INVOKER_UNLOADED)
    public void onInvokerUnload() {
        log.info("JDBC Extension unloaded");

        // Clean up any resources
        connectionManager.cleanup();
    }
}