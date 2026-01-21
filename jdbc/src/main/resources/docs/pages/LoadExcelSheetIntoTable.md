# Load Excel Sheet Into Table

## Overview

Synchronously loads data from an Excel file into a database table with flexible column mapping. Supports .xlsx, .xls,
and .xlsm formats with streaming for efficient memory usage. Each record is tagged with a batch identifier for tracking
and correlation.

## Request Details

- **Area**: Load
- **Type**: CHANGE_SYSTEM
- **Retry Support**:  Yes (Idempotent with unique batch identifiers)

## Input Parameters

| Parameter Name       | Type    | Required | Description                                  | Example          |
|----------------------|---------|----------|----------------------------------------------|------------------|
| Excel File           | File    | Yes      | The Excel file to load (.xlsx, .xls, .xlsm)  | `employees.xlsx` |
| Sheet                | Text    | Yes      | Name of the Excel sheet to read              | `Sheet1`         |
| Table                | Text    | Yes      | Database table name to insert data into      | `employees`      |
| Mapping              | Array   | Yes      | Column mapping configuration                 | See below        |
| Batch Id             | Text    | Yes      | Unique identifier for this load batch        | `BATCH-2024-001` |
| Batch Id Column Name | Text    | Yes      | Table column to store the batch ID           | `batch_id`       |
| Has Headers          | Boolean | Yes      | Whether the Excel sheet has a header row     | `true`           |
| Index                | Number  | No       | Number of rows to skip (for .xls files only) | `0`              |

### Mapping Parameter Structure

The Mapping parameter is an array of objects, each defining how an Excel column maps to a database column:

```json
[
  {
    "Excel Column Index": "0",
    "Table Column Name": "employee_id",
    "Excel Data Type": "Number"
  },
  {
    "Excel Column Index": "1",
    "Table Column Name": "first_name",
    "Excel Data Type": "Text"
  },
  {
    "Excel Column Index": "2",
    "Table Column Name": "hire_date",
    "Excel Data Type": "Date"
  }
]
```

**Excel Data Type Values**:

- `Text` - String values
- `Number` - Numeric values (integers and decimals)
- `Date` - Date values
- `DateTime` - Date and time values
- `Boolean` - True/false values

## Output Parameters

| Parameter Name | Type      | Description                                               |
|----------------|-----------|-----------------------------------------------------------|
| Result         | PickOne   | Result status: `Success`, `Partial`, or `Failure`         |
| Message        | Paragraph | Detailed message with processing statistics               |
| Failed Records | Array     | List of failed records with row numbers and error reasons |

### Failed Records Structure

```json
[
  {
    "Row Number": 15,
    "Reason": "Column 'email' cannot be null"
  },
  {
    "Row Number": 23,
    "Reason": "Invalid date format in column 'hire_date'"
  }
]
```

## Validation Rules

| Validation             | Description                                  | Error Type   |
|------------------------|----------------------------------------------|--------------|
| Excel File Required    | File must be provided                        | INPUT_ERROR  |
| Sheet Name Required    | Sheet name must be non-empty                 | INPUT_ERROR  |
| Table Name Required    | Table name must be non-empty                 | INPUT_ERROR  |
| Mapping Required       | At least one column mapping must be provided | INPUT_ERROR  |
| Table Exists           | Table must exist in the database             | SYSTEM_ERROR |
| Columns Exist          | All mapped table columns must exist          | SYSTEM_ERROR |
| Batch ID Column Exists | Batch ID column must exist in the table      | SYSTEM_ERROR |
| File Format            | File must be .xlsx, .xls, or .xlsm           | INPUT_ERROR  |

## Error Handling

### Input Errors (INPUT_ERROR)

#### Missing Required Parameters

**Error Messages**:

- *"Excel file is required. Please upload an Excel file (.xlsx or .xlsm format)."*
- *"Sheet name is required. Please specify which worksheet to load from the Excel file."*
- *"Table name is required. Please specify the database table where data should be loaded."*
- *"Column mapping is required. Please define at least one mapping between Excel columns and database table columns."*

**Resolution**: Provide all required parameters with valid values

#### Invalid File Format

**Error Message**: *"Unsupported file format '{filename}'. Only .xlsx and .xlsm files are supported. If you have a
legacy .xls file, please convert it to .xlsx format using Excel or another spreadsheet application."*

**Resolution**:

1. Convert legacy .xls files to .xlsx format using Microsoft Excel or LibreOffice
2. Ensure the file extension is .xlsx or .xlsm
3. Verify the file is not corrupted

#### Invalid Column Mapping

**Error Messages**:

- *"Mapping entry {number} is invalid. Please check your column mapping configuration."*
- *"Excel Column Index is required for mapping entry {number}. Please specify which Excel column to map (e.g., 0 for
  column A, 1 for column B)."*
- *"Table Column Name is required for mapping entry {number}. Please specify the database column name for this
  mapping."*

**Resolution**:

1. Ensure each mapping entry has both Excel Column Index and Table Column Name
2. Use numeric indices for Excel columns (0 = A, 1 = B, 2 = C, etc.)
3. Verify table column names match exactly (case-sensitive in some databases)

### System Errors (SYSTEM_ERROR)

#### Table Validation Errors

**Error Message**: *"Table '{tableName}' does not exist in the database. Please verify the table name is correct and
that the table has been created. Check for typos and ensure the table name matches exactly (case-sensitive in some
databases)."*

**Resolution**:

1. Verify the table name is spelled correctly
2. Check that the table exists in the database
3. Ensure the table name case matches (some databases are case-sensitive)
4. Create the table if it doesn't exist

**Error Message**: *"Column mapping error: The following columns do not exist in table '{tableName}': {missingColumns}.
Please update your column mappings to use valid column names. Available columns in the table are: {availableColumns}"*

**Resolution**:

1. Review the list of available columns in the error message
2. Update your column mappings to use valid column names
3. Check for typos in column names
4. Verify column name case matches (case-sensitive in some databases)
5. Add missing columns to the table if needed

**Error Message**: *"Batch ID column '{columnName}' does not exist in table '{tableName}'. Please add this column to
your table or specify a different Batch ID column name. Available columns in the table are: {availableColumns}"*

**Resolution**:

1. Add the Batch ID column to your table (recommended type: VARCHAR or TEXT)
2. Or specify a different existing column name for the Batch ID
3. Ensure the column name matches exactly (case-sensitive in some databases)

#### File Processing Errors

**Error Message**: *"Unable to read Excel file: {error details}"*

**Common Scenarios**:

- Excel file is corrupted
- Excel sheet name doesn't exist
- File is password-protected
- File is locked by another application

**Resolution**:

1. Verify the Excel file can be opened in Microsoft Excel or LibreOffice
2. Check that the specified sheet name exists in the workbook
3. Remove password protection from the file
4. Close the file in other applications before uploading
5. Try re-saving the file in Excel

#### Database Insert Errors

**Error Message**: *"Database insert failed: {error details}"*

**Common Scenarios**:

- Insufficient INSERT permissions
- Data type mismatch
- Constraint violations (primary key, foreign key, unique, not null)
- Database connection lost during processing

**Resolution**:

1. Ensure the database user has INSERT permissions on the table
2. Verify data types in Excel match the database column types
3. Check for constraint violations (duplicate keys, missing required values)
4. Review the Failed Records output for specific row-level errors
5. Verify the database connection is stable

## Usage Examples

### Example 1: Load Employee Data

**Input**:

```json
{
  "Excel File": "employees.xlsx",
  "Sheet": "Sheet1",
  "Table": "employees",
  "Mapping": [
    {
      "Excel Column Index": "0",
      "Table Column Name": "employee_id",
      "Excel Data Type": "Number"
    },
    {
      "Excel Column Index": "1",
      "Table Column Name": "first_name",
      "Excel Data Type": "Text"
    },
    {
      "Excel Column Index": "2",
      "Table Column Name": "last_name",
      "Excel Data Type": "Text"
    },
    {
      "Excel Column Index": "3",
      "Table Column Name": "email",
      "Excel Data Type": "Text"
    },
    {
      "Excel Column Index": "4",
      "Table Column Name": "hire_date",
      "Excel Data Type": "Date"
    }
  ],
  "Batch Id": "EMP-LOAD-2024-001",
  "Batch Id Column Name": "batch_id",
  "Has Headers": true,
  "Index": 0
}
```

**Output (Success)**:

```json
{
  "Result": "Success",
  "Message": "Successfully loaded 150 records in 2.5 seconds.\n\nProcessing Statistics:\n- Total Rows: 150\n- Successful: 150\n- Failed: 0\n- Batch ID: EMP-LOAD-2024-001",
  "Failed Records": []
}
```

### Example 2: Partial Load with Failures

**Output (Partial)**:

```json
{
  "Result": "Partial",
  "Message": "Loaded 145 of 150 records in 2.8 seconds.\n\nProcessing Statistics:\n- Total Rows: 150\n- Successful: 145\n- Failed: 5\n- Batch ID: EMP-LOAD-2024-001",
  "Failed Records": [
    {
      "Row Number": 15,
      "Reason": "Column 'email' cannot be null"
    },
    {
      "Row Number": 23,
      "Reason": "Duplicate key violation for employee_id"
    },
    {
      "Row Number": 45,
      "Reason": "Invalid date format in 'hire_date'"
    },
    {
      "Row Number": 67,
      "Reason": "Value too long for column 'first_name'"
    },
    {
      "Row Number": 89,
      "Reason": "Foreign key constraint violation"
    }
  ]
}
```

## Business Rules

1. **Batch Identification**: Each load is tagged with a unique batch ID for tracking
2. **Streaming Processing**: Large files are processed using streaming to minimize memory usage
3. **Partial Success**: The operation continues even if some records fail
4. **Header Row Handling**: If Has Headers is true, the first row is skipped
5. **Type Conversion**: Excel data types are converted to appropriate database types
6. **Transaction Management**: Records are inserted in batches for performance

## Limitations

1. **Synchronous Operation**: Blocks until all records are processed (use async version for large files)
2. **Memory Usage**: Very large files may consume significant memory
3. **No Update Support**: Only INSERT operations are supported (no UPDATE or UPSERT)
4. **Fixed Mapping**: Column mapping cannot change during processing
5. **Index Parameter**: The Index (skip rows) parameter only works for .xls files

## Best Practices

### 1. Use Unique Batch IDs

Generate unique batch IDs for each load operation:

```
BATCH-{YYYY-MM-DD}-{HH-MM-SS}-{SEQUENCE}
```

### 2. Validate Excel Files First

Test Excel files with a small sample before loading large datasets.

### 3. Add Batch ID Column to Tables

Create a batch_id column in your tables for tracking:

```sql
ALTER TABLE employees ADD COLUMN batch_id VARCHAR(100);
```

### 4. Use Async for Large Files

For files with >10,000 rows, use [Load Excel Sheet Into Table Async](/pages/LoadExcelSheetIntoTableAsync.md).

### 5. Handle Failed Records

Implement error handling workflows to process failed records.

### 6. Set Appropriate Data Types

Match Excel Data Types to your database column types for best results.

## Common Use Cases

### 1. Bulk Data Import

```
Scenario: Import employee data from HR system export
Action: Load Excel file with employee records
Result: All employees inserted with batch tracking
```

### 2. Data Migration

```
Scenario: Migrate data from legacy system
Action: Load Excel exports into new database tables
Result: Data migrated with audit trail via batch IDs
```

### 3. Periodic Data Loads

```
Scenario: Daily sales data import
Action: Load daily Excel reports into sales table
Result: Sales data loaded with date-based batch IDs
```

## Related Catalog Requests

- [Load Excel Sheet Into Table Async](/pages/LoadExcelSheetIntoTableAsync.md) - Asynchronous version for large files
- [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) - Wait for async load completion
- [Delete All](/pages/DeleteAll.md) - Remove loaded data by batch ID

## Technical Implementation

### Helper Class

- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `LoadArea`
- **Method**: `loadExcelSheetIntoTable(...)`

### Processing Flow

1. Validate all input parameters
2. Parse column mappings
3. Get database connection and validate table/columns
4. Validate batch ID column exists
5. Determine file format and size
6. Choose streaming or in-memory processing
7. Read Excel file row by row
8. Convert data types according to mapping
9. Insert records in batches with batch ID
10. Track failed records
11. Return results with statistics

### Supported File Formats

- **.xlsx**: Excel 2007+ (streaming supported)
- **.xlsm**: Excel 2007+ with macros (streaming supported)
- **.xls**: Excel 97-2003 (streaming supported with Index parameter)

## Troubleshooting

### Issue: File Format Not Supported

**Cause**: File extension is not .xlsx, .xls, or .xlsm

**Solution**: Convert the file to a supported format

### Issue: Sheet Not Found

**Cause**: Sheet name doesn't exist in the Excel file

**Solution**: Verify the sheet name (case-sensitive)

### Issue: Column Mapping Errors

**Cause**: Excel Column Index doesn't exist or Table Column Name is wrong

**Solution**:

1. Verify Excel column indices (0-based)
2. Check table column names in database
3. Ensure mapping matches actual file structure

### Issue: Batch ID Column Not Found

**Cause**: Batch ID column doesn't exist in the table

**Solution**: Add the column to the table:

```sql
ALTER TABLE table_name ADD COLUMN batch_id VARCHAR(100);
```

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Load Excel Sheet Into Table Async](/pages/LoadExcelSheetIntoTableAsync.md) - Async version
- [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) - Event handling

