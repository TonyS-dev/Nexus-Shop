package com.nexusshop.exceptions;

/**
 * Exception thrown when invalid data is provided.
 * Examples: empty name, negative price, negative stock.
 * 
 * This is a checked exception that forces callers to handle validation errors.
 * 
 * @author Nexus-Shop Team
 * @version 4.0
 * @since 2024-10-06
 */
public class DatoInvalidoException extends Exception {
    
    /**
     * Constructs a new exception with the specified detail message.
     * 
     * @param message The detail message
     */
    public DatoInvalidoException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new exception with the specified detail message and cause.
     * 
     * @param message The detail message
     * @param cause The cause
     */
    public DatoInvalidoException(String message, Throwable cause) {
        super(message, cause);
    }
}
