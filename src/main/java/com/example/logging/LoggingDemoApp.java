package com.example.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

/**
 * Main application class demonstrating Java logging best practices
 */
public class LoggingDemoApp {
    private static final Logger logger = LoggerFactory.getLogger(LoggingDemoApp.class);
    
    public static void main(String[] args) {
        logger.info("========== Java Logging Demo Application Started ==========");
        
        try {
            // Set up MDC (Mapped Diagnostic Context) for request tracking
            MDC.put("requestId", "REQ-001");
            MDC.put("userId", "user123");
            
            LoggingDemoApp app = new LoggingDemoApp();
            app.demonstrateLoggingLevels();
            app.demonstrateUserOperations();
            app.demonstrateErrorHandling();
            
        } finally {
            // Clean up MDC
            MDC.clear();
            logger.info("========== Java Logging Demo Application Finished ==========");
        }
    }
    
    /**
     * Demonstrates different logging levels
     */
    private void demonstrateLoggingLevels() {
        logger.info("Starting logging level demonstration");
        
        // TRACE - Most detailed information
        logger.trace("This is a TRACE message - very detailed debugging info");
        
        // DEBUG - Debug information
        logger.debug("This is a DEBUG message - debugging information");
        
        // INFO - General information
        logger.info("This is an INFO message - general application flow");
        
        // WARN - Warning messages
        logger.warn("This is a WARN message - something unexpected happened");
        
        // ERROR - Error messages
        logger.error("This is an ERROR message - something went wrong");
        
        logger.info("Logging level demonstration completed");
    }
    
    /**
     * Demonstrates logging with parameters and user operations
     */
    private void demonstrateUserOperations() {
        String userId = "user123";
        String operation = "login";
        long startTime = System.currentTimeMillis();
        
        logger.info("User operation started: userId={}, operation={}", userId, operation);
        
        try {
            // Simulate some work
            Thread.sleep(100);
            
            // Log with multiple parameters
            String sessionId = "session456";
            String ipAddress = "192.168.1.1";
            logger.info("User operation in progress: userId={}, operation={}, sessionId={}, ipAddress={}", 
                       userId, operation, sessionId, ipAddress);
            
            // Simulate successful completion
            long duration = System.currentTimeMillis() - startTime;
            logger.info("User operation completed successfully: userId={}, operation={}, duration={}ms", 
                       userId, operation, duration);
                       
        } catch (InterruptedException e) {
            logger.error("User operation interrupted: userId={}, operation={}", userId, operation, e);
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Demonstrates error handling and exception logging
     */
    private void demonstrateErrorHandling() {
        logger.info("Starting error handling demonstration");
        
        try {
            // Simulate different types of errors
            simulateBusinessLogicError();
        } catch (BusinessException e) {
            logger.error("Business logic error occurred: errorCode={}, message={}", 
                        e.getErrorCode(), e.getMessage(), e);
        }
        
        try {
            simulateSystemError();
        } catch (Exception e) {
            logger.error("Unexpected system error occurred: {}", e.getMessage(), e);
        }
        
        logger.info("Error handling demonstration completed");
    }
    
    private void simulateBusinessLogicError() throws BusinessException {
        String userId = "user123";
        logger.debug("Validating user account: userId={}", userId);
        
        // Simulate business logic validation
        if (userId.equals("user123")) {
            logger.warn("Account validation failed: userId={}, reason=insufficient_balance", userId);
            throw new BusinessException("INSUFFICIENT_BALANCE", "User account has insufficient balance");
        }
    }
    
    private void simulateSystemError() {
        logger.debug("Attempting to connect to external service");
        
        // Simulate system error
        throw new RuntimeException("Database connection failed");
    }
}

/**
 * Custom business exception class
 */
class BusinessException extends Exception {
    private final String errorCode;
    
    public BusinessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    
    public String getErrorCode() {
        return errorCode;
    }
}
