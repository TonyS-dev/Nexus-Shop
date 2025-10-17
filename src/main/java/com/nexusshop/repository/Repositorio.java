package com.nexusshop.repository;

import com.nexusshop.exceptions.PersistenciaException;
import com.nexusshop.exceptions.DuplicadoException;
import java.util.List;

/**
 * Generic repository interface for CRUD operations.
 * Provides abstraction for data access layer (Interface Segregation Principle).
 * 
 * This interface defines the contract for the Data Access Layer.
 * All database operations are performed through this interface,
 * ensuring loose coupling between layers.
 * 
 * @param <T> Entity type
 * @author Nexus-Shop Team
 * @version 4.0
 * @since 2024-10-06
 */
public interface Repositorio<T> {
    
    /**
     * Creates a new entity in the database.
     * 
     * @param entity Entity to create
     * @return Created entity with generated ID
     * @throws PersistenciaException if database operation fails
     * @throws DuplicadoException if entity already exists
     */
    T crear(T entity) throws PersistenciaException, DuplicadoException;
    
    /**
     * Finds an entity by its ID.
     * 
     * @param id Entity ID
     * @return Entity if found, null otherwise
     * @throws PersistenciaException if database operation fails
     */
    T buscarPorId(int id) throws PersistenciaException;
    
    /**
     * Retrieves all entities.
     * 
     * @return List of all entities
     * @throws PersistenciaException if database operation fails
     */
    List<T> buscarTodos() throws PersistenciaException;
    
    /**
     * Updates an existing entity.
     * 
     * @param entity Entity with updated data
     * @return true if update was successful
     * @throws PersistenciaException if database operation fails
     * @throws DuplicadoException if update violates unique constraints
     */
    boolean actualizar(T entity) throws PersistenciaException, DuplicadoException;
    
    /**
     * Deletes an entity by its ID.
     * 
     * @param id Entity ID to delete
     * @return true if deletion was successful
     * @throws PersistenciaException if database operation fails
     */
    boolean eliminar(int id) throws PersistenciaException;
}
