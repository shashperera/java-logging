package com.example.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Service class demonstrating logging in different layers
 */
public class UserService {
    private static final Logger logger = LoggerFactory.getLogger(UserService.class);
    
    public void createUser(String userId, String email) {
        logger.info("Creating new user: userId={}, email={}", userId, maskEmail(email));
        
        try {
            validateUser(userId, email);
            saveUser(userId, email);
            logger.info("User created successfully: userId={}", userId);
        } catch (Exception e) {
            logger.error("Failed to create user: userId={}, error={}", userId, e.getMessage(), e);
            throw e;
        }
    }
    
    private void validateUser(String userId, String email) {
        logger.debug("Validating user data: userId={}", userId);
        
        if (userId == null || userId.trim().isEmpty()) {
            logger.warn("User validation failed: userId is empty");
            throw new IllegalArgumentException("User ID cannot be empty");
        }
        
        if (email == null || !email.contains("@")) {
            logger.warn("User validation failed: invalid email format, userId={}", userId);
            throw new IllegalArgumentException("Invalid email format");
        }
        
        logger.debug("User validation passed: userId={}", userId);
    }
    
    private void saveUser(String userId, String email) {
        logger.debug("Saving user to database: userId={}", userId);
        
        // Simulate database save
        try {
            Thread.sleep(50); // Simulate database operation
            logger.trace("Database save operation completed: userId={}", userId);
        } catch (InterruptedException e) {
            logger.error("Database save interrupted: userId={}", userId, e);
            Thread.currentThread().interrupt();
            throw new RuntimeException("Failed to save user", e);
        }
    }
    
    /**
     * Masks email for privacy in logs
     * Example: john.doe@example.com -> j***@example.com
     */
    private String maskEmail(String email) {
        if (email == null || email.length() <= 3) {
            return "***";
        }
        
        int atIndex = email.indexOf('@');
        if (atIndex <= 1) {
            return "***";
        }
        
        return email.charAt(0) + "***" + email.substring(atIndex);
    }
}
