package com.nexusshop.exceptions;

/**
 * Exception thrown when a database or persistence operation fails.
 * This exception encapsulates SQLException from the DAO layer,
 * preventing technical details from leaking to upper layers.
 * 
 * This exception is thrown by the DAO layer and propagated to Service.
 * 
 * @author Nexus-Shop Team
 * @version 4.0
 * @since 2024-10-06
 */
public class PersistenciaException extends Exception {
    
    /**
     * Constructs a new exception with the specified detail message.
     * 
     * @param message The detail message
     */
    public PersistenciaException(String message) {
        super(message);
    }
    
    /**
     * Constructs a new exception with the specified detail message and cause.
     * 
     * @param message The detail message
     * @param cause The cause (usually SQLException)
     */
    public PersistenciaException(String message, Throwable cause) {
        super(message, cause);
    }
}
