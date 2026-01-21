# Query For Entities

## Overview

Executes a SQL SELECT query and converts the result set into a list of composite entities (FreeForm objects). Each row becomes an entity with properties mapped from the database columns, automatically detecting and converting data types.

## Request Details

- **Area**: Query
- **Type**: QUERY_SYSTEM
- **Retry Support**:  No (Query operations are idempotent and don't require retry logic)

## Input Parameters

| Parameter Name | Type | Required | Description | Example |
|----------------|------|----------|-------------|---------|
| SQL | Paragraph | Yes | The SQL SELECT query to execute | `SELECT * FROM users WHERE status = 'active'` |

### Parameter Details

#### SQL
The SQL query must be a valid SELECT statement. The extension automatically:
- Cleans the SQL by removing leading/trailing whitespace
- Executes the query using a prepared statement
- Retrieves all columns from the result set
- Maps column types to Krista data types

**Supported SQL Features**:
- SELECT statements with WHERE clauses
- JOIN operations
- Aggregate functions (COUNT, SUM, AVG, etc.)
- ORDER BY and GROUP BY clauses
- Subqueries

**Validation Rules**:
- Must be a non-empty string
- Should be a valid SQL SELECT statement
- No validation is performed on SQL syntax (database will return errors for invalid SQL)

## Output Parameters

| Parameter Name | Type | Description |
|----------------|------|-------------|
| Success | Boolean | Indicates if the query executed successfully |
| Message | Paragraph | Detailed message with execution timing and record count |
| Entities | [ Composite ] | List of entities, each representing a row from the result set |

### Entity Structure

Each entity in the `Entities` list is a composite object with properties dynamically created from the database columns:

- **Property Names**: Match the column names from the SELECT query
- **Property Types**: Automatically mapped from SQL types to Krista types
- **Property Values**: The actual data from each row

**Type Mapping**:

| SQL Type | Krista Type | Example |
|----------|-------------|---------|
| BOOLEAN | Switch | true/false |
| INTEGER, BIGINT, SMALLINT, TINYINT | Number | 42 |
| FLOAT, DOUBLE, DECIMAL, NUMERIC | Number | 3.14 |
| DATE | Date | 2024-01-15 |
| TIME | Time | 14:30:00 |
| TIMESTAMP, DATETIME | DateTime | 2024-01-15T14:30:00 |
| VARCHAR, CHAR, TEXT, CLOB | Text | "Hello World" |
| BLOB, BINARY, VARBINARY | Text | (Base64 encoded) |
| All other types | Text | (String representation) |

## Validation Rules

No input validation is performed beyond checking that the SQL parameter is provided. The database will validate the SQL syntax and return errors for invalid queries.

## Error Handling

### Input Errors (INPUT_ERROR)

**Cause**: SQL parameter is null or empty

**Error Message**: "SQL parameter is required"

**Resolution**: Provide a valid SQL SELECT query

### System Errors (SYSTEM_ERROR)

#### Connection Errors

**Error Message**: *"Cannot connect to the database. Please verify the database server is running and the connection configuration is correct. Error details: {details}"*

**Common Scenarios**:
- Database server is down or not accessible
- Network connectivity issues
- Invalid connection configuration
- Connection pool exhausted
- Firewall blocking the connection

**Resolution**:
1. Verify the database server is running and accepting connections
2. Check network connectivity (ping the database server)
3. Review the extension configuration (JDBC URL, username, password)
4. Check firewall rules and network security groups
5. Verify the database server logs for connection issues
6. Ensure the connection pool has available connections

**Diagnostic Steps**:
- Test the connection using the "Test Connection" button in the extension configuration
- Check if other applications can connect to the same database
- Review the database server error logs
- Verify VPN connection if accessing a remote database

#### Query Execution Errors

**Error Message**: *"Query execution failed. Please check your SQL syntax, verify that all tables and columns exist, and ensure you have SELECT permissions. Error details: {details}"*

**Common Scenarios**:
- Invalid SQL syntax
- Table or column doesn't exist
- Insufficient permissions (no SELECT privilege)
- Query timeout due to complex query or large dataset
- Database-specific SQL dialect issues

**Resolution**:
1. Verify SQL syntax is correct for your database type
2. Check that all referenced tables and columns exist
3. Ensure the database user has SELECT permissions on the tables
4. Test the query directly in a database client to isolate the issue
5. Simplify complex queries or add appropriate indexes
6. Check for typos in table and column names (case-sensitive in some databases)

**Diagnostic Steps**:
- Copy the SQL query and test it in a database management tool (e.g., MySQL Workbench, pgAdmin)
- Verify table and column names match exactly (including case)
- Check the database user's permissions using `SHOW GRANTS` (MySQL) or equivalent
- Review the full error message for specific SQL error codes

## Usage Examples

### Example 1: Simple SELECT Query

**Input**:
```
SQL: "SELECT id, name, email FROM users WHERE status = 'active'"
```

**Output**:
```json
{
  "Success": true,
  "Message": "Processed 150 records in 245 ms.\n\nConnection: 45 ms\nExecution: 120 ms\nProcessing: 80 ms",
  "Entities": [
    {
      "id": 1,
      "name": "John Doe",
      "email": "john@example.com"
    },
    {
      "id": 2,
      "name": "Jane Smith",
      "email": "jane@example.com"
    }
  ]
}
```

### Example 2: Query with JOIN

**Input**:
```
SQL: "SELECT o.order_id, o.order_date, c.customer_name, c.email 
      FROM orders o 
      JOIN customers c ON o.customer_id = c.id 
      WHERE o.status = 'pending'"
```

**Output**:
```json
{
  "Success": true,
  "Message": "Processed 25 records in 180 ms.\n\nConnection: 40 ms\nExecution: 95 ms\nProcessing: 45 ms",
  "Entities": [
    {
      "order_id": 1001,
      "order_date": "2024-01-15T10:30:00",
      "customer_name": "Acme Corp",
      "email": "orders@acme.com"
    }
  ]
}
```

### Example 3: Aggregate Query

**Input**:
```
SQL: "SELECT department, COUNT(*) as employee_count, AVG(salary) as avg_salary 
      FROM employees 
      GROUP BY department"
```

**Output**:
```json
{
  "Success": true,
  "Message": "Processed 5 records in 95 ms.\n\nConnection: 35 ms\nExecution: 40 ms\nProcessing: 20 ms",
  "Entities": [
    {
      "department": "Engineering",
      "employee_count": 45,
      "avg_salary": 95000.50
    },
    {
      "department": "Sales",
      "employee_count": 30,
      "avg_salary": 75000.25
    }
  ]
}
```

## Business Rules

1. **Read-Only Operation**: This catalog request only executes SELECT queries and does not modify data
2. **Automatic Type Conversion**: Database column types are automatically mapped to appropriate Krista types
3. **Dynamic Schema**: The entity structure is determined by the columns in the SELECT query
4. **Connection Management**: Database connections are automatically opened and closed
5. **Performance Tracking**: Execution timing is tracked and reported in the message

## Limitations

1. **No SQL Validation**: The extension does not validate SQL syntax before execution
2. **Memory Constraints**: Large result sets are loaded entirely into memory
3. **No Pagination**: All results are returned in a single response
4. **No Streaming**: Results are not streamed; the entire result set is processed before returning
5. **Type Precision**: Some database-specific types may lose precision when converted to Krista types

## Best Practices

### 1. Limit Result Sets
Use WHERE clauses and LIMIT/TOP to restrict the number of rows returned:
```sql
SELECT * FROM large_table WHERE created_date > '2024-01-01' LIMIT 1000
```

### 2. Select Specific Columns
Avoid `SELECT *` and specify only the columns you need:
```sql
SELECT id, name, email FROM users  -- Better than SELECT *
```

### 3. Use Indexes
Ensure your queries use indexed columns in WHERE clauses for better performance.

### 4. Handle Large Datasets
For very large datasets, consider:
- Using pagination with LIMIT and OFFSET
- Breaking queries into smaller chunks
- Using the async loading features for data import

### 5. Test Queries First
Test complex queries directly in your database client before using them in workflows.

## Common Use Cases

### 1. Retrieve Active Records
```
Scenario: Get all active users for processing
Action: Execute SELECT query with status filter
Result: List of active user entities
```

### 2. Generate Reports
```
Scenario: Create a sales report with aggregated data
Action: Execute SELECT query with GROUP BY and aggregate functions
Result: Summary entities with calculated values
```

### 3. Data Validation
```
Scenario: Check if records exist before processing
Action: Execute SELECT query with specific criteria
Result: Entities matching the criteria or empty list
```

## Related Catalog Requests

- [Query For List Of Text](/pages/QueryForListOfText.md) - Get a single column as a list of text values
- [Query For Single Value](/pages/QueryForSingleValue.md) - Get a single value from a query
- [Query Table](/pages/QueryTable.md) - Retrieve all records from a table

## Technical Implementation

### Helper Class
- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `QueryArea`
- **Method**: `queryForEntities(String sQL)`

### Processing Flow
1. Clean SQL input (remove whitespace)
2. Obtain database connection from connection manager
3. Create prepared statement and execute query
4. Retrieve result set metadata to identify columns and types
5. Iterate through result set and create FreeForm entities
6. Map each column value to appropriate Krista type
7. Close connection and return results with timing information

### Performance Metrics
The response message includes detailed timing:
- **Connection Time**: Time to establish database connection
- **Execution Time**: Time to execute the SQL query
- **Processing Time**: Time to convert result set to entities
- **Total Time**: Overall execution time

## Troubleshooting

### Issue: Query Returns No Results

**Cause**: The WHERE clause filters out all records

**Solution**:
1. Verify the WHERE clause criteria
2. Test the query directly in a database client
3. Check if the data exists in the table

### Issue: Column Type Mismatch

**Cause**: Database column type is not recognized

**Solution**:
1. Check the type mapping table above
2. Cast the column to a supported type in the SQL query
3. Review database-specific type mappings

### Issue: Query Timeout

**Cause**: Query takes too long to execute

**Solution**:
1. Add indexes to columns used in WHERE clauses
2. Simplify the query or break it into smaller queries
3. Increase the `queryTimeout` connection parameter
4. Optimize the database query plan

### Issue: Out of Memory

**Cause**: Result set is too large to fit in memory

**Solution**:
1. Add LIMIT clause to restrict the number of rows
2. Use pagination with LIMIT and OFFSET
3. Filter data with more restrictive WHERE clauses
4. Consider using database views to pre-filter data

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Database Setup](/pages/DatabaseSetup.md) - Setup JDBC drivers
- [Query For List Of Text](/pages/QueryForListOfText.md) - Alternative for single-column queries

