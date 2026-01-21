# Query For List Of Text

## Overview

Executes a SQL SELECT query that returns a single column and converts the result into a list of text values. This is ideal for retrieving dropdown options, IDs, names, or any single-column dataset.

## Request Details

- **Area**: Query
- **Type**: QUERY_SYSTEM
- **Retry Support**:  No (Query operations are idempotent and don't require retry logic)

## Input Parameters

| Parameter Name | Type | Required | Description | Example |
|----------------|------|----------|-------------|---------|
| SQL | Paragraph | Yes | SQL SELECT query that returns a single column | `SELECT email FROM users WHERE status = 'active'` |

### Parameter Details

#### SQL
The SQL query should return exactly one column. If multiple columns are returned, only the first column will be used.

**Validation Rules**:
- Must be a non-empty string
- Should return a single column for best results
- All values are converted to text (strings)

## Output Parameters

| Parameter Name | Type | Description |
|----------------|------|-------------|
| Success | Boolean | Indicates if the query executed successfully |
| Message | Paragraph | Detailed message with execution timing and value count |
| Values | [ Text ] | List of text values from the first column of the result set |

## Validation Rules

No input validation is performed beyond checking that the SQL parameter is provided.

## Error Handling

### Input Errors (INPUT_ERROR)

**Cause**: SQL parameter is null or empty

**Error Message**: "SQL parameter is required"

**Resolution**: Provide a valid SQL SELECT query

### System Errors (SYSTEM_ERROR)

#### Connection Errors

**Error Message**: *"Cannot connect to the database. Please verify the database server is running and the connection configuration is correct. Error details: {details}"*

**Resolution**:
1. Verify the database server is running and accepting connections
2. Check network connectivity to the database server
3. Review the extension configuration
4. Test the connection using the "Test Connection" button

#### Query Execution Errors

**Error Message**: *"Query execution failed. Please check your SQL syntax, verify that all tables and columns exist, and ensure you have SELECT permissions. Error details: {details}"*

**Resolution**:
1. Verify SQL syntax is correct for your database type
2. Check that the table and column exist
3. Ensure database user has SELECT permissions
4. Test the query in a database client to isolate the issue

## Usage Examples

### Example 1: Get List of Email Addresses

**Input**:
```
SQL: "SELECT email FROM users WHERE status = 'active'"
```

**Output**:
```json
{
  "Success": true,
  "Message": "Processed 150 values in 180 ms.\n\nConnection: 40 ms\nExecution: 95 ms\nProcessing: 45 ms",
  "Values": [
    "john@example.com",
    "jane@example.com",
    "bob@example.com"
  ]
}
```

### Example 2: Get Distinct Department Names

**Input**:
```
SQL: "SELECT DISTINCT department FROM employees ORDER BY department"
```

**Output**:
```json
{
  "Success": true,
  "Message": "Processed 8 values in 95 ms.\n\nConnection: 35 ms\nExecution: 40 ms\nProcessing: 20 ms",
  "Values": [
    "Engineering",
    "Finance",
    "HR",
    "Marketing",
    "Operations",
    "Sales",
    "Support"
  ]
}
```

### Example 3: Get Product IDs

**Input**:
```
SQL: "SELECT product_id FROM products WHERE category = 'Electronics' AND in_stock = true"
```

**Output**:
```json
{
  "Success": true,
  "Message": "Processed 42 values in 120 ms.\n\nConnection: 38 ms\nExecution: 55 ms\nProcessing: 27 ms",
  "Values": [
    "PROD-001",
    "PROD-002",
    "PROD-015",
    "PROD-023"
  ]
}
```

## Business Rules

1. **Single Column Only**: Only the first column from the result set is used
2. **Text Conversion**: All values are converted to text, regardless of the database column type
3. **Null Handling**: Null values are converted to empty strings
4. **Order Preservation**: Values are returned in the order specified by the SQL query
5. **Automatic Connection Management**: Database connections are opened and closed automatically

## Limitations

1. **No Multi-Column Support**: Only the first column is returned
2. **Memory Constraints**: Large result sets are loaded entirely into memory
3. **No Pagination**: All results are returned in a single response
4. **Type Loss**: Numeric and date values are converted to text strings

## Best Practices

### 1. Use DISTINCT for Unique Values
```sql
SELECT DISTINCT category FROM products
```

### 2. Order Results Alphabetically
```sql
SELECT name FROM customers ORDER BY name ASC
```

### 3. Limit Result Sets
```sql
SELECT email FROM users WHERE created_date > '2024-01-01' LIMIT 1000
```

### 4. Filter Null Values
```sql
SELECT phone FROM contacts WHERE phone IS NOT NULL
```

### 5. Use for Dropdown Options
This catalog request is perfect for populating dropdown lists in workflows:
```sql
SELECT status FROM order_statuses WHERE active = true ORDER BY display_order
```

## Common Use Cases

### 1. Populate Dropdown Lists
```
Scenario: Get list of available categories for a form
Action: Execute SELECT DISTINCT query on category column
Result: List of category names for dropdown
```

### 2. Get User Identifiers
```
Scenario: Retrieve all user IDs for batch processing
Action: Execute SELECT query on user ID column
Result: List of user IDs as text values
```

### 3. Extract Email Lists
```
Scenario: Get email addresses for notification
Action: Execute SELECT query on email column with filters
Result: List of email addresses
```

## Related Catalog Requests

- [Query For Entities](/pages/QueryForEntities.md) - Get multiple columns as composite entities
- [Query For Single Value](/pages/QueryForSingleValue.md) - Get a single value instead of a list
- [Query Table](/pages/QueryTable.md) - Retrieve all records from a table

## Technical Implementation

### Helper Class
- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `QueryArea`
- **Method**: `queryForListOfText(String sQL)`

### Processing Flow
1. Clean SQL input (remove whitespace)
2. Obtain database connection from connection manager
3. Create prepared statement and execute query
4. Iterate through result set
5. Extract first column value from each row
6. Convert value to string (handle nulls as empty strings)
7. Add to values list
8. Close connection and return results with timing information

### Performance Metrics
The response message includes detailed timing:
- **Connection Time**: Time to establish database connection
- **Execution Time**: Time to execute the SQL query
- **Processing Time**: Time to convert result set to text list
- **Total Time**: Overall execution time

## Troubleshooting

### Issue: Empty List Returned

**Cause**: Query returns no rows or all values are null

**Solution**:
1. Verify the WHERE clause criteria
2. Check if data exists in the table
3. Test query directly in database client

### Issue: Unexpected Values

**Cause**: Wrong column is being returned (if multiple columns in SELECT)

**Solution**:
1. Ensure SELECT query returns only one column
2. Specify the exact column name instead of using SELECT *
3. Use column aliases if needed

### Issue: Values Not in Expected Order

**Cause**: No ORDER BY clause in the query

**Solution**:
1. Add ORDER BY clause to the SQL query
2. Specify ASC or DESC for sort direction

### Issue: Duplicate Values

**Cause**: Query returns duplicate rows

**Solution**:
1. Add DISTINCT keyword to the SELECT query
2. Use GROUP BY if aggregation is needed
3. Add additional WHERE clause filters

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Database Setup](/pages/DatabaseSetup.md) - Setup JDBC drivers
- [Query For Entities](/pages/QueryForEntities.md) - Alternative for multi-column queries

