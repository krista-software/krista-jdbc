# Extension Configuration

## Overview

The Generic JDBC Extension requires configuration of database connection parameters to establish connectivity with your
JDBC-compatible database. This guide walks you through all configuration parameters and setup steps.

## Configuration Parameters

| Parameter             | Type           | Required | Description                                   | Example                                   |
|-----------------------|----------------|----------|-----------------------------------------------|-------------------------------------------|
| JDBC Driver JAR       | File           | Yes      | The JDBC driver JAR file for your database    | `mysql-connector-java-8.0.33.jar`         |
| Driver Class Name     | Text           | Yes      | Fully qualified class name of the JDBC driver | `com.mysql.cj.jdbc.Driver`                |
| JDBC URL              | Text           | Yes      | Database connection URL                       | `jdbc:mysql://localhost:3306/mydb`        |
| Username              | Text           | Yes      | Database username                             | `dbuser`                                  |
| Password              | Text (Secured) | Yes      | Database password                             | `********`                                |
| Connection Parameters | Text           | No       | Additional connection parameters              | `loginTimeout="30",socketTimeout="60000"` |

## Step-by-Step Setup

### Step 1: Obtain the JDBC Driver

1. Identify your database type (MySQL, PostgreSQL, SQL Server, etc.)
2. Download the appropriate JDBC driver JAR file from the database vendor's website
3. Save the JAR file to your local system

> ** Note**: See the [Database Setup](/pages/DatabaseSetup.md) guide for specific driver download links and class names for
> popular databases.

### Step 2: Upload the JDBC Driver

1. Navigate to the extension configuration page in Krista
2. Click on the **JDBC Driver JAR** file upload field
3. Select your downloaded JDBC driver JAR file
4. Wait for the upload to complete

> ** Warning**: The driver JAR file can also be uploaded as a ZIP file. The extension will automatically extract the
> JAR from the ZIP archive.

### Step 3: Enter Driver Class Name

1. Enter the fully qualified class name of your JDBC driver in the **Driver Class Name** field
2. Common driver class names:
    - MySQL: `com.mysql.cj.jdbc.Driver`
    - PostgreSQL: `org.postgresql.Driver`
    - SQL Server: `com.microsoft.sqlserver.jdbc.SQLServerDriver`
    - Oracle: `oracle.jdbc.driver.OracleDriver`

> **💡 Tip**: The driver class name is usually documented in the JDBC driver's documentation or README file.

### Step 4: Configure JDBC URL

1. Enter the database connection URL in the **JDBC URL** field
2. The URL format varies by database type:

**MySQL**:

```
jdbc:mysql://hostname:port/database_name
```

**PostgreSQL**:

```
jdbc:postgresql://hostname:port/database_name
```

**SQL Server**:

```
jdbc:sqlserver://hostname:port;databaseName=database_name
```

**Oracle**:

```
jdbc:oracle:thin:@hostname:port:SID
```

> ** Note**: Replace `hostname`, `port`, `database_name`, and `SID` with your actual database details.

### Step 5: Enter Database Credentials

1. Enter your database username in the **Username** field
2. Enter your database password in the **Password** field

> ** Security**: The password field is secured and encrypted. Passwords are never stored in plain text.

### Step 6: Add Connection Parameters (Optional)

You can add optional connection parameters to fine-tune the database connection behavior.

**Format**:

```
key="value",key="value",key="value"
```

**Common Parameters**:

| Parameter        | Description                            | Example Value |
|------------------|----------------------------------------|---------------|
| `loginTimeout`   | Connection timeout in seconds          | `"30"`        |
| `socketTimeout`  | Socket read timeout in milliseconds    | `"60000"`     |
| `queryTimeout`   | Query execution timeout in seconds     | `"300"`       |
| `connectTimeout` | TCP connection timeout in milliseconds | `"10000"`     |

**Example**:

```
loginTimeout="30",socketTimeout="60000",queryTimeout="300"
```

> ** Warning**: Ensure the format is correct with quotes around values and commas between parameters.

### Step 7: Test the Connection

1. Click the **Test Connection** button
2. Wait for the connection test to complete
3. Verify that the connection is successful

> ** Success**: If the test passes, you'll see a success message. If it fails, check the error message and verify your
> configuration.

## Connection Pooling

The extension automatically manages connection pooling for optimal performance:

- **Pool Size**: Dynamically managed based on usage
- **Connection Reuse**: Connections are reused across requests
- **Timeout Handling**: Idle connections are automatically closed
- **Cache Clearing**: Connection pool is cleared when configuration changes

## Security Considerations

### 1. Secure Password Storage

- Passwords are encrypted and stored securely
- Never hardcode passwords in workflows
- Use the extension's secure password field

### 2. Network Security

- Use encrypted connections when possible (e.g., SSL/TLS)
- Restrict database access to trusted networks
- Use firewall rules to limit database access

### 3. Least Privilege Principle

- Create database users with minimum required permissions
- Avoid using admin or root accounts
- Grant only necessary table and operation permissions

### 4. Connection Parameters

- Set appropriate timeout values to prevent hanging connections
- Use connection pooling to limit concurrent connections
- Monitor connection usage and adjust parameters as needed

## Troubleshooting

### Common Error Messages and Solutions

#### "Unable to load the JDBC driver"

**Error Message**: *"Unable to load the JDBC driver. Please verify the driver JAR file is correct and the driver class
name matches your database type. See the Database Setup guide for help."*

**Cause**: The JDBC driver JAR file doesn't contain the specified driver class, or the driver class name is incorrect.

**Solution**:

1. Verify the driver class name matches your database type (e.g., `com.mysql.cj.jdbc.Driver` for MySQL)
2. Check the JDBC driver documentation for the correct class name
3. Ensure the uploaded JAR file is the correct driver for your database
4. Try re-downloading and re-uploading the driver JAR
5. Refer to the [Database Setup](/pages/DatabaseSetup.md) guide for database-specific driver information

#### "Cannot connect to the database server"

**Error Message**: *"Cannot connect to the database server. Please verify: 1. The database server is running, 2. The
hostname and port in the JDBC URL are correct, 3. Network connectivity is available, 4. Firewall rules allow the
connection"*

**Cause**: The database server is not reachable or is taking too long to respond.

**Solution**:

1. Verify the hostname and port in the JDBC URL are correct
2. Check network connectivity to the database server (try ping or telnet)
3. Ensure the database server is running and accepting connections
4. Check firewall rules and network security groups
5. Increase the `loginTimeout` connection parameter if needed
6. Verify VPN connection if accessing a remote database

#### "Database authentication failed"

**Error Message**: *"Database authentication failed. Please verify: 1. The username is correct, 2. The password is
correct, 3. The user has permission to access this database"*

**Cause**: Invalid username, password, or insufficient permissions.

**Solution**:

1. Verify the username and password are correct (check for typos)
2. Check if the database user account is active and not locked
3. Ensure the user has permission to connect to the specified database
4. Verify the user has the necessary privileges (SELECT, INSERT, UPDATE, DELETE)
5. Check if the database requires additional authentication parameters
6. For some databases, ensure the user is allowed to connect from your IP address

#### "The specified database does not exist"

**Error Message**: *"The specified database does not exist. Please verify: 1. The database name in the JDBC URL is
correct, 2. The database has been created on the server"*

**Cause**: The database name in the JDBC URL doesn't match any existing database.

**Solution**:

1. Verify the database name in the JDBC URL is correct (case-sensitive in some databases)
2. Ensure the database has been created on the server
3. Check for typos in the database name
4. Verify you're connecting to the correct database server

#### "Connection timeout"

**Error Message**: *"Connection timeout. The database server is not responding. Please verify: 1. The database server is
running and accessible, 2. Network connectivity is stable, 3. The server is not overloaded"*

**Cause**: The database server is not responding within the timeout period.

**Solution**:

1. Verify the database server is running and accessible
2. Check network connectivity and latency
3. Ensure the server is not overloaded or experiencing performance issues
4. Increase the connection timeout parameter
5. Check if there are any network issues or maintenance windows

#### "JDBC driver error"

**Error Message**: *"JDBC driver error. Please verify: 1. The correct JDBC driver JAR file is uploaded, 2. The driver
class name matches your database type, 3. The driver is compatible with your database version"*

**Cause**: Driver compatibility or configuration issue.

**Solution**:

1. Ensure the correct JDBC driver JAR file is uploaded
2. Verify the driver class name matches your database type
3. Check that the driver version is compatible with your database version
4. Try using a different version of the JDBC driver
5. Consult the database vendor's documentation for recommended driver versions

## See Also

- [Database Setup](/pages/DatabaseSetup.md) - Specific setup instructions for popular databases
- [Query For Entities](/pages/QueryForEntities.md) - Execute queries after configuration
- [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) - Load data after configuration

