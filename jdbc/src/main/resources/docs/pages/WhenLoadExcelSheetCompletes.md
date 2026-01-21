# When Load Excel Sheet Completes

## Overview

Event-based catalog request that waits for an asynchronous Excel load operation to complete. This is used in conjunction with [Load Excel Sheet Into Table Async](LoadExcelSheetIntoTableAsync.md) to receive notification and results when background processing finishes.

## Request Details

- **Area**: Load
- **Type**: WAIT_FOR_EVENT
- **Retry Support**: N/A (Event-driven)

## Input Parameters

| Parameter Name | Type | Required | Description | Example |
|----------------|------|----------|-------------|---------|
| eventName | Text | Yes | The event name (automatically provided by Krista) | `BATCH-2024-001` |
| eventData | FreeForm | Yes | The event data (automatically provided by Krista) | See below |
| Batch Identifier | Identifier | Yes | The batch identifier to wait for | `BATCH-2024-001` |

### Parameter Details

#### eventName
Automatically provided by the Krista event system. Contains the batch identifier of the completed load operation.

#### eventData
Automatically provided by the Krista event system. Contains the results of the load operation.

#### Batch Identifier
The batch identifier you want to wait for. Must match the Batch Identifier used in [Load Excel Sheet Into Table Async](LoadExcelSheetIntoTableAsync.md).

## Output Parameters

| Parameter Name | Type | Description |
|----------------|------|-------------|
| Result | PickOne | Result status: `Success`, `Partial`, or `Failure` |
| Message | Paragraph | Detailed message with processing statistics |
| Failed Records | Array | List of failed records with row numbers and error reasons |

### Output Details

The output parameters are identical to [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md#output-parameters).

## Validation Rules

| Validation | Description | Error Type |
|------------|-------------|------------|
| Event Name Match | eventName must equal Batch Identifier | LOGIC_ERROR |

## Error Handling

### Logic Errors (LOGIC_ERROR)

**Cause**: Event name doesn't match the Batch Identifier

**Error Message**: "Ignoring event"

**Resolution**: This is expected behavior. The catalog request ignores events that don't match the specified Batch Identifier.

### Event Data Errors

If the async load operation fails, the event data will contain:
```json
{
  "Result": "Failure",
  "Message": "Exception occurred during loading of table data. {error details}",
  "Failed Records": []
}
```

## Usage Examples

### Example 1: Wait for Successful Load

**Workflow Setup**:
1. Call [Load Excel Sheet Into Table Async](/pages/LoadExcelSheetIntoTableAsync.md) with Batch Identifier `BATCH-2024-001`
2. Use "When Load Excel Sheet Completes" with same Batch Identifier
3. Process the results when event is received

**Input** (automatically provided):
```json
{
  "eventName": "BATCH-2024-001",
  "eventData": {
    "Result": "Success",
    "Message": "Successfully loaded 50000 records in 45.2 seconds.\n\nProcessing Statistics:\n- Total Rows: 50000\n- Successful: 50000\n- Failed: 0\n- Batch ID: BATCH-2024-001",
    "Failed Records": []
  },
  "Batch Identifier": "BATCH-2024-001"
}
```

**Output**:
```json
{
  "Result": "Success",
  "Message": "Successfully loaded 50000 records in 45.2 seconds.\n\nProcessing Statistics:\n- Total Rows: 50000\n- Successful: 50000\n- Failed: 0\n- Batch ID: BATCH-2024-001",
  "Failed Records": []
}
```

### Example 2: Handle Partial Success

**Output**:
```json
{
  "Result": "Partial",
  "Message": "Loaded 49850 of 50000 records in 47.5 seconds.\n\nProcessing Statistics:\n- Total Rows: 50000\n- Successful: 49850\n- Failed: 150\n- Batch ID: BATCH-2024-001",
  "Failed Records": [
    {"Row Number": 1523, "Reason": "Duplicate key violation for employee_id"},
    {"Row Number": 3456, "Reason": "Invalid date format in column 'hire_date'"},
    {"Row Number": 7890, "Reason": "Foreign key constraint violation"}
  ]
}
```

### Example 3: Handle Complete Failure

**Output**:
```json
{
  "Result": "Failure",
  "Message": "Exception occurred during loading of table data. Table 'employees' does not exist",
  "Failed Records": []
}
```

## Business Rules

1. **Event Correlation**: Only triggers when eventName matches Batch Identifier
2. **Single Trigger**: Triggers once per matching event
3. **Result Passthrough**: Passes through the results from the async load operation
4. **Error Propagation**: Errors from async processing are included in the event data

## Limitations

1. **Event Dependency**: Requires the async load to raise an event
2. **No Timeout**: No built-in timeout mechanism (implement in workflow if needed)
3. **Single Batch**: Can only wait for one batch identifier at a time
4. **No Progress Updates**: Only notified when processing completes

## Best Practices

### 1. Use Unique Batch Identifiers
Ensure each async load has a unique batch identifier to avoid event conflicts.

### 2. Implement Result Handling
Create workflow logic to handle all three result types:
```
- Success: Continue with next steps
- Partial: Log failed records and decide whether to continue
- Failure: Implement error handling and retry logic
```

### 3. Process Failed Records
If Result is "Partial", process the Failed Records array:
```
- Log failed records for review
- Retry failed records if appropriate
- Notify administrators of data quality issues
```

### 4. Add Timeout Handling
Implement workflow-level timeout to handle cases where the event never arrives:
```
- Set a reasonable timeout (e.g., 5 minutes for large files)
- Check processing status if timeout occurs
- Implement fallback logic
```

### 5. Log Batch Identifiers
Log batch identifiers for troubleshooting and audit purposes.

## Common Use Cases

### 1. Large File Processing
```
Scenario: Process 100,000 record Excel file
Action: Start async load, wait for completion event
Result: Receive notification with processing results
```

### 2. Multi-File Batch Processing
```
Scenario: Process multiple Excel files in parallel
Action: Start multiple async loads with unique batch IDs
Result: Handle completion events as each file finishes
```

### 3. User Notification
```
Scenario: Notify user when their uploaded file is processed
Action: Wait for completion event, send notification
Result: User receives email/notification with results
```

## Related Catalog Requests

- [Load Excel Sheet Into Table Async](/pages/LoadExcelSheetIntoTableAsync.md) - Starts the async load
- [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) - Synchronous version
- [Delete All](/pages/DeleteAll.md) - Remove loaded data if needed

## Technical Implementation

### Helper Class
- **Package**: `com.krista.extensions.database.jdbc.catalog`
- **Class**: `LoadArea`
- **Method**: `whenLoadExcelSheetCompletes(String eventName, FreeForm eventData, String batchIdentifier)`

### Processing Flow
1. Receive event from Krista event system
2. Compare eventName with Batch Identifier
3. If match: Return event data as response
4. If no match: Throw exception to ignore event

### Event Correlation
The catalog request uses a simple correlation mechanism:

## Troubleshooting

### Issue: Event Never Received

**Cause**: Async load hasn't completed or failed to raise event

**Solution**:
1. Check extension logs for async processing errors
2. Verify Batch Identifier matches exactly (case-sensitive)
3. Ensure async load was started successfully
4. Check if background thread encountered an exception

### Issue: Wrong Event Received

**Cause**: Multiple async loads with similar batch identifiers

**Solution**:
1. Use more unique batch identifiers
2. Include timestamps or UUIDs in batch identifiers
3. Verify the correct batch identifier is being used

### Issue: Event Ignored

**Cause**: Batch Identifier doesn't match eventName

**Solution**:
1. Verify Batch Identifier spelling and case
2. Check that the same identifier was used in async load
3. Review workflow configuration

### Issue: Incomplete Results

**Cause**: Event data doesn't contain expected fields

**Solution**:
1. Check extension logs for async processing errors
2. Verify the async load completed successfully
3. Review event data structure in logs

## See Also

- [Extension Configuration](/pages/ExtensionConfiguration.md) - Configure database connection
- [Load Excel Sheet Into Table Async](/pages/LoadExcelSheetIntoTableAsync.md) - Start async load
- [Load Excel Sheet Into Table](/pages/LoadExcelSheetIntoTable.md) - Synchronous alternative

