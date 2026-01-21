# Jdbc Extension for Krista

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



## License

This project is licensed under the **GNU General Public License v3.0**.

```
Jdbc Extension for Krista
Copyright (C) 2025 Krista Software

This program is free software: you can redistribute it and/or modify
it under the terms of the GNU General Public License as published by
the Free Software Foundation, either version 3 of the License, or
(at your option) any later version.

This program is distributed in the hope that it will be useful,
but WITHOUT ANY WARRANTY; without even the implied warranty of
MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
GNU General Public License for more details.

You should have received a copy of the GNU General Public License
along with this program.  If not, see <https://www.gnu.org/licenses/>.
```

For the full license text, see the [LICENSE](LICENSE) file or visit https://www.gnu.org/licenses/gpl-3.0.html.
