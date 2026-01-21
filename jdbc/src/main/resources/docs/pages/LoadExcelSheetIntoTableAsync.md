# Load Excel Sheet Into Table Async

## Overview

Asynchronously loads data from an Excel file into a database table. This catalog request immediately returns a batch
identifier and processes the file in the background. Use
with [When Load Excel Sheet Completes](WhenLoadExcelSheetCompletes.md) to receive notification when processing finishes.

## Request Details

- **Area**: Load
- **Type**: CHANGE_SYSTEM
- **Retry Support**:  Yes (Idempotent with unique batch identifiers)

## Input Parameters

| Parameter Name          | Type       | Required | Description                                  | Example                                                              |
|-------------------------|------------|----------|----------------------------------------------|----------------------------------------------------------------------|
| Excel                   | File       | Yes      | The Excel file to load (.xlsx, .xls, .xlsm)  | `employees.xlsx`                                                     |
| Sheet                   | Text       | Yes      | Name of the Excel sheet to read              | `Sheet1`                                                             |
| Table                   | Text       | Yes      | Database table name to insert data into      | `employees`                                                          |
| Mapping                 | Array      | Yes      | Column mapping configuration                 | See [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) |
| Has Headers             | Boolean    | Yes      | Whether the Excel sheet has a header row     | `true`                                                               |
| Batch Identifier        | Identifier | Yes      | Unique identifier for this load batch        | `BATCH-2024-001`                                                     |
| Batch Identifier Column | Text       | Yes      | Table column to store the batch ID           | `batch_id`                                                           |
| Index                   | Number     | No       | Number of rows to skip (for .xls files only) | `0`                                                                  |

### Mapping Parameter Structure

Same as [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md#mapping-parameter-structure).

## Output Parameters

| Parameter Name   | Type       | Description                                            |
|------------------|------------|--------------------------------------------------------|
| Batch Identifier | Identifier | The batch identifier for tracking this async operation |

### Immediate Response

The catalog request returns immediately with only the Batch Identifier. The actual processing happens in the background.

## Validation Rules

Same validation rules as [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md#validation-rules).

## Error Handling

### Input Errors (INPUT_ERROR)

Same as [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md#input-errors-input_error).

### System Errors (SYSTEM_ERROR)

System errors during async processing are reported through
the [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) event, not in the immediate response.

## Usage Examples

### Example 1: Async Load with Event Handling

**Step 1: Start Async Load**

**Input**:

```json
{
  "Excel": "large_employees.xlsx",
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
    }
  ],
  "Has Headers": true,
  "Batch Identifier": "EMP-ASYNC-2024-001",
  "Batch Identifier Column": "batch_id",
  "Index": 0
}
```

**Output (Immediate)**:

```json
{
  "Batch Identifier": "EMP-ASYNC-2024-001"
}
```

**Step 2: Wait for Completion**

Use [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) with the same Batch Identifier to receive the
final results.

**Event Output (When Complete)**:

```json
{
  "Result": "Success",
  "Message": "Successfully loaded 50000 records in 45.2 seconds.\n\nProcessing Statistics:\n- Total Rows: 50000\n- Successful: 50000\n- Failed: 0\n- Batch ID: EMP-ASYNC-2024-001",
  "Failed Records": []
}
```

### Example 2: Async Load with Partial Failure

**Event Output (When Complete)**:

```json
{
  "Result": "Partial",
  "Message": "Loaded 49850 of 50000 records in 47.5 seconds.\n\nProcessing Statistics:\n- Total Rows: 50000\n- Successful: 49850\n- Failed: 150\n- Batch ID: EMP-ASYNC-2024-001",
  "Failed Records": [
    {
      "Row Number": 1523,
      "Reason": "Duplicate key violation"
    },
    {
      "Row Number": 3456,
      "Reason": "Invalid date format"
    }
  ]
}
```

## Business Rules

1. **Immediate Return**: Returns immediately with batch identifier
2. **Background Processing**: File processing happens asynchronously in a separate thread
3. **Event Notification**: Raises an event when processing completes
4. **Same Processing Logic**: Uses the same processing logic as the synchronous version
5. **Error Reporting**: Errors during processing are reported via the completion event

## Limitations

1. **No Immediate Results**: Cannot get processing results immediately
2. **Event Dependency**: Requires event handling workflow to receive results
3. **No Progress Updates**: No intermediate progress notifications
4. **Same File Constraints**: Subject to same file format and size limitations

## Best Practices

### 1. Use for Large Files

Use async loading for files with >10,000 rows or >5MB size:

```
Small files (<10,000 rows): Use synchronous version
Large files (>10,000 rows): Use async version
```

### 2. Implement Event Handlers

Always create a workflow with [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) to handle completion.

### 3. Use Unique Batch Identifiers

Generate unique batch identifiers to avoid conflicts:

```
BATCH-{PROCESS}-{TIMESTAMP}-{SEQUENCE}
```

### 4. Monitor Long-Running Operations

For very large files, implement timeout handling in your event workflow.

### 5. Handle Both Success and Failure

Implement logic to handle Success, Partial, and Failure results in your event handler.

## Common Use Cases

### 1. Large Data Import

```
Scenario: Import 100,000 employee records from Excel
Action: Start async load and continue workflow
Result: Receive notification when load completes
```

### 2. Batch Processing

```
Scenario: Process multiple large Excel files
Action: Start async loads for each file with unique batch IDs
Result: Handle completion events as each file finishes
```

### 3. User-Initiated Uploads

```
Scenario: User uploads large file through web interface
Action: Start async load and show "processing" message
Result: Notify user when processing completes
```

## Related Catalog Requests

- [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) - Synchronous version
- [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) - Event handler for completion
- [Delete All](/pages/DeleteAll.md) - Remove loaded data by batch ID

## Technical Implementation

### Helper Class

- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `LoadArea`
- **Method**: `loadExcelSheetIntoTableAsync(...)`

### Processing Flow

1. Validate input parameters
2. Return immediate response with Batch Identifier
3. Start background thread for processing
4. Execute synchronous load logic in background
5. Capture results (Success/Partial/Failure)
6. Raise event with Batch Identifier and results
7. Event handler receives notification

### Thread Management

- **Background Thread**: Processing happens in a separate thread
- **Thread Locals**: Thread-local variables are copied to background thread
- **Error Handling**: Exceptions in background thread are caught and reported via event

## Troubleshooting

### Issue: Event Never Received

**Cause**: Event handler not configured or batch identifier mismatch

**Solution**:

1. Verify [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) is configured
2. Ensure Batch Identifier matches exactly (case-sensitive)
3. Check extension logs for processing errors

### Issue: Processing Takes Too Long

**Cause**: Very large file or slow database

**Solution**:

1. Check file size and row count
2. Monitor database performance
3. Consider breaking file into smaller chunks
4. Increase database connection pool size

### Issue: Background Processing Fails Silently

**Cause**: Exception in background thread

**Solution**:

1. Check extension logs for error messages
2. Verify database connection is still valid
3. Ensure table and columns exist
4. Check database permissions

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) - Synchronous version
- [When Load Excel Sheet Completes](/pages/WhenLoadExcelSheetCompletes.md) - Event handler

