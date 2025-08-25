# Java Logging Demo

A comprehensive Java application demonstrating logging best practices using SLF4J and Logback.

## Features

- **Multiple Logging Levels**: TRACE, DEBUG, INFO, WARN, ERROR
- **Structured Logging**: Using parameters and MDC (Mapped Diagnostic Context)
- **Asynchronous Logging**: For better performance
- **File Rotation**: Automatic log file management
- **Privacy Protection**: Masking sensitive data in logs
- **Error Handling**: Proper exception logging with stack traces

## Project Structure

```
java-logging-demo/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/example/logging/
│       │       ├── LoggingDemoApp.java     # Main application
│       │       └── UserService.java       # Service layer example
│       └── resources/
│           └── logback.xml                # Logging configuration
├── logs/                                  # Log files (created at runtime)
├── pom.xml                               # Maven configuration
└── README.md                             # This file
```

## Prerequisites

- Java 11 or higher
- Maven 3.6 or higher

## Building and Running

### 1. Compile the project
```bash
mvn clean compile
```

### 2. Run the application
```bash
mvn exec:java
```

### Alternative: Run with Maven
```bash
mvn clean compile exec:java
```

### 3. Check the logs
- Console output: View in terminal
- File logs: Check `logs/application.log`

## Logging Configuration

The `logback.xml` file contains:
- **Console Appender**: Logs to console with timestamp and thread info
- **File Appender**: Logs to rotating files in `logs/` directory
- **Async Appender**: Improves performance for high-volume logging
- **Different log levels**: Configure what gets logged where

## Best Practices Demonstrated

1. **Use SLF4J API**: Framework-independent logging
2. **Meaningful Messages**: Clear, informative log messages
3. **Parameterized Logging**: Using `{}` placeholders for efficiency
4. **Appropriate Levels**: Using correct log levels for different situations
5. **Privacy Protection**: Masking sensitive data like emails
6. **Exception Logging**: Including stack traces with error logs
7. **Structured Data**: Using MDC for request/user context
8. **Asynchronous Logging**: Better performance for I/O operations

## Log Levels Explained

- **TRACE**: Very detailed information, typically only when diagnosing problems
- **DEBUG**: Debug information, typically only enabled during development
- **INFO**: General information about application flow
- **WARN**: Potentially harmful situations
- **ERROR**: Error events that might still allow the application to continue

## Customization

- Modify `logback.xml` to change log patterns, file locations, or levels
- Adjust log levels per package in the configuration
- Add more appenders (email, database, etc.) as needed

## Example Output

```
2025-08-25 13:52:01.234 [main] INFO  c.e.logging.LoggingDemoApp - ========== Java Logging Demo Application Started ==========
2025-08-25 13:52:01.235 [main] DEBUG c.e.logging.LoggingDemoApp - This is a DEBUG message - debugging information  
2025-08-25 13:52:01.236 [main] INFO  c.e.logging.LoggingDemoApp - User operation started: userId=user123, operation=login
2025-08-25 13:52:01.237 [main] ERROR c.e.logging.LoggingDemoApp - Business logic error occurred: errorCode=INSUFFICIENT_BALANCE, message=User account has insufficient balance
```
