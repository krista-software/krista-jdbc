# Query For Single Value

## Overview

Executes a SQL SELECT query that returns a single value (one row, one column). The value is automatically detected as
either text or numeric and returned in the appropriate format.

## Request Details

- **Area**: Query
- **Type**: QUERY_SYSTEM
- **Retry Support**:  No (Query operations are idempotent and don't require retry logic)

## Input Parameters

| Parameter Name | Type      | Required | Description                                  | Example                                              |
|----------------|-----------|----------|----------------------------------------------|------------------------------------------------------|
| SQL            | Paragraph | Yes      | SQL SELECT query that returns a single value | `SELECT COUNT(*) FROM users WHERE status = 'active'` |

### Parameter Details

#### SQL

The SQL query should return exactly one row and one column. If multiple rows or columns are returned, only the first
row's first column value is used.

**Common Use Cases**:

- COUNT queries
- SUM, AVG, MIN, MAX aggregates
- Single value lookups
- Existence checks

## Output Parameters

| Parameter Name | Type      | Description                                                                  |
|----------------|-----------|------------------------------------------------------------------------------|
| Text Value     | Text      | The value as text (populated if value is text or cannot be parsed as number) |
| Number Value   | Number    | The value as a number (populated if value can be parsed as numeric)          |
| Success        | Boolean   | Indicates if the query executed successfully                                 |
| Message        | Paragraph | Detailed message with execution timing                                       |

### Value Type Detection

The extension automatically determines if the value is numeric or text:

- **Numeric Values**: Populated in both `Number Value` and `Text Value`
- **Text Values**: Populated only in `Text Value`
- **Null Values**: Both fields are empty/null

## Validation Rules

No input validation is performed beyond checking that the SQL parameter is provided.

## Error Handling

### Input Errors (INPUT_ERROR)

**Cause**: SQL parameter is null or empty

**Error Message**: "SQL parameter is required"

**Resolution**: Provide a valid SQL SELECT query

### System Errors (SYSTEM_ERROR)

#### Connection Errors

**Error Message**: *"Cannot connect to the database. Please verify the database server is running and the connection
configuration is correct. Error details: {details}"*

**Resolution**:

1. Verify the database server is running and accepting connections
2. Check network connectivity to the database server
3. Review the extension configuration
4. Test the connection using the "Test Connection" button

#### Query Execution Errors

**Error Message**: *"Query execution failed. Please check your SQL syntax, verify that all tables and columns exist, and
ensure you have SELECT permissions. Error details: {details}"*

**Resolution**:

1. Verify SQL syntax is correct for your database type
2. Check that tables and columns exist
3. Ensure database user has SELECT permissions
4. Test the query in a database client to isolate the issue

## Usage Examples

### Example 1: Count Records

**Input**:

```
SQL: "SELECT COUNT(*) FROM orders WHERE status = 'pending'"
```

**Output**:

```json
{
  "Text Value": "42",
  "Number Value": 42,
  "Success": true,
  "Message": "Processed 1 value in 85 ms.\n\nConnection: 35 ms\nExecution: 30 ms\nProcessing: 20 ms"
}
```

### Example 2: Get Average Value

**Input**:

```
SQL: "SELECT AVG(price) FROM products WHERE category = 'Electronics'"
```

**Output**:

```json
{
  "Text Value": "299.99",
  "Number Value": 299.99,
  "Success": true,
  "Message": "Processed 1 value in 92 ms.\n\nConnection: 38 ms\nExecution: 35 ms\nProcessing: 19 ms"
}
```

### Example 3: Get Text Value

**Input**:

```
SQL: "SELECT email FROM users WHERE id = 12345"
```

**Output**:

```json
{
  "Text Value": "john@example.com",
  "Number Value": null,
  "Success": true,
  "Message": "Processed 1 value in 78 ms.\n\nConnection: 32 ms\nExecution: 28 ms\nProcessing: 18 ms"
}
```

### Example 4: Get Maximum Date

**Input**:

```
SQL: "SELECT MAX(created_date) FROM orders"
```

**Output**:

```json
{
  "Text Value": "2024-01-15 14:30:00",
  "Number Value": null,
  "Success": true,
  "Message": "Processed 1 value in 88 ms.\n\nConnection: 36 ms\nExecution: 32 ms\nProcessing: 20 ms"
}
```

## Business Rules

1. **Single Value Only**: Only the first row's first column is returned
2. **Automatic Type Detection**: Values are automatically classified as numeric or text
3. **Null Handling**: Null values result in empty/null output fields
4. **Aggregate Functions**: Perfect for COUNT, SUM, AVG, MIN, MAX queries
5. **Connection Management**: Database connections are automatically managed

## Limitations

1. **Single Value Only**: Only one value is returned, even if query returns multiple rows/columns
2. **No Multi-Value Support**: Cannot return arrays or lists
3. **Type Ambiguity**: Some values may be ambiguous (e.g., "123" could be text or number)

## Best Practices

### 1. Use Aggregate Functions

```sql
SELECT COUNT(*) FROM table_name WHERE condition
SELECT SUM(amount) FROM transactions WHERE date > '2024-01-01'
SELECT AVG(rating) FROM reviews WHERE product_id = 123
```

### 2. Add WHERE Clauses for Specific Lookups

```sql
SELECT email FROM users WHERE username = 'john.doe'
SELECT status FROM orders WHERE order_id = 'ORD-12345'
```

### 3. Use LIMIT 1 for Safety

```sql
SELECT name FROM customers WHERE city = 'New York' LIMIT 1
```

### 4. Handle Null Results

Be prepared for null/empty results when no rows match the query criteria.

### 5. Use for Existence Checks

```sql
SELECT COUNT(*) FROM users WHERE email = 'test@example.com'
-- Returns 0 if not exists, 1 or more if exists
```

## Common Use Cases

### 1. Record Count

```
Scenario: Check how many pending orders exist
Action: Execute COUNT query with status filter
Result: Number of pending orders
```

### 2. Calculate Totals

```
Scenario: Get total sales for the month
Action: Execute SUM query on sales amount
Result: Total sales value
```

### 3. Lookup Single Value

```
Scenario: Get user's email address by ID
Action: Execute SELECT query with WHERE clause
Result: Email address as text
```

### 4. Check Existence

```
Scenario: Verify if a record exists
Action: Execute COUNT query with specific criteria
Result: 0 (doesn't exist) or >0 (exists)
```

## Related Catalog Requests

- [Query For Entities](/pages/QueryForEntities.md) - Get multiple rows as entities
- [Query For List Of Text](/pages/QueryForListOfText.md) - Get multiple values as a list
- [Query Table](/pages/QueryTable.md) - Retrieve all records from a table

## Technical Implementation

### Helper Class

- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `QueryArea`
- **Method**: `queryForSingleValue(String sQL)`

### Processing Flow

1. Clean SQL input (remove whitespace)
2. Obtain database connection from connection manager
3. Create prepared statement and execute query
4. Get first row from result set
5. Extract first column value
6. Attempt to parse value as number
7. Populate both Text Value and Number Value (if numeric)
8. Close connection and return results with timing information

### Performance Metrics

The response message includes detailed timing:

- **Connection Time**: Time to establish database connection
- **Execution Time**: Time to execute the SQL query
- **Processing Time**: Time to extract and convert the value
- **Total Time**: Overall execution time

## Troubleshooting

### Issue: Null Values Returned

**Cause**: Query returns no rows or the value is NULL

**Solution**:

1. Verify the WHERE clause criteria
2. Check if data exists in the table
3. Use COALESCE or IFNULL to provide default values:
   ```sql
   SELECT COALESCE(email, 'no-email@example.com') FROM users WHERE id = 123
   ```

### Issue: Wrong Value Returned

**Cause**: Query returns multiple rows, but only first is used

**Solution**:

1. Add more specific WHERE clause criteria
2. Use LIMIT 1 to explicitly get one row
3. Use aggregate functions if you want a calculated value

### Issue: Number Not Detected

**Cause**: Value contains non-numeric characters

**Solution**:

1. Cast the value in SQL: `CAST(column AS DECIMAL)`
2. Remove non-numeric characters in SQL
3. Use the Text Value output instead

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Database Setup](/pages/DatabaseSetup.md) - Setup JDBC drivers
- [Query For Entities](/pages/QueryForEntities.md) - Alternative for multi-row queries

