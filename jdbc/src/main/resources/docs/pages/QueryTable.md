# Query Table

## Overview

Retrieves all records from a specified database table and converts them into a list of composite entities. This is a
simplified version of Query For Entities that automatically generates the SELECT query for you.

## Request Details

- **Area**: Query
- **Type**: QUERY_SYSTEM
- **Retry Support**:  No (Query operations are idempotent and don't require retry logic)

## Input Parameters

| Parameter Name | Type | Required | Description                             | Example |
|----------------|------|----------|-----------------------------------------|---------|
| Table Name     | Text | Yes      | The name of the database table to query | `users` |

### Parameter Details

#### Table Name

The name of the table to query. The extension automatically generates a `SELECT * FROM {tableName}` query.

**Validation Rules**:

- Must be a non-empty string
- Should be a valid table name in the database
- Case sensitivity depends on the database system

## Output Parameters

| Parameter Name | Type          | Description                                              |
|----------------|---------------|----------------------------------------------------------|
| Success        | Boolean       | Indicates if the query executed successfully             |
| Message        | Paragraph     | Detailed message with execution timing and record count  |
| Entities       | [ Composite ] | List of entities, each representing a row from the table |

### Entity Structure

Each entity in the `Entities` list is a composite object with properties dynamically created from the table columns.
See [Query For Entities](/pages/QueryForEntities.md) for detailed type mapping information.

## Validation Rules

No input validation is performed beyond checking that the Table Name parameter is provided.

## Error Handling

### Input Errors (INPUT_ERROR)

**Cause**: Table Name parameter is null or empty

**Error Message**: "Table Name parameter is required"

**Resolution**: Provide a valid table name

### System Errors (SYSTEM_ERROR)

**Cause**: Unable to obtain database connection

**Error Message**: "Unable to obtain connection to database: {error details}"

**Resolution**:

1. Verify database server is running
2. Check network connectivity
3. Review extension configuration

**Cause**: Unable to execute query

**Error Message**: "Unable to execute query: {error details}"

**Common Scenarios**:

- Table doesn't exist
- Insufficient permissions
- Invalid table name

**Resolution**:

1. Verify the table exists in the database
2. Check table name spelling and case
3. Ensure database user has SELECT permissions on the table

## Usage Examples

### Example 1: Query Users Table

**Input**:

```
Table Name: "users"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Processed 150 records in 245 ms.\n\nConnection: 45 ms\nExecution: 120 ms\nProcessing: 80 ms",
  "Entities": [
    {
      "id": 1,
      "username": "john.doe",
      "email": "john@example.com",
      "status": "active",
      "created_date": "2024-01-15T10:30:00"
    },
    {
      "id": 2,
      "username": "jane.smith",
      "email": "jane@example.com",
      "status": "active",
      "created_date": "2024-01-16T14:20:00"
    }
  ]
}
```

### Example 2: Query Products Table

**Input**:

```
Table Name: "products"
```

**Output**:

```json
{
  "Success": true,
  "Message": "Processed 500 records in 380 ms.\n\nConnection: 50 ms\nExecution: 200 ms\nProcessing: 130 ms",
  "Entities": [
    {
      "product_id": "PROD-001",
      "name": "Laptop",
      "category": "Electronics",
      "price": 999.99,
      "in_stock": true
    }
  ]
}
```

## Business Rules

1. **All Columns Retrieved**: The query retrieves all columns from the table (SELECT *)
2. **All Rows Retrieved**: No filtering is applied; all rows are returned
3. **Automatic Type Conversion**: Database column types are automatically mapped to Krista types
4. **Dynamic Schema**: The entity structure matches the table schema
5. **Connection Management**: Database connections are automatically managed

## Limitations

1. **No Filtering**: Cannot filter rows with WHERE clauses (use Query For Entities instead)
2. **No Column Selection**: Cannot select specific columns (use Query For Entities instead)
3. **No Sorting**: Cannot specify ORDER BY (use Query For Entities instead)
4. **Memory Constraints**: Large tables are loaded entirely into memory
5. **No Pagination**: All results are returned in a single response

## Best Practices

### 1. Use for Small Tables Only

This catalog request is best suited for small reference tables:

```
 Good: Query a "statuses" table with 10 rows
 Bad: Query a "transactions" table with 1 million rows
```

### 2. Consider Using Query For Entities for Large Tables

For large tables, use Query For Entities with LIMIT:

```sql
SELECT * FROM large_table LIMIT 1000
```

### 3. Verify Table Exists First

Test the table name in a database client before using in workflows.

### 4. Check Permissions

Ensure the database user has SELECT permission on the table.

### 5. Use for Reference Data

Perfect for loading lookup tables, configuration tables, or small master data tables.

## Common Use Cases

### 1. Load Reference Data

```
Scenario: Load all status codes for dropdown
Action: Query the "status_codes" table
Result: List of all status code entities
```

### 2. Export Small Tables

```
Scenario: Export a configuration table
Action: Query the table by name
Result: All configuration records
```

### 3. Data Validation

```
Scenario: Verify table structure and sample data
Action: Query the table
Result: All records with all columns
```

## Related Catalog Requests

- [Query For Entities](/pages/QueryForEntities.md) - More flexible query with WHERE, ORDER BY, etc.
- [Query For List Of Text](/pages/QueryForListOfText.md) - Get a single column as a list
- [Query For Single Value](/pages/QueryForSingleValue.md) - Get a single value

## Technical Implementation

### Helper Class

- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `QueryArea`
- **Method**: `queryTable(String tableName)`

### Processing Flow

1. Validate Table Name parameter is provided
2. Generate SQL query: `SELECT * FROM {tableName}`
3. Delegate to `queryForEntities()` method
4. Return results with timing information

### Performance Metrics

The response message includes detailed timing:

- **Connection Time**: Time to establish database connection
- **Execution Time**: Time to execute the SELECT query
- **Processing Time**: Time to convert result set to entities
- **Total Time**: Overall execution time

## Troubleshooting

### Issue: Table Not Found

**Cause**: The specified table doesn't exist in the database

**Solution**:

1. Verify the table name is correct
2. Check if the table exists in the database
3. Verify you're connected to the correct database
4. Check table name case sensitivity (varies by database)

### Issue: Permission Denied

**Cause**: Database user doesn't have SELECT permission on the table

**Solution**:

1. Grant SELECT permission to the database user
2. Verify user has access to the database
3. Check database security policies

### Issue: Too Many Records

**Cause**: Table contains too many rows to load into memory

**Solution**:

1. Use [Query For Entities](/pages/QueryForEntities.md) with LIMIT clause instead
2. Add WHERE clause to filter data
3. Consider pagination or batch processing

### Issue: Query Timeout

**Cause**: Table is very large and query takes too long

**Solution**:

1. Increase the `queryTimeout` connection parameter
2. Use Query For Entities with filtering
3. Add indexes to the table
4. Consider using views to pre-filter data

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Database Setup](/pages/DatabaseSetup.md) - Setup JDBC drivers
- [Query For Entities](/pages/QueryForEntities.md) - More flexible query option

