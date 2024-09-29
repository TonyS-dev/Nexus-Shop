package com.nexusshop.repository;

import com.nexusshop.domain.Producto;
import java.util.List;

/**
 * Data Access Object interface for Producto entity.
 * Extends generic Repositorio with additional product-specific operations.
 * 
 * @author Nexus-Shop Team
 * @version 3.0
 * @since 2024-09-29
 */
public interface ProductoDAO extends Repositorio<Producto> {
    
    /**
     * Searches for products by name (partial match with LIKE).
     * 
     * @param nombre Product name or partial name
     * @return List of matching products
     * @throws Exception if search fails
     */
    List<Producto> buscarPorNombre(String nombre) throws Exception;
    
    /**
     * Updates only the price of a product.
     * 
     * @param id Product ID
     * @param nuevoPrecio New price
     * @return true if update was successful
     * @throws Exception if update fails
     */
    boolean actualizarPrecio(int id, double nuevoPrecio) throws Exception;
    
    /**
     * Updates only the stock of a product.
     * 
     * @param id Product ID
     * @param nuevoStock New stock quantity
     * @return true if update was successful
     * @throws Exception if update fails
     */
    boolean actualizarStock(int id, int nuevoStock) throws Exception;
}
