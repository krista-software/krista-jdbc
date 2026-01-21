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
import app.krista.extension.util.InvokerAttributes;
import app.krista.model.base.File;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import org.apache.commons.lang3.StringUtils;
import org.jvnet.hk2.annotations.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.inject.Inject;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;

@Service
public class JdbcAttributes {
    private static final Logger log = LoggerFactory.getLogger(JdbcAttributes.class);
    private static final Gson gson = new Gson();

    // Attribute name constants
    public static final String DRIVER_JAR = "driverJar";
    public static final String DRIVER_CLASS = "driverClass";
    public static final String JDBC_URL = "jdbcUrl";
    public static final String USERNAME = "username";
    public static final String PASSWORD = "password";
    public static final String CONNECTION_PARAMS = "connectionParams";

    // Attribute fields
    private File driverJar;
    private String driverClass;
    private String jdbcUrl;
    private String username;
    private String password;
    private String connectionParams;

    @Inject
    public JdbcAttributes(Invoker invoker) {
        this(invoker.getAttributes());
    }

    public JdbcAttributes(Map<String, Object> attributes) {
        if (attributes != null && !attributes.isEmpty()) {
            this.driverJar = extractFileFromAttributes(attributes, DRIVER_JAR);
            this.driverClass = InvokerAttributes.getStringOrNull(attributes, DRIVER_CLASS);
            this.jdbcUrl = InvokerAttributes.getStringOrNull(attributes, JDBC_URL);
            this.username = InvokerAttributes.getStringOrNull(attributes, USERNAME);
            this.password = InvokerAttributes.getStringOrNull(attributes, PASSWORD);
            this.connectionParams = InvokerAttributes.getStringOrNull(attributes, CONNECTION_PARAMS);
        }
    }

    public JdbcAttributes(String url, Map<String, Object> attributes) {
    }

    public static JdbcAttributes create(Invoker invoker, Map<String, Object> attributes) {
        log.info("Creating JdbcAttributes from provided attributes");
        return new JdbcAttributes(attributes);
    }

    public void update(Map<String, Object> newAttributes) {
        log.info("Updating JDBC attributes");
        this.driverJar = extractFileFromAttributes(newAttributes, DRIVER_JAR);
        this.driverClass = InvokerAttributes.getStringOrNull(newAttributes, DRIVER_CLASS);
        this.jdbcUrl = InvokerAttributes.getStringOrNull(newAttributes, JDBC_URL);
        this.username = InvokerAttributes.getStringOrNull(newAttributes, USERNAME);
        this.password = InvokerAttributes.getStringOrNull(newAttributes, PASSWORD);
        this.connectionParams = InvokerAttributes.getStringOrNull(newAttributes, CONNECTION_PARAMS);
    }

    /**
     * Extract File object from attributes map
     * ZIP extraction is now handled in JdbcConnectionManager
     */
    private File extractFileFromAttributes(Map<String, Object> attributes, String attributeName) {
        try {
            Object fileObj = attributes.get(attributeName);
            if (fileObj != null) {
                Type fileType = TypeToken.get(File.class).getType();
                File file = gson.fromJson(gson.toJson(fileObj), fileType);

                if (file != null) {
                    log.info("Extracted file from attributes: {} ({})",
                            file.getFileName(),
                            file.getFileName().toLowerCase().endsWith(".zip") ? "ZIP file" : "JAR file");
                }

                return file;
            }
        } catch (Exception e) {
            log.warn("Failed to extract file from attributes for key: {}", attributeName, e);
        }
        return null;
    }


    /**
     * Parse connection parameters from string format "key=\"value\",key=\"value\""
     */
    public Map<String, String> parseConnectionParams() {
        Map<String, String> params = new HashMap<>();

        // Use cleaned connection parameters to avoid malformed timeout values
        String paramsToUse = getCleanedConnectionParams();

        if (StringUtils.isNotBlank(paramsToUse)) {
            log.debug("Parsing connection parameters: {}", paramsToUse);
            try {
                String[] pairs = paramsToUse.split(",");
                for (String pair : pairs) {
                    String[] keyValue = pair.split("=", 2);
                    if (keyValue.length == 2) {
                        String key = keyValue[0].trim();
                        String value = keyValue[1].trim();
                        // Remove quotes if present
                        if (value.startsWith("\"") && value.endsWith("\"")) {
                            value = value.substring(1, value.length() - 1);
                        }

                        // Validate timeout parameters to prevent malformed values
                        if (isTimeoutParameter(key)) {
                            if (!isValidTimeoutValue(value)) {
                                log.warn("Invalid timeout value for parameter '{}': '{}'. Skipping.", key, value);
                                continue;
                            }
                        }

                        params.put(key, value);
                        log.debug("Added connection parameter: {} = {}", key,
                                key.toLowerCase().contains("password") ? "***" : value);
                    }
                }
            } catch (Exception e) {
                log.warn("Failed to parse connection parameters: {}", paramsToUse, e);
            }
        }
        log.debug("Parsed {} connection parameters", params.size());
        return params;
    }

    /**
     * Check if a parameter is a timeout-related parameter
     */
    private boolean isTimeoutParameter(String key) {
        String lowerKey = key.toLowerCase();
        return lowerKey.contains("timeout") || lowerKey.equals("logintimeout") ||
                lowerKey.equals("sockettimeout") || lowerKey.equals("querytimeout");
    }

    /**
     * Validate that a timeout value is a valid integer
     */
    private boolean isValidTimeoutValue(String value) {
        try {
            // Check for semicolons which indicate malformed timeout parameters
            if (value.contains(";")) {
                log.error("Timeout value contains semicolons (malformed): {}", value);
                return false;
            }

            int timeoutValue = Integer.parseInt(value);
            return timeoutValue >= 0; // Timeout values should be non-negative
        } catch (NumberFormatException e) {
            log.error("Timeout value is not a valid number: {}", value);
            return false;
        }
    }

    /**
     * Clean connection parameters to remove any malformed timeout values
     */
    public String getCleanedConnectionParams() {
        if (StringUtils.isBlank(connectionParams)) {
            return connectionParams;
        }

        // Check if connection params contain malformed timeout values
        if (connectionParams.contains("timeout") && connectionParams.contains(";")) {
            log.warn("Connection parameters contain potentially malformed timeout values: {}", connectionParams);

            // Try to clean up the parameters
            StringBuilder cleaned = new StringBuilder();
            String[] pairs = connectionParams.split(",");
            boolean first = true;

            for (String pair : pairs) {
                String[] keyValue = pair.split("=", 2);
                if (keyValue.length == 2) {
                    String key = keyValue[0].trim();
                    String value = keyValue[1].trim();

                    // Remove quotes if present
                    if (value.startsWith("\"") && value.endsWith("\"")) {
                        value = value.substring(1, value.length() - 1);
                    }

                    // Skip malformed timeout parameters
                    if (isTimeoutParameter(key) && !isValidTimeoutValue(value)) {
                        log.warn("Skipping malformed timeout parameter: {} = {}", key, value);
                        continue;
                    }

                    if (!first) {
                        cleaned.append(",");
                    }
                    cleaned.append(key).append("=\"").append(value).append("\"");
                    first = false;
                }
            }

            String cleanedParams = cleaned.toString();
            log.info("Cleaned connection parameters: {} -> {}", connectionParams, cleanedParams);
            return cleanedParams;
        }

        return connectionParams;
    }

    /**
     * Get masked JDBC URL for logging (hide sensitive information)
     */
    public String getMaskedJdbcUrl() {
        if (StringUtils.isBlank(jdbcUrl)) {
            return null;
        }
        // Mask password in URL if present
        return jdbcUrl.replaceAll("password=[^&;]*", "password=***");
    }

    // Getters and Setters
    public File getDriverJar() {
        return driverJar;
    }

    public void setDriverJar(File driverJar) {
        this.driverJar = driverJar;
    }

    public String getDriverClass() {
        return driverClass;
    }

    public void setDriverClass(String driverClass) {
        this.driverClass = driverClass;
    }

    public String getJdbcUrl() {
        return jdbcUrl;
    }

    public void setJdbcUrl(String jdbcUrl) {
        this.jdbcUrl = jdbcUrl;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getConnectionParams() {
        return connectionParams;
    }

    public void setConnectionParams(String connectionParams) {
        this.connectionParams = connectionParams;
    }

    /**
     * Validate that all required attributes are present
     */
    public boolean isValid() {
        return driverJar != null &&
                StringUtils.isNotBlank(driverClass) &&
                StringUtils.isNotBlank(jdbcUrl) &&
                StringUtils.isNotBlank(username) &&
                StringUtils.isNotBlank(password);
    }

    /**
     * Get validation error message if attributes are invalid
     */
    public String getValidationError() {
        if (driverJar == null) {
            return "JDBC Driver JAR file is required. Please upload the appropriate JDBC driver for your database type.";
        }
        if (StringUtils.isBlank(driverClass)) {
            return "JDBC Driver Class Name is required. Please enter the fully qualified driver class name (e.g., com.mysql.cj.jdbc.Driver for MySQL).";
        }
        if (StringUtils.isBlank(jdbcUrl)) {
            return "JDBC URL is required. Please enter the database connection URL in the format: jdbc:database://hostname:port/database_name";
        }
        if (StringUtils.isBlank(username)) {
            return "Database username is required. Please enter the username for database authentication.";
        }
        if (StringUtils.isBlank(password)) {
            return "Database password is required. Please enter the password for database authentication.";
        }
        return null;
    }

    @Override
    public String toString() {
        return "JdbcAttributes{" +
                "driverJar=" + (driverJar != null ? driverJar.getFileName() : "null") +
                ", driverClass='" + driverClass + '\'' +
                ", jdbcUrl='" + getMaskedJdbcUrl() + '\'' +
                ", username='" + username + '\'' +
                ", password='***'" +
                ", connectionParams='" + connectionParams + '\'' +
                '}';
    }
}
