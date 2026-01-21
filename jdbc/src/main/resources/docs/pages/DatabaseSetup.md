# Database Setup Guide

## Overview

This guide provides specific setup instructions for popular database systems, including where to download JDBC drivers,
driver class names, and JDBC URL formats.

## Prerequisites

- Access to your database server
- Database credentials (username and password)
- Network connectivity to the database server
- Appropriate permissions to connect to the database

## Supported Databases

### MySQL / MariaDB

#### Driver Information

| Property              | Value                                        |
|-----------------------|----------------------------------------------|
| **Driver Class**      | `com.mysql.cj.jdbc.Driver`                   |
| **Download URL**      | https://dev.mysql.com/downloads/connector/j/ |
| **Maven Coordinates** | `mysql:mysql-connector-java:8.0.33`          |

#### JDBC URL Format

```
jdbc:mysql://hostname:port/database_name
```

**Example**:

```
jdbc:mysql://localhost:3306/mydb
```

#### Common Connection Parameters

```
useSSL="true",serverTimezone="UTC",allowPublicKeyRetrieval="true"
```

---

### PostgreSQL

#### Driver Information

| Property              | Value                                 |
|-----------------------|---------------------------------------|
| **Driver Class**      | `org.postgresql.Driver`               |
| **Download URL**      | https://jdbc.postgresql.org/download/ |
| **Maven Coordinates** | `org.postgresql:postgresql:42.6.0`    |

#### JDBC URL Format

```
jdbc:postgresql://hostname:port/database_name
```

**Example**:

```
jdbc:postgresql://localhost:5432/mydb
```

#### Common Connection Parameters

```
ssl="true",sslmode="require",connectTimeout="10"
```

---

### Microsoft SQL Server

#### Driver Information

| Property              | Value                                                                                            |
|-----------------------|--------------------------------------------------------------------------------------------------|
| **Driver Class**      | `com.microsoft.sqlserver.jdbc.SQLServerDriver`                                                   |
| **Download URL**      | https://learn.microsoft.com/en-us/sql/connect/jdbc/download-microsoft-jdbc-driver-for-sql-server |
| **Maven Coordinates** | `com.microsoft.sqlserver:mssql-jdbc:12.4.0.jre11`                                                |

#### JDBC URL Format

```
jdbc:sqlserver://hostname:port;databaseName=database_name
```

**Example**:

```
jdbc:sqlserver://localhost:1433;databaseName=mydb
```

#### Common Connection Parameters

```
loginTimeout="30",encrypt="true",trustServerCertificate="true"
```

> **📝 Note**: For SQL Server, some parameters are included in the JDBC URL (like `encrypt` and
`trustServerCertificate`), while others can be added as connection parameters.

---

### Oracle Database

#### Driver Information

| Property              | Value                                                                   |
|-----------------------|-------------------------------------------------------------------------|
| **Driver Class**      | `oracle.jdbc.driver.OracleDriver` or `oracle.jdbc.OracleDriver`         |
| **Download URL**      | https://www.oracle.com/database/technologies/appdev/jdbc-downloads.html |
| **Maven Coordinates** | `com.oracle.database.jdbc:ojdbc8:21.9.0.0`                              |

#### JDBC URL Format

**Thin Driver (Recommended)**:

```
jdbc:oracle:thin:@hostname:port:SID
```

**Service Name Format**:

```
jdbc:oracle:thin:@//hostname:port/service_name
```

**Example**:

```
jdbc:oracle:thin:@localhost:1521:ORCL
```

#### Common Connection Parameters

```
oracle.net.CONNECT_TIMEOUT="10000",oracle.jdbc.ReadTimeout="60000"
```

---

### IBM DB2

#### Driver Information

| Property              | Value                                                                    |
|-----------------------|--------------------------------------------------------------------------|
| **Driver Class**      | `com.ibm.db2.jcc.DB2Driver`                                              |
| **Download URL**      | https://www.ibm.com/support/pages/db2-jdbc-driver-versions-and-downloads |
| **Maven Coordinates** | `com.ibm.db2:jcc:11.5.8.0`                                               |

#### JDBC URL Format

```
jdbc:db2://hostname:port/database_name
```

**Example**:

```
jdbc:db2://localhost:50000/mydb
```

---

### SQLite

#### Driver Information

| Property              | Value                                 |
|-----------------------|---------------------------------------|
| **Driver Class**      | `org.sqlite.JDBC`                     |
| **Download URL**      | https://github.com/xerial/sqlite-jdbc |
| **Maven Coordinates** | `org.xerial:sqlite-jdbc:3.42.0.0`     |

#### JDBC URL Format

```
jdbc:sqlite:path/to/database.db
```

**Example**:

```
jdbc:sqlite:/data/mydb.db
```

> **📝 Note**: SQLite is a file-based database and doesn't require a username or password.

---

### H2 Database

#### Driver Information

| Property              | Value                                         |
|-----------------------|-----------------------------------------------|
| **Driver Class**      | `org.h2.Driver`                               |
| **Download URL**      | https://www.h2database.com/html/download.html |
| **Maven Coordinates** | `com.h2database:h2:2.2.220`                   |

#### JDBC URL Format

**Embedded Mode**:

```
jdbc:h2:~/database_name
```

**Server Mode**:

```
jdbc:h2:tcp://hostname:port/database_name
```

**Example**:

```
jdbc:h2:~/mydb
```

---

## Step-by-Step Setup Instructions

### Step 1: Download the JDBC Driver

1. Visit the download URL for your database type (see tables above)
2. Download the appropriate JDBC driver JAR file
3. Choose the version compatible with your database server version
4. Save the JAR file to your local system

> **💡 Tip**: For Maven users, you can download the JAR from Maven Central using the coordinates provided.

### Step 2: Identify Connection Details

Gather the following information from your database administrator:

- **Hostname**: The server address (e.g., `localhost`, `192.168.1.100`, `db.example.com`)
- **Port**: The database port number (varies by database type)
- **Database Name**: The name of the database to connect to
- **Username**: Your database username
- **Password**: Your database password

### Step 3: Construct the JDBC URL

Use the URL format for your database type and replace the placeholders:

- `hostname` → Your database server address
- `port` → Your database port number
- `database_name` → Your database name
- `SID` or `service_name` → For Oracle databases

### Step 4: Configure the Extension

1. Navigate to the extension configuration page
2. Upload the JDBC driver JAR file
3. Enter the driver class name from the table above
4. Enter your constructed JDBC URL
5. Enter your database username and password
6. (Optional) Add connection parameters

### Step 5: Test the Connection

1. Click the **Test Connection** button
2. Verify the connection is successful
3. If the test fails, review the error message and check your configuration

## Verification

After configuration, verify the setup by:

1. Testing the connection using the **Test Connection** button
2. Executing a simple query using the [Query For Single Value](/pages/QueryForSingleValue.md) catalog request
3. Checking the extension logs for any errors or warnings

## Common Connection Parameters

### Timeout Parameters

| Parameter        | Description                                | Recommended Value |
|------------------|--------------------------------------------|-------------------|
| `loginTimeout`   | Connection establishment timeout (seconds) | `"30"`            |
| `socketTimeout`  | Socket read timeout (milliseconds)         | `"60000"`         |
| `queryTimeout`   | Query execution timeout (seconds)          | `"300"`           |
| `connectTimeout` | TCP connection timeout (milliseconds)      | `"10000"`         |

### Security Parameters

| Parameter                | Description                               | Example Value |
|--------------------------|-------------------------------------------|---------------|
| `ssl` or `useSSL`        | Enable SSL/TLS encryption                 | `"true"`      |
| `encrypt`                | Enable connection encryption (SQL Server) | `"true"`      |
| `trustServerCertificate` | Trust server certificate (SQL Server)     | `"true"`      |
| `sslmode`                | SSL mode (PostgreSQL)                     | `"require"`   |

## Troubleshooting

### Issue: Driver Not Found

**Symptoms**: Error message "Driver class not found" or "ClassNotFoundException"

**Solutions**:

1. Verify the driver class name is correct for your database type
2. Ensure the JAR file is uploaded correctly
3. Check if the JAR file is corrupted (try re-downloading)
4. Verify the JAR file contains the driver class

### Issue: Connection Refused

**Symptoms**: Error message "Connection refused" or "Unable to connect"

**Solutions**:

1. Verify the hostname and port are correct
2. Check if the database server is running
3. Ensure the database is accepting connections
4. Check firewall rules and network security groups
5. Verify network connectivity using ping or telnet

### Issue: Authentication Failed

**Symptoms**: Error message "Access denied" or "Invalid credentials"

**Solutions**:

1. Verify the username and password are correct
2. Check if the user has permission to connect to the database
3. Ensure the user account is not locked or expired
4. Verify the database allows connections from your IP address

### Issue: Database Not Found

**Symptoms**: Error message "Unknown database" or "Database does not exist"

**Solutions**:

1. Verify the database name is correct (case-sensitive on some systems)
2. Check if the database exists on the server
3. Ensure you have permission to access the database
4. For Oracle, verify the SID or service name is correct

## Next Steps

Once your database is configured:

1. Review the [Extension Configuration](/pages/ExtensionConfiguration.md) guide for additional settings
2. Explore the [Query Operations](/pages/QueryForEntities.md) to retrieve data
3. Learn about [Data Loading](/pages/LoadExcelSheetIntoTable.md) to import Excel data

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Complete configuration guide
- [Query For Entities](/pages/QueryForEntities.md) - Execute your first query
- [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) - Load data into your database

