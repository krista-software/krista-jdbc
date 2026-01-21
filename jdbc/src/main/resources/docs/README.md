# Generic JDBC Extension

## Overview

The Generic JDBC Extension enables seamless connectivity to any JDBC-compatible database system. By uploading the appropriate JDBC driver and providing connection details, you can execute queries, load data from Excel files, and perform database operations directly within your Krista workflows.

## Key Features

✅ **Universal Database Connectivity** - Connect to any JDBC-compatible database (MySQL, PostgreSQL, SQL Server, Oracle, etc.)  
✅ **Dynamic Driver Loading** - Upload and use any JDBC driver JAR file  
✅ **Excel Data Loading** - Import Excel data directly into database tables with flexible column mapping  
✅ **Query Execution** - Execute SQL queries and retrieve results in various formats  
✅ **Batch Operations** - Efficient bulk data loading with configurable batch sizes  
✅ **Async Processing** - Load large Excel files asynchronously with event-based completion notifications  
✅ **Connection Pooling** - Optimized connection management for better performance  
✅ **Comprehensive Error Handling** - Detailed error messages and validation

## Quick Start Guide

### 1. Configure the Extension

1. Navigate to the extension configuration page
2. Upload your JDBC driver JAR file
3. Enter the driver class name (e.g., `com.mysql.cj.jdbc.Driver`)
4. Provide the JDBC URL (e.g., `jdbc:mysql://localhost:3306/mydb`)
5. Enter database credentials (username and password)
6. (Optional) Add connection parameters for timeouts and other settings

### 2. Test the Connection

Use the "Test Connection" button to verify your configuration before using the extension in workflows.

### 3. Start Using Catalog Requests

Once configured, you can use any of the available catalog requests in your workflows to query data, load Excel files, or perform database operations.

## Documentation Structure

### Getting Started

- **[Extension Configuration](pages/ExtensionConfiguration.md)** - Complete guide to configuring the JDBC extension
- **[Database Setup](pages/DatabaseSetup.md)** - How to obtain and configure JDBC drivers for different databases

### Query Operations

Execute SQL queries and retrieve data in various formats:

- **[Query For Entities](pages/QueryForEntities.md)** - Retrieve multiple records as composite entities
- **[Query For List Of Text](pages/QueryForListOfText.md)** - Get a single column as a list of text values
- **[Query For Single Value](pages/QueryForSingleValue.md)** - Execute a query that returns a single value
- **[Query Table](pages/QueryTable.md)** - Retrieve all records from a specific table

### Data Loading Operations

Load data from Excel files into database tables:

- **[Load Excel Sheet Into Table](pages/LoadExcelSheetIntoTable.md)** - Synchronously load Excel data into a database table
- **[Load Excel Sheet Into Table Async](pages/LoadExcelSheetIntoTableAsync.md)** - Asynchronously load Excel data for large files
- **[When Load Excel Sheet Completes](pages/WhenLoadExcelSheetCompletes.md)** - Wait for async load completion event

### Delete Operations

Remove data from database tables:

- **[Delete All](pages/DeleteAll.md)** - Delete all records from a table
- **[Execute Delete](pages/ExecuteDelete.md)** - Execute a custom DELETE SQL statement

## Supported Databases

The Generic JDBC Extension supports any database with a JDBC driver, including:

- **MySQL** / MariaDB
- **PostgreSQL**
- **Microsoft SQL Server**
- **Oracle Database**
- **IBM DB2**
- **SQLite**
- **H2 Database**
- **Apache Derby**
- And many more...

## Support & Resources

- **Extension Version**: 1.0.2
- **Java Version**: Java 21
- **JDBC API**: 4.2+
- **Excel Support**: .xlsx, .xls, .xlsm formats

## Common Use Cases

### 1. Data Integration
Load data from Excel spreadsheets into your database for processing and analysis.

### 2. Reporting
Execute queries to retrieve data for reports and dashboards.

### 3. Data Migration
Transfer data between different database systems using query and load operations.

### 4. Batch Processing
Process large datasets efficiently using async loading and batch operations.

## Best Practices

1. **Test Connections First** - Always test your database connection before deploying workflows
2. **Use Connection Pooling** - Enable connection pooling for better performance
3. **Optimize Batch Sizes** - Adjust batch sizes based on your data volume and database capabilities
4. **Handle Errors Gracefully** - Implement proper error handling in your workflows
5. **Secure Credentials** - Use secure password storage and avoid hardcoding credentials

## Getting Help

For additional support or questions about the Generic JDBC Extension:

- Review the detailed documentation for each catalog request
- Check the troubleshooting sections in configuration guides
- Contact your Krista administrator for assistance

---

**Ready to get started?** Begin with the [Extension Configuration](pages/ExtensionConfiguration.md) guide.

