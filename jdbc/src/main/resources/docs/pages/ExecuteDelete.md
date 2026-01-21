# Execute Delete

## Overview

Executes a custom SQL DELETE statement with full control over the deletion criteria. Supports WHERE clauses, JOINs, and
complex deletion logic. This is the most flexible delete operation in the JDBC extension.

## Request Details

- **Area**: Delete
- **Type**: CHANGE_SYSTEM
- **Retry Support**:  Use with caution (Idempotent but destructive)

## Input Parameters

| Parameter Name | Type      | Required | Description                         | Example                                                                         |
|----------------|-----------|----------|-------------------------------------|---------------------------------------------------------------------------------|
| SQL            | Paragraph | Yes      | The SQL DELETE statement to execute | `DELETE FROM orders WHERE status = 'cancelled' AND created_date < '2024-01-01'` |

### Parameter Details

#### SQL

The SQL DELETE statement to execute. The extension automatically:

- Cleans the SQL by removing leading/trailing whitespace
- Executes the statement using a prepared statement
- Commits the transaction if auto-commit is disabled
- Returns the number of rows affected

**Supported SQL Features**:

- DELETE statements with WHERE clauses
- DELETE with JOIN operations (database-dependent)
- DELETE with subqueries
- TRUNCATE TABLE statements (for clearing tables efficiently)

**Validation Rules**:

- Must be a non-empty string
- Should be a valid SQL DELETE or TRUNCATE statement
- No validation is performed on SQL syntax (database will return errors for invalid SQL)

## Output Parameters

| Parameter Name | Type      | Description                                              |
|----------------|-----------|----------------------------------------------------------|
| Success        | Boolean   | Indicates if the delete operation executed successfully  |
| Message        | Paragraph | Detailed message with execution timing and rows affected |
| Rows Affected  | Number    | Number of rows deleted by the statement                  |

## Validation Rules

No input validation is performed beyond checking that the SQL parameter is provided.

## Error Handling

### Input Errors (INPUT_ERROR)

**Cause**: SQL parameter is null or empty

**Error Message**: "SQL parameter is required"

**Resolution**: Provide a valid SQL DELETE statement

### System Errors (SYSTEM_ERROR)

#### Connection Errors

**Error Message**: *"Cannot connect to the database. Please verify the database server is running and the connection
configuration is correct. Error details: {details}"*

**Common Scenarios**:

- Database server is down or not accessible
- Network connectivity issues
- Invalid connection configuration
- Connection pool exhausted

**Resolution**:

1. Verify the database server is running and accepting connections
2. Check network connectivity to the database server
3. Review the extension configuration (JDBC URL, username, password)
4. Test the connection using the "Test Connection" button
5. Check database server logs for connection issues

#### Delete Operation Errors

**Error Message**: *"Delete operation failed. Please check your SQL syntax, verify the table exists, and ensure you have
DELETE permissions. Error details: {details}"*

**Common Scenarios**:

- Invalid SQL syntax
- Table or column doesn't exist
- Insufficient DELETE permissions
- Foreign key constraint violations
- Table is locked by another transaction
- WHERE clause references non-existent columns

**Resolution**:

1. Verify SQL syntax is correct for your database type
2. Check that all referenced tables and columns exist
3. Ensure the database user has DELETE permissions on the table
4. Check for foreign key constraints that prevent deletion
5. Verify no other process has locked the table
6. Test the DELETE statement in a database client first
7. For constraint violations, delete dependent records first or use CASCADE

**Diagnostic Steps**:

- Copy the SQL statement and test it in a database management tool
- Check the database user's permissions using `SHOW GRANTS` (MySQL) or equivalent
- Review foreign key constraints on the table
- Check for active locks on the table
- Review the full error message for specific SQL error codes

## Usage Examples

### Example 1: Delete with WHERE Clause

**Input**:

```
SQL: "DELETE FROM orders WHERE status = 'cancelled' AND created_date < '2024-01-01'"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Deleted 150 records in 245 ms.\n\nConnection: 45 ms\nExecution: 200 ms",
  "Rows Affected": 150
}
```

### Example 2: Delete with Subquery

**Input**:

```
SQL: "DELETE FROM order_items WHERE order_id IN (SELECT id FROM orders WHERE status = 'cancelled')"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Deleted 450 records in 380 ms.\n\nConnection: 50 ms\nExecution: 330 ms",
  "Rows Affected": 450
}
```

### Example 3: Delete with JOIN (MySQL/PostgreSQL)

**Input**:

```
SQL: "DELETE o FROM orders o JOIN customers c ON o.customer_id = c.id WHERE c.status = 'inactive'"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Deleted 75 records in 195 ms.\n\nConnection: 42 ms\nExecution: 153 ms",
  "Rows Affected": 75
}
```

### Example 4: TRUNCATE Table

**Input**:

```
SQL: "TRUNCATE TABLE temp_staging"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Deleted 0 records in 85 ms.\n\nConnection: 38 ms\nExecution: 47 ms",
  "Rows Affected": 0
}
```

> **📝 Note**: TRUNCATE may return 0 rows affected even though it deleted all rows. This is database-specific behavior.

### Example 5: Delete by Batch ID

**Input**:

```
SQL: "DELETE FROM employees WHERE batch_id = 'BATCH-2024-001'"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Deleted 500 records in 220 ms.\n\nConnection: 45 ms\nExecution: 175 ms",
  "Rows Affected": 500
}
```

## Business Rules

1. **Destructive Operation**: Deleted records cannot be recovered
2. **Transaction Support**: Changes are committed automatically
3. **Foreign Key Constraints**: May fail if foreign key constraints exist
4. **Flexible Filtering**: Supports complex WHERE clauses and JOINs
5. **Database-Specific Syntax**: SQL syntax varies by database type

## Limitations

1. **No SQL Validation**: The extension does not validate SQL syntax before execution
2. **No Confirmation**: Operation executes immediately without confirmation
3. **No Backup**: Does not create a backup before deletion
4. **Database-Specific**: JOIN syntax and features vary by database
5. **No Undo**: Deleted records cannot be recovered

## Best Practices

### 1. Always Use WHERE Clauses

Never execute DELETE without a WHERE clause unless you intend to delete all records:

```sql
-- ❌ Dangerous: Deletes all records
DELETE FROM customers

-- ✅ Safe: Deletes specific records
DELETE FROM customers WHERE status = 'inactive'
```

### 2. Test with SELECT First

Test your WHERE clause with a SELECT statement before deleting:

```sql
-- First, verify what will be deleted
SELECT * FROM orders WHERE status = 'cancelled' AND created_date < '2024-01-01'

-- Then, execute the delete
DELETE FROM orders WHERE status = 'cancelled' AND created_date < '2024-01-01'
```

### 3. Use LIMIT for Safety (MySQL)

For MySQL, use LIMIT to restrict the number of rows deleted:

```sql
DELETE FROM logs WHERE created_date < '2024-01-01' LIMIT 1000
```

### 4. Backup Important Data

Always backup data before large deletions:

```sql
-- Create backup
CREATE TABLE orders_backup AS SELECT * FROM orders WHERE status = 'cancelled'

-- Then delete
DELETE FROM orders WHERE status = 'cancelled'
```

### 5. Use TRUNCATE for Full Table Deletion

For better performance when deleting all records:

```sql
TRUNCATE TABLE table_name  -- Faster than DELETE FROM table_name
```

## Common Use Cases

### 1. Delete Old Records

```
Scenario: Remove records older than 90 days
Action: Execute DELETE with date filter
Result: Old records removed, recent data preserved
```

### 2. Delete by Batch ID

```
Scenario: Remove a specific data load batch
Action: Execute DELETE with batch_id filter
Result: Specific batch removed, other data preserved
```

### 3. Cascade Delete

```
Scenario: Delete parent and child records
Action: Execute DELETE with subquery or JOIN
Result: Related records removed together
```

### 4. Clear Staging Tables

```
Scenario: Clear staging table efficiently
Action: Execute TRUNCATE statement
Result: Table cleared quickly
```

## Related Catalog Requests

- [Delete All](/pages/DeleteAll.md) - Simple delete all records from a table
- [Query For Single Value](/pages/QueryForSingleValue.md) - Count records before deletion
- [Query For Entities](/pages/QueryForEntities.md) - Verify records before deletion

## Technical Implementation

### Helper Class

- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `DeleteArea`
- **Method**: `executeDelete(String sQL)`

### Processing Flow

1. Clean SQL input (remove whitespace)
2. Obtain database connection from connection manager
3. Create prepared statement
4. Execute DELETE statement
5. Get rows affected count
6. Commit transaction if auto-commit is disabled
7. Close connection
8. Return results with timing information

### Performance Metrics

The response message includes detailed timing:

- **Connection Time**: Time to establish database connection
- **Execution Time**: Time to execute the DELETE statement
- **Total Time**: Overall execution time

## Troubleshooting

### Issue: No Rows Deleted

**Cause**: WHERE clause doesn't match any records

**Solution**:

1. Verify the WHERE clause criteria
2. Test with SELECT to see matching records
3. Check if data exists in the table

### Issue: Foreign Key Constraint Violation

**Cause**: Other tables have foreign key references to the records being deleted

**Solution**:

1. Delete records from child tables first
2. Use CASCADE delete if supported
3. Temporarily disable foreign key constraints (if allowed)
4. Modify the WHERE clause to exclude referenced records

### Issue: Syntax Error

**Cause**: Invalid SQL syntax for the database type

**Solution**:

1. Verify SQL syntax is correct for your database
2. Test the SQL directly in a database client
3. Check database-specific DELETE syntax
4. Ensure table and column names are correct

### Issue: Permission Denied

**Cause**: Database user doesn't have DELETE permission

**Solution**:

1. Grant DELETE permission to the database user
2. Verify user has access to the database
3. Check database security policies

### Issue: Table Locked

**Cause**: Another process has locked the table

**Solution**:

1. Wait for other processes to complete
2. Check for long-running transactions
3. Identify and terminate blocking processes
4. Retry the operation

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Database Setup](/pages/DatabaseSetup.md) - Setup JDBC drivers
- [Delete All](/pages/DeleteAll.md) - Simple delete all records

