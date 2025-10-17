package com.nexusshop.repository;

import com.nexusshop.domain.Producto;
import com.nexusshop.exceptions.PersistenciaException;
import java.util.List;

/**
 * Data Access Object interface for Producto entity.
 * Extends generic Repositorio with additional product-specific operations.
 * 
 * This interface represents the Data Access Layer for products,
 * isolating database operations from business logic.
 * 
 * @author Nexus-Shop Team
 * @version 4.0
 * @since 2024-10-06
 */
public interface ProductoDAO extends Repositorio<Producto> {
    
    /**
     * Searches for products by name (partial match with LIKE).
     * 
     * @param nombre Product name or partial name
     * @return List of matching products
     * @throws PersistenciaException if database operation fails
     */
    List<Producto> buscarPorNombre(String nombre) throws PersistenciaException;
    
    /**
     * Updates only the price of a product.
     * 
     * @param id Product ID
     * @param nuevoPrecio New price
     * @return true if update was successful
     * @throws PersistenciaException if database operation fails
     */
    boolean actualizarPrecio(int id, double nuevoPrecio) throws PersistenciaException;
    
    /**
     * Updates only the stock of a product.
     * 
     * @param id Product ID
     * @param nuevoStock New stock quantity
     * @return true if update was successful
     * @throws PersistenciaException if database operation fails
     */
    boolean actualizarStock(int id, int nuevoStock) throws PersistenciaException;
}
