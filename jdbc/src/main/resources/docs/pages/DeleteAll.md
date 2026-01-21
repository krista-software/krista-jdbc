# Delete All

## Overview

Deletes all records from a specified database table. This is a destructive operation that removes all rows without any
filtering. Use with caution as this operation cannot be undone.

## Request Details

- **Area**: Delete
- **Type**: CHANGE_SYSTEM
- **Retry Support**:  Use with caution (Idempotent but destructive)

## Input Parameters

| Parameter Name | Type | Required | Description                                      | Example     |
|----------------|------|----------|--------------------------------------------------|-------------|
| Table name     | Text | Yes      | The name of the table to delete all records from | `temp_data` |

### Parameter Details

#### Table name

The name of the database table. All records in this table will be deleted.

**Validation Rules**:

- Must be a non-empty string
- Should be a valid table name in the database
- Case sensitivity depends on the database system

## Output Parameters

| Parameter Name | Type      | Description                                              |
|----------------|-----------|----------------------------------------------------------|
| Success        | Boolean   | Indicates if the delete operation executed successfully  |
| Message        | Paragraph | Detailed message with execution timing and rows affected |
| Row Affected   | Number    | Number of rows deleted from the table                    |

## Validation Rules

No input validation is performed beyond checking that the Table name parameter is provided.

## Error Handling

### Input Errors (INPUT_ERROR)

**Cause**: Table name parameter is null or empty

**Error Message**: "Table name parameter is required"

**Resolution**: Provide a valid table name

### System Errors (SYSTEM_ERROR)

#### Connection Errors

**Error Message**: *"Cannot connect to the database. Please verify the database server is running and the connection
configuration is correct. Error details: {details}"*

**Resolution**:

1. Verify the database server is running and accepting connections
2. Check network connectivity to the database server
3. Review the extension configuration
4. Test the connection using the "Test Connection" button

#### Delete Operation Errors

**Error Message**: *"Delete operation failed. Please check your SQL syntax, verify the table exists, and ensure you have
DELETE permissions. Error details: {details}"*

**Common Scenarios**:

- Table doesn't exist
- Insufficient DELETE permissions
- Foreign key constraints prevent deletion
- Table is locked by another transaction

**Resolution**:

1. Verify the table name is correct and the table exists
2. Ensure the database user has DELETE permissions on the table
3. Check for foreign key constraints that prevent deletion
4. Verify no other process has locked the table
5. For constraint violations, delete dependent records first or use CASCADE

**Resolution**:

1. Verify the table exists in the database
2. Ensure database user has DELETE permissions
3. Check for foreign key constraints
4. Verify no other process has locked the table

## Usage Examples

### Example 1: Delete All Records from Temp Table

**Input**:

```
Table name: "temp_imports"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Deleted 1500 records in 245 ms.\n\nConnection: 45 ms\nExecution: 200 ms",
  "Row Affected": 1500
}
```

### Example 2: Delete All from Empty Table

**Input**:

```
Table name: "staging_data"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Deleted 0 records in 85 ms.\n\nConnection: 40 ms\nExecution: 45 ms",
  "Row Affected": 0
}
```

## Business Rules

1. **Destructive Operation**: All records are permanently deleted
2. **No Filtering**: Cannot selectively delete records (use Execute Delete instead)
3. **Transaction Support**: Changes are committed automatically
4. **Foreign Key Constraints**: May fail if foreign key constraints exist
5. **No Undo**: Deleted records cannot be recovered

## Limitations

1. **No WHERE Clause**: Cannot filter which records to delete
2. **No Confirmation**: Operation executes immediately without confirmation
3. **Foreign Key Constraints**: May fail if other tables reference this table
4. **No Backup**: Does not create a backup before deletion
5. **Table Structure Preserved**: Only deletes data, not the table structure

## Best Practices

### 1. Use for Temporary Tables Only

Only use Delete All on temporary or staging tables:

```
 Good: Delete from temp_imports, staging_data, cache_table
 Bad: Delete from customers, orders, products
```

### 2. Backup Important Data First

Always backup data before deletion:

```sql
-- Create backup
CREATE TABLE customers_backup AS SELECT * FROM customers;

-- Then delete
-- Use Delete All on customers
```

### 3. Check Row Count First

Verify the number of rows before deletion:

```sql
SELECT COUNT(*) FROM table_name;
```

### 4. Use Execute Delete for Selective Deletion

For selective deletion, use [Execute Delete](ExecuteDelete.md) with a WHERE clause:

```sql
DELETE FROM table_name WHERE created_date < '2024-01-01'
```

### 5. Consider Truncate for Better Performance

For very large tables, consider using TRUNCATE (via Execute Delete):

```sql
TRUNCATE TABLE table_name
```

## Common Use Cases

### 1. Clear Staging Tables

```
Scenario: Clear staging table before new data load
Action: Delete all records from staging table
Result: Empty table ready for new data
```

### 2. Reset Test Data

```
Scenario: Reset test environment to clean state
Action: Delete all records from test tables
Result: Clean test environment
```

### 3. Clear Cache Tables

```
Scenario: Clear cached data
Action: Delete all records from cache table
Result: Cache cleared, ready for fresh data
```

## Related Catalog Requests

- [Execute Delete](/pages/ExecuteDelete.md) - Delete with WHERE clause for selective deletion
- [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) - Load data after clearing table
- [Query Table](/pages/QueryTable.md) - Verify table is empty after deletion

## Technical Implementation

### Helper Class

- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `DeleteArea`
- **Method**: `deleteAll(String tableName)`

### Processing Flow

1. Generate SQL: `DELETE * FROM {tableName}`
2. Delegate to `executeDelete()` method
3. Obtain database connection
4. Execute DELETE statement
5. Commit transaction if auto-commit is disabled
6. Return results with rows affected and timing

### SQL Generated

```sql
DELETE * FROM {tableName}
```

> **Note**: Some databases may require `DELETE FROM {tableName}` instead of `DELETE * FROM {tableName}`. The extension
> handles this automatically.

## Troubleshooting

### Issue: Table Not Found

**Cause**: The specified table doesn't exist in the database

**Solution**:

1. Verify the table name is correct
2. Check if the table exists in the database
3. Verify you're connected to the correct database
4. Check table name case sensitivity

### Issue: Permission Denied

**Cause**: Database user doesn't have DELETE permission on the table

**Solution**:

1. Grant DELETE permission to the database user
2. Verify user has access to the database
3. Check database security policies

### Issue: Foreign Key Constraint Violation

**Cause**: Other tables have foreign key references to this table

**Solution**:

1. Delete records from child tables first
2. Temporarily disable foreign key constraints (if allowed)
3. Use CASCADE delete if supported
4. Consider using [Execute Delete](/pages/ExecuteDelete.md) with specific criteria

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
- [Execute Delete](/pages/ExecuteDelete.md) - More flexible delete with WHERE clause

