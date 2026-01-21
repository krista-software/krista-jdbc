# Release Notes - Generic JDBC Extension

## Overview

This document provides version history, bug fixes, new features, and known issues for the Generic JDBC Extension.

The Generic JDBC Extension enables Krista to connect to any database that provides a JDBC driver, allowing users to query, load, and delete data from various database systems.

---

## Version 1.0.2

**Release Date**: November 2025

### Version Information

| Component                  | Version          |
|----------------------------|------------------|
| Extension Version          | 1.0.2            |
| Extension Name             | Generic JDBC     |
| Ecosystem                  | Essentials       |
| Domain                     | Data Storage     |
| Developer                  | Vrushali Gaikwad |
| Krista Service APIs (Java) | 1.0.115          |
| Global Catalog Version     | GC-2025.11.5     |
| Java Version               | 21               |

### What's New

#### Core Features
- **Dynamic JDBC Driver Loading**: Upload and use any JDBC driver JAR file without redeploying the extension
- **Connection Pooling**: Production-grade connection pooling using HikariCP for optimal performance and reliability
- **Query Operations**: Execute SQL queries and retrieve results as Krista entities, text lists, or number lists
- **Bulk Data Loading**: High-performance Excel data loading with support for both XLS and XLSX formats
- **Delete Operations**: Execute DELETE statements with transaction support
- **Streaming Support**: Memory-efficient streaming for large Excel files

#### Catalog Requests

**Query Area**
- `Query for Entities` - Execute SQL queries and return results as Krista entities with automatic type conversion
- `Query for List of Text` - Execute queries returning a single text column as a list
- `Query for List of Numbers` - Execute queries returning a single numeric column as a list

**Load Area**
- `Get Mapping for Testing` - Retrieve column mapping configuration for validation
- `Load Excel Sheet into Table` - Synchronously load Excel data into database tables with column mapping
- `Load Excel Sheet into Table Async` - Asynchronously load Excel data for large files

**Delete Area**
- `Delete All` - Delete all records from a specified table
- `Execute Delete` - Execute custom DELETE SQL statements

#### Technical Capabilities
- **Type Conversion**: Automatic conversion between 30+ JDBC types and Krista types
- **Error Handling**: Comprehensive error messages with connection diagnostics
- **Security**: Password masking in logs and secure credential handling
- **Performance Monitoring**: Built-in timing metrics for connection, execution, and processing phases
- **Transaction Management**: Manual transaction control with commit/rollback support

### Resolved Bugs

- Fixed incorrect release.properties values (was using SharePoint metadata)
- Fixed JAR naming to use extension name from annotations
- Removed dependency on missing cs-ksdk-utils project
- Added proper Jakarta Persistence and Hibernate dependencies

### Known Issues

#### Security
⚠️ **CRITICAL**: SQL injection vulnerabilities exist in the following areas:
- `Delete All` operation does not validate table names
- Custom SQL queries are not parameterized
- **Mitigation**: Only grant extension access to trusted users until security fixes are implemented

#### Functionality
- TODO: Skip parameter not implemented for streaming XLSX files (LoadArea.java:161)
- TODO: Failed records tracking incomplete (LoadArea.java:172)

#### Database Support
- Bulk copy operations are optimized for SQL Server only
- Other databases will use standard JDBC batch inserts (slower performance)

#### Test Coverage
- Limited test coverage (~27%) - critical components lack comprehensive tests
- No integration tests with real databases
- No security tests for SQL injection prevention

### Breaking Changes

- JAR file name changed from `jdbc-extension-1.0.1.jar` to `GenericJDBC-1.0.1.jar`
- Extension name changed from "Share Point" to "Generic JDBC"
- Domain name changed from "Cloud Files" to "Data Storage"

### Dependencies

| Dependency                    | Version  | Purpose                          |
|-------------------------------|----------|----------------------------------|
| Krista Extension SDK          | 1.0.115  | Core extension framework         |
| HikariCP                      | 5.0.1    | Connection pooling               |
| Apache POI                    | 5.2.3    | Excel file processing            |
| Jakarta Persistence API       | 3.1.0    | JPA annotations                  |
| Hibernate Core                | 6.2.7    | ORM support                      |
| Jersey Client                 | 3.1.3    | HTTP client for file operations  |
| SLF4J                         | 2.0.9    | Logging facade                   |

### Configuration

#### Required Attributes
- **JDBC URL**: Database connection URL (e.g., `jdbc:mysql://localhost:3306/mydb`)
- **Username**: Database username
- **Password**: Database password
- **Driver Class**: JDBC driver class name (e.g., `com.mysql.cj.jdbc.Driver`)
- **Driver JAR**: JDBC driver JAR file (upload via file field)

#### Optional Connection Parameters
- **Connection Timeout**: Maximum time to wait for connection (default: 30 seconds)
- **Query Timeout**: Maximum time to wait for query execution (default: 60 seconds)

### Performance Characteristics

- **Connection Pool**: 2-10 connections per configuration
- **Bulk Load**: 100-200x faster than row-by-row inserts (SQL Server only)
- **Batch Size**: 2000 records per batch for bulk operations
- **Memory**: Streaming mode for files to minimize memory usage

### Upgrade Notes

If upgrading from a previous version or migrating from SharePoint extension:
1. Update any automation scripts that reference the old JAR name
2. Verify JDBC driver compatibility with your database version
3. Test connection pooling behavior with your workload
4. Review security implications of SQL injection vulnerabilities

### Support

For issues, questions, or feature requests, please contact the development team.

## Note

**Security Advisory**: This version contains known SQL injection vulnerabilities. A comprehensive security review has been completed (see REVIEW.md). Security fixes are planned for version 1.0.2.

**Recommended Actions Before Production Use**:
1. Restrict extension access to trusted administrators only
2. Implement database-level access controls
3. Monitor SQL execution logs for suspicious activity
4. Plan upgrade to version 1.0.2 when security fixes are released
