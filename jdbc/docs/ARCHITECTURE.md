# JDBC Extension Architecture

## Overview

| Property | Value |
|----------|-------|
| Extension Name | JDBC |
| Version | 1.0.2 |
| Java Version | Java 21 |
| Domain | Data Storage (Essentials) |
| Package | com.krista.extensions.database.jdbc |

## High-Level Architecture Diagram

```mermaid
flowchart TB
    subgraph "Layer 1: Extension Entry Point"
        EXT[JdbcExtension]
        ATTR[JdbcAttributes]
    end
    
    subgraph "Layer 2: Catalog Area Layer"
        QA[QueryArea]
        LA[LoadArea]
        DA[DeleteArea]
    end
    
    subgraph "Layer 3: Service/Utility Layer"
        LAU[LoadAreaUtils]
        SU[SqlUtils]
        EHU[ErrorHandlingUtils]
        CU[ConnectionUtils]
        PM[PerformanceMonitor]
    end
    
    subgraph "Layer 4: Data Access Layer"
        JCM[JdbcConnectionManager]
        CPM[ConnectionPoolManager]
        DW[DatabaseWriter]
        DV[DatabaseValidator]
        SER[StreamingExcelReader]
        XP[XlsParser/XlsReader]
    end
    
    subgraph "Layer 5: Model Layer"
        CM[ColumnMapping]
        LR[LoadResult]
        CR[ChunkResult]
        ER[ExcelRow]
    end
    
    subgraph "External Systems"
        DB[(Database)]
        FS[File System]
    end
    
    EXT --> ATTR
    EXT --> JCM
    
    QA --> JCM
    LA --> LAU
    LA --> SER
    LA --> XP
    DA --> JCM
    
    LAU --> DW
    LAU --> JCM
    LAU --> EHU
    
    DW --> DV
    DW --> CM
    DW --> LR
    DW --> CR
    
    SER --> ER
    XP --> ER
    
    JCM --> CPM
    CPM --> DB
    DW --> DB
    
    SER --> FS
    XP --> FS
```

## Layer 1: Extension Entry Point

### Components

```mermaid
classDiagram
    class JdbcExtension {
        -Invoker invoker
        -JdbcAttributes jdbcAttributes
        -JdbcConnectionManager connectionManager
        +customTabs() Map
        +validateConnection(Map) void
        +testConnection() void
        +attributesUpdated(Map, Map) void
        +onInvokerLoad() void
        +onInvokerUnload() void
    }
    
    class JdbcAttributes {
        -String driverJar
        -String driverClass
        -String jdbcUrl
        -String username
        -String password
        -String connectionParams
        +create(Invoker, Map) JdbcAttributes
        +update(Map) void
        +isValid() boolean
        +getValidationError() String
        +parseConnectionParams() Map
        +getMaskedJdbcUrl() String
    }
    
    JdbcExtension --> JdbcAttributes
```

### Configuration Attributes

| Attribute | Type | Required | Description |
|-----------|------|----------|-------------|
| DRIVER_JAR | File | Yes | JDBC driver JAR file (supports ZIP) |
| DRIVER_CLASS | Text | Yes | Fully qualified driver class name |
| JDBC_URL | Text | Yes | JDBC connection URL |
| USERNAME | Text | Yes | Database username |
| PASSWORD | Text (Secured) | Yes | Database password |
| CONNECTION_PARAMS | Text | No | Additional connection parameters |

## Layer 2: Catalog Area Layer

### Catalog Areas Overview

```mermaid
classDiagram
    class QueryArea {
        <<CatalogArea>>
        +queryForEntities(String sQL) ExtensionResponse
        +queryForListOfText(String sQL) ExtensionResponse
        +queryForSingleValue(String sQL) ExtensionResponse
        +queryTable(String tableName) ExtensionResponse
        -isValidQuerySQL(String sql) boolean
    }
    
    class LoadArea {
        <<CatalogArea>>
        +getMappingForTesting(String sheetName) ExtensionResponse
        +loadExcelSheetIntoTable(...) ExtensionResponse
        +loadExcelSheetIntoTableAsync(...) ExtensionResponse
        +whenLoadExcelSheetCompletes(...) ExtensionResponse
    }
    
    class DeleteArea {
        <<CatalogArea>>
        +deleteAll(String tableName) ExtensionResponse
        +executeDelete(String sQL) ExtensionResponse
        -isValidTableName(String name) boolean
    }
```

### Catalog Requests Summary

| Area | Request | Type | Request ID |
|------|---------|------|------------|
| Query | Query For Entities | QUERY_SYSTEM | localDomainRequest_d11fa2a5-6925-4395-8813-2c13ba1e6989 |
| Query | Query For List of Text | QUERY_SYSTEM | localDomainRequest_3e1431b3-fefa-4e6a-b2a9-68f5860cf309 |
| Query | Query For Single Value | QUERY_SYSTEM | localDomainRequest_b44b4d26-87ab-44d5-b141-d328e91bb937 |
| Query | Query Table | QUERY_SYSTEM | localDomainRequest_e2cff3fe-cb65-4aa0-a2a2-bfd93234ad18 |
| Load | Get Mapping for Testing | CHANGE_SYSTEM | localDomainRequest_89bc01b5-efb8-4f79-94a1-38f2d9fccc34 |
| Load | Load Excel Sheet into Table | CHANGE_SYSTEM | localDomainRequest_6d4d6ce2-e61e-4fe4-84cd-e8488f279f6d |
| Load | Load Excel Sheet into Table Async | CHANGE_SYSTEM | localDomainRequest_b9cf52e4-c1ea-4164-9cff-cf66f8ea0e38 |
| Load | When Load Excel Sheet Completes | WAIT_FOR_EVENT | localDomainRequest_69721d45-0cd6-4815-ac9e-43fc9b2789c1 |
| Delete | Delete All | CHANGE_SYSTEM | localDomainRequest_2bbc973e-e357-4257-bb09-f698294df845 |
| Delete | Execute Delete | CHANGE_SYSTEM | localDomainRequest_6dbc0a87-3e51-4b2c-8a25-a3a1df354df4 |

## Layer 3: Service/Utility Layer

### Utility Components

```mermaid
classDiagram
    class LoadAreaUtils {
        +validateInputs(File, String, String, List) void
        +generateLoadIdentifier() String
        +parseColumnMappings(List) List~ColumnMapping~
        +getConnectionFromExtensionConfig(...) Connection
        +estimateFileSize(File, int) long
        +getFileExtension(String) String
        +processLargeFileWithStreaming(...) ExtensionResponse
        +processXlsFile(...) ExtensionResponse
        +processChunk(...) ChunkResult
        +isConnectionValid(Connection) boolean
    }
    
    class ErrorHandlingUtils {
        +isRetryableException(Exception) boolean
        +isConnectionError(Exception) boolean
        +categorizeError(Exception) String
        +createErrorResponse(Exception, String) ExtensionResponse
        +logError(Logger, String, Exception) void
        +logRetryAttempt(...) void
        +shouldFailImmediately(Exception) boolean
        +getRetryDelay(int) long
    }
    
    class PerformanceMonitor {
        +getMemoryUsageInfo() String
        +logPerformanceMetrics(...) void
    }
    
    class ConnectionUtils {
        +closeConnectionSafely(Connection, String, Logger) void
    }
```

## Layer 4: Data Access Layer

### Connection Management

```mermaid
classDiagram
    class JdbcConnectionManager {
        -Map~String,Driver~ driverCache
        -Map~String,URLClassLoader~ classLoaderCache
        +testConnection(JdbcAttributes) void
        +getConnection(JdbcAttributes) Connection
        +loadDriver(JdbcAttributes) Driver
        +downloadDriverJar(File) File
        +clearCache() void
        +cleanup() void
        -buildConnectionErrorMessage(Exception) String
    }
    
    class ConnectionPoolManager {
        -Map~String,HikariDataSource~ pools
        +getConnection(...) Connection
        +createDataSource(...) HikariDataSource
        +closeAllPools() void
        +getPoolStats(String) Map
    }
    
    class DriverDataSource {
        <<DataSource>>
        -Driver driver
        -String url
        -Properties properties
        +getConnection() Connection
    }
    
    JdbcConnectionManager --> ConnectionPoolManager
    ConnectionPoolManager --> DriverDataSource
```

### Connection Pool Configuration

| Setting | Value | Description |
|---------|-------|-------------|
| MIN_IDLE_CONNECTIONS | 2 | Minimum idle connections |
| MAX_POOL_SIZE | 10 | Maximum pool size |
| CONNECTION_TIMEOUT_MS | 30,000 | Connection timeout |
| VALIDATION_TIMEOUT_MS | 5,000 | Validation timeout |
| MAX_LIFETIME_MS | 1,800,000 | Maximum connection lifetime (30 min) |
| IDLE_TIMEOUT_MS | 600,000 | Idle timeout (10 min) |

### Database Writer

```mermaid
classDiagram
    class DatabaseWriter {
        +writeBulkData(List~ExcelRow~, String, List~ColumnMapping~, String, String, Connection) LoadResult
        -buildInsertSQL(...) String
        -sanitizeIdentifier(String) String
        -isValidInt(String) boolean
        -isValidDecimal(String, int, int) boolean
        -isValidDate(String) boolean
        -parseValidDate(String) LocalDate
    }
    
    class SimpleBulkRecord {
        <<ISQLServerBulkRecord>>
        -List~ExcelRow~ rows
        -List~ColumnMapping~ mappings
        +getColumnOrdinals() Set
        +getColumnName(int) String
        +getColumnType(int) int
        +getRowData() Object[]
        +next() boolean
    }
    
    class DatabaseValidator {
        +validateTableAndColumns(Connection, String, List) void
        +hasLoadIdentifierColumn(Connection, String, String) boolean
        +validateBatchIdColumn(Connection, String, String) void
        +tableExists(Connection, String) boolean
        +getTableColumns(Connection, String) List
        +sanitizeIdentifier(String) String
    }
    
    DatabaseWriter --> SimpleBulkRecord
    DatabaseWriter --> DatabaseValidator
```

### Bulk Copy Configuration

| Setting | Value | Description |
|---------|-------|-------------|
| Batch Size | 2,000 | Records per batch |
| Timeout | 180 seconds | Bulk copy timeout |
| Table Lock | Enabled | Lock table during copy |
| Check Constraints | Disabled | Skip constraint checking |
| Fire Triggers | Disabled | Skip trigger execution |

## Layer 5: Model Layer

```mermaid
classDiagram
    class ColumnMapping {
        -String excelColumnIndex
        -String tableColumnName
        -String dataType
        +getColumnIndex() int
        +columnLetterToIndex(String) int
        +indexToColumnLetter(int) String
        +getBaseDataType() String
    }
    
    class LoadResult {
        -String result
        -String message
        -List~Map~ failedRecords
        -int totalRecords
        -int successfulRecords
        -String loadIdentifier
        -int totalChunks
        -int processedChunks
        -List~ChunkResult~ chunkResults
        +addFailedRecord(int, String) void
        +setFinalStatus() void
        +toExtensionResponse() ExtensionResponse
        +addChunkResult(ChunkResult) void
    }
    
    class ChunkResult {
        -int chunkNumber
        -int startRow
        -int endRow
        -String loadIdentifier
        -int totalRecords
        -int successfulRecords
        -List~String~ errors
        +isSuccess() boolean
        +isPartial() boolean
        +addError(String) void
        +setFinalCounts(int, int) void
        +setFinalStatus() void
    }
    
    class ExcelRow {
        -int rowNumber
        -Map~Integer,Object~ cells
        +getRowNumber() int
        +getCellValue(int) Object
        +setCellValue(int, Object) void
    }
    
    LoadResult --> ChunkResult
```

## Data Flow Diagrams

### Excel Load Flow

```mermaid
sequenceDiagram
    participant Client
    participant LoadArea
    participant LoadAreaUtils
    participant StreamingExcelReader
    participant DatabaseWriter
    participant Database
    
    Client->>LoadArea: loadExcelSheetIntoTable(file, sheet, table, mapping)
    LoadArea->>LoadAreaUtils: validateInputs()
    LoadArea->>LoadAreaUtils: parseColumnMappings()
    LoadArea->>LoadAreaUtils: estimateFileSize()
    
    alt Large File (> 10K rows)
        LoadArea->>LoadAreaUtils: processLargeFileWithStreaming()
        LoadAreaUtils->>StreamingExcelReader: streamExcelFile()
        loop For each chunk
            StreamingExcelReader-->>LoadAreaUtils: chunk of ExcelRows
            LoadAreaUtils->>LoadAreaUtils: processChunk()
            LoadAreaUtils->>DatabaseWriter: writeBulkData()
            DatabaseWriter->>Database: Bulk Insert
            Database-->>DatabaseWriter: Result
            DatabaseWriter-->>LoadAreaUtils: ChunkResult
        end
    else Small File
        LoadArea->>StreamingExcelReader: readAllRows()
        StreamingExcelReader-->>LoadArea: List<ExcelRow>
        LoadArea->>DatabaseWriter: writeBulkData()
        DatabaseWriter->>Database: Bulk Insert
        Database-->>DatabaseWriter: Result
    end
    
    LoadArea-->>Client: LoadResult
```

### Query Execution Flow

```mermaid
sequenceDiagram
    participant Client
    participant QueryArea
    participant JdbcConnectionManager
    participant ConnectionPoolManager
    participant Database
    
    Client->>QueryArea: queryForEntities(sql)
    QueryArea->>QueryArea: isValidQuerySQL(sql)
    
    alt Invalid SQL
        QueryArea-->>Client: Error Response
    else Valid SQL
        QueryArea->>JdbcConnectionManager: getConnection()
        JdbcConnectionManager->>ConnectionPoolManager: getConnection()
        ConnectionPoolManager-->>JdbcConnectionManager: Connection
        JdbcConnectionManager-->>QueryArea: Connection
        
        QueryArea->>Database: executeQuery(sql)
        Database-->>QueryArea: ResultSet
        
        QueryArea->>QueryArea: mapResultsToEntities()
        QueryArea->>ConnectionPoolManager: returnConnection()
        QueryArea-->>Client: List<Composite>
    end
```

## Performance Limitations

### File Processing Limits

| Limit | Value | Impact |
|-------|-------|--------|
| Maximum File Size | 50 MB | Files exceeding limit are rejected |
| Small File Threshold | < 10,000 rows | Standard in-memory processing |
| Large File Threshold | > 100,000 rows | Streaming mode required |

### Chunk Size Configuration

| Chunk Size | Rows | Use Case |
|------------|------|----------|
| Memory Conservative | 1,000 | Critical memory situations |
| Small | 2,000 | Memory-constrained environments |
| Default | 5,000 | Standard processing |
| Large | 8,000 | High-memory environments |
| Maximum | 10,000 | Maximum allowed |

### Memory Thresholds

| Threshold | Value | Action |
|-----------|-------|--------|
| Low Memory | 40% | Can increase chunk size |
| High Memory | 80% | Reduce chunk size |
| Critical Memory | > 80% | Use minimum chunk size |

### Timeout Configuration

| Operation | Timeout | Description |
|-----------|---------|-------------|
| Connection | 30 seconds | Database connection establishment |
| Query | 60 seconds | SQL query execution |
| Validation | 5 seconds | Connection validation |
| Bulk Copy | 180 seconds | Bulk copy operation |

## Error Scenarios

### Error Handling Flow

```mermaid
flowchart TB
    subgraph "Error Detection"
        E1[Exception Thrown]
        E2{Categorize Error}
    end
    
    subgraph "Error Categories"
        C1[CONNECTION]
        C2[SQL]
        C3[VALIDATION]
        C4[TIMEOUT]
        C5[PERMISSION]
        C6[FILE]
        C7[MEMORY]
        C8[GENERAL]
    end
    
    subgraph "Error Handling"
        H1{Is Retryable?}
        H2[Retry with Backoff]
        H3[Fail Immediately]
        H4[Log Error]
        H5[Create Error Response]
    end
    
    E1 --> E2
    E2 --> C1
    E2 --> C2
    E2 --> C3
    E2 --> C4
    E2 --> C5
    E2 --> C6
    E2 --> C7
    E2 --> C8
    
    C1 --> H1
    C4 --> H1
    C2 --> H3
    C3 --> H3
    C5 --> H3
    C6 --> H3
    C7 --> H3
    C8 --> H3
    
    H1 -->|Yes| H2
    H1 -->|No| H3
    H2 -->|Max Retries| H3
    H2 -->|Success| H5
    H3 --> H4
    H4 --> H5
```

### Error Categories

| Category | Retryable | Examples |
|----------|-----------|----------|
| CONNECTION | Yes | Connection refused, network timeout, connection reset |
| SQL | No | Syntax error, invalid table/column, constraint violation |
| VALIDATION | No | Invalid input, missing required field, format error |
| TIMEOUT | Yes | Query timeout, connection timeout |
| PERMISSION | No | Access denied, insufficient privileges |
| FILE | No | File not found, unsupported format, corrupted file |
| MEMORY | No | Out of memory, heap space exhausted |
| GENERAL | No | Unexpected errors |

### Retry Configuration

| Setting | Value | Description |
|---------|-------|-------------|
| Maximum Retries | 3 | Maximum retry attempts |
| Initial Delay | 1,000 ms | First retry delay |
| Backoff Strategy | Exponential | Delay doubles each retry |
| Retry Delay Formula | `baseDelay * 2^(attempt-1)` | Exponential backoff |

### Common Error Scenarios

```mermaid
flowchart LR
    subgraph "Connection Errors"
        CE1[Invalid URL] --> CE1R[Verify JDBC URL format]
        CE2[Auth Failed] --> CE2R[Check credentials]
        CE3[Driver Missing] --> CE3R[Upload driver JAR]
        CE4[Pool Exhausted] --> CE4R[Wait or increase pool]
    end
    
    subgraph "Query Errors"
        QE1[Blocked SQL] --> QE1R[Use SELECT only]
        QE2[Table Not Found] --> QE2R[Verify table name]
        QE3[Type Mismatch] --> QE3R[Check column types]
    end
    
    subgraph "Load Errors"
        LE1[File Too Large] --> LE1R[Split file < 50MB]
        LE2[Sheet Not Found] --> LE2R[Check sheet name]
        LE3[Column Mismatch] --> LE3R[Verify mappings]
    end
```

## SQL Validation

### Blocked Operations

The following SQL operations are blocked in query requests:

- `DROP` - Prevents table/database deletion
- `DELETE` - Prevents data deletion (use DeleteArea)
- `INSERT` - Prevents data insertion (use LoadArea)
- `UPDATE` - Prevents data modification
- `ALTER` - Prevents schema changes
- `TRUNCATE` - Prevents table truncation
- `EXEC` / `EXECUTE` - Prevents stored procedure execution

### Table Name Validation

- Allowed characters: alphanumeric, underscore, dot
- SQL keywords are rejected
- Case-insensitive validation

## Technology Stack

| Technology | Purpose |
|------------|---------|
| Java 21 | Runtime environment |
| HK2 | Dependency injection |
| HikariCP | Connection pooling |
| Apache POI | Excel file processing |
| SQL Server Bulk Copy | High-performance data loading |
| SLF4J | Logging framework |
| Krista Extension Framework | Extension APIs |

## Package Structure

```
com.krista.extensions.database.jdbc/
├── JdbcExtension.java           # Layer 1: Extension entry point
├── JdbcAttributes.java          # Layer 1: Configuration
├── JdbcConnectionManager.java   # Layer 4: Connection management
├── Constants.java               # Shared constants
├── catalog/                     # Layer 2: Catalog areas
│   ├── QueryArea.java
│   ├── LoadArea.java
│   ├── LoadAreaUtils.java       # Layer 3: Utilities
│   ├── DeleteArea.java
│   └── extresp/
│       └── ExtensionResponseFactory.java
├── config/
│   └── ProcessingConstants.java # Configuration constants
├── excel/                       # Layer 4: Excel processing
│   ├── DatabaseValidator.java
│   ├── DatabaseWriter.java
│   ├── ExcelReader.java
│   ├── XlsParser.java
│   └── XlsReader.java
├── model/                       # Layer 5: Data models
│   ├── ColumnMapping.java
│   ├── LoadResult.java
│   ├── ChunkResult.java
│   └── ExcelRow.java
├── pool/
│   └── ConnectionPoolManager.java
├── streaming/
│   ├── StreamingExcelReader.java
│   └── StreamingConfig.java
└── utils/                       # Layer 3: Utilities
    ├── ErrorHandlingUtils.java
    ├── ConnectionUtils.java
    ├── SqlUtils.java
    ├── KristaMediaClient.java
    ├── PerformanceMonitor.java
    └── ZipJarExtractor.java
```

## Security Considerations

| Aspect | Implementation |
|--------|----------------|
| Credential Storage | Passwords stored securely, masked in logs |
| SQL Injection Prevention | Table name validation, SQL keyword filtering |
| Input Validation | All inputs validated before processing |
| Connection Security | Supports SSL/TLS via connection parameters |
| Driver Isolation | Custom class loaders for driver isolation |

