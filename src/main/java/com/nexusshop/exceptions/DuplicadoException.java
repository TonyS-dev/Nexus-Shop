package com.nexusshop.exceptions;

/**
 * Exception thrown when attempting to create a duplicate record.
 * Typically occurs when trying to insert a product with an existing name.
 * 
 * This exception is thrown by the Service layer when business rules
 * detect a duplicate entry violation.
 * 
 * @author Nexus-Shop Team
 * @version 4.0
 * @since 2024-10-06
 */
public class DuplicadoException extends Exception {
    
    /**
     * Constructs a new exception with the specified detail message.
     * 
     * @param message The detail message
     */
    public DuplicadoException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new exception with the specified detail message and cause.
     * 
     * @param message The detail message
     * @param cause The cause
     */
    public DuplicadoException(String message, Throwable cause) {
        super(message, cause);
    }
}
