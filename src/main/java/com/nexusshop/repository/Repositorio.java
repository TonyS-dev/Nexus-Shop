package com.nexusshop.repository;

import java.util.List;

/**
 * Generic repository interface for CRUD operations.
 * Provides abstraction for data access layer (Interface Segregation Principle).
 * 
 * @param <T> Entity type
 * @author Nexus-Shop Team
 * @version 3.0
 * @since 2024-09-29
 */
public interface Repositorio<T> {
    
    /**
     * Creates a new entity in the database.
     * 
     * @param entity Entity to create
     * @return Created entity with generated ID
     * @throws Exception if creation fails
     */
    T crear(T entity) throws Exception;
    
    /**
     * Finds an entity by its ID.
     * 
     * @param id Entity ID
     * @return Entity if found, null otherwise
     * @throws Exception if search fails
     */
    T buscarPorId(int id) throws Exception;
    
    /**
     * Retrieves all entities.
     * 
     * @return List of all entities
     * @throws Exception if retrieval fails
     */
    List<T> buscarTodos() throws Exception;
    
    /**
     * Updates an existing entity.
     * 
     * @param entity Entity with updated data
     * @return true if update was successful
     * @throws Exception if update fails
     */
    boolean actualizar(T entity) throws Exception;
    
    /**
     * Deletes an entity by its ID.
     * 
     * @param id Entity ID to delete
     * @return true if deletion was successful
     * @throws Exception if deletion fails
     */
    boolean eliminar(int id) throws Exception;
}
