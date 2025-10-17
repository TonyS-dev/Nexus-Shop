package com.nexusshop.service;

import com.nexusshop.domain.Producto;
import java.util.List;

/**
 * Service interface for inventory operations.
 * Provides business logic layer between UI and DAO.
 * 
 * @author Nexus-Shop Team
 * @version 3.0
 * @since 2024-09-30
 */
public interface InventarioService {
    
    /**
     * Adds a new product to the inventory.
     * 
     * @param nombre Product name
     * @param precio Product price
     * @param stock Initial stock
     * @return Created product
     * @throws Exception if product cannot be added
     */
    Producto agregarProducto(String nombre, double precio, int stock) throws Exception;
    
    /**
     * Lists all products in the inventory.
     * 
     * @return List of all products
     * @throws Exception if products cannot be retrieved
     */
    List<Producto> listarInventario() throws Exception;
    
    /**
     * Updates the price of a product.
     * 
     * @param id Product ID
     * @param nuevoPrecio New price
     * @return true if update was successful
     * @throws Exception if price cannot be updated
     */
    boolean actualizarPrecio(int id, double nuevoPrecio) throws Exception;
    
    /**
     * Updates the stock of a product.
     * 
     * @param id Product ID
     * @param nuevoStock New stock quantity
     * @return true if update was successful
     * @throws Exception if stock cannot be updated
     */
    boolean actualizarStock(int id, int nuevoStock) throws Exception;
    
    /**
     * Deletes a product from the inventory.
     * 
     * @param id Product ID to delete
     * @return true if deletion was successful
     * @throws Exception if product cannot be deleted
     */
    boolean eliminarProducto(int id) throws Exception;
    
    /**
     * Searches for products by name (partial match).
     * 
     * @param nombre Product name or partial name
     * @return List of matching products
     * @throws Exception if search fails
     */
    List<Producto> buscarPorNombre(String nombre) throws Exception;
    
    /**
     * Finds a product by its ID.
     * 
     * @param id Product ID
     * @return Product if found, null otherwise
     * @throws Exception if search fails
     */
    Producto buscarPorId(int id) throws Exception;
}
