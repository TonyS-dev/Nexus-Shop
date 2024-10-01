package com.nexusshop.service;

import com.nexusshop.domain.Producto;
import com.nexusshop.repository.ProductoDAO;
import com.nexusshop.repository.ProductoDAOImpl;
import java.util.List;

/**
 * Implementation of InventarioService.
 * Delegates data operations to ProductoDAO.
 * 
 * @author Nexus-Shop Team
 * @version 3.0
 * @since 2024-09-30
 */
public class InventarioServiceImpl implements InventarioService {
    
    private final ProductoDAO productoDAO;
    
    /**
     * Constructor with dependency injection.
     */
    public InventarioServiceImpl() {
        this.productoDAO = new ProductoDAOImpl();
    }
    
    /**
     * Constructor for testing with DAO injection.
     * 
     * @param productoDAO ProductoDAO implementation
     */
    public InventarioServiceImpl(ProductoDAO productoDAO) {
        this.productoDAO = productoDAO;
    }
    
    @Override
    public Producto agregarProducto(String nombre, double precio, int stock) throws Exception {
        // Business validations
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("Product name cannot be empty.");
        }
        if (precio <= 0) {
            throw new Exception("Price must be greater than zero.");
        }
        if (stock < 0) {
            throw new Exception("Stock cannot be negative.");
        }
        
        Producto producto = new Producto(nombre.trim(), precio, stock);
        return productoDAO.crear(producto);
    }
    
    @Override
    public List<Producto> listarInventario() throws Exception {
        return productoDAO.buscarTodos();
    }
    
    @Override
    public boolean actualizarPrecio(int id, double nuevoPrecio) throws Exception {
        if (nuevoPrecio <= 0) {
            throw new Exception("Price must be greater than zero.");
        }
        return productoDAO.actualizarPrecio(id, nuevoPrecio);
    }
    
    @Override
    public boolean actualizarStock(int id, int nuevoStock) throws Exception {
        if (nuevoStock < 0) {
            throw new Exception("Stock cannot be negative.");
        }
        return productoDAO.actualizarStock(id, nuevoStock);
    }
    
    @Override
    public boolean eliminarProducto(int id) throws Exception {
        return productoDAO.eliminar(id);
    }
    
    @Override
    public List<Producto> buscarPorNombre(String nombre) throws Exception {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new Exception("Search term cannot be empty.");
        }
        return productoDAO.buscarPorNombre(nombre.trim());
    }
    
    @Override
    public Producto buscarPorId(int id) throws Exception {
        return productoDAO.buscarPorId(id);
    }
}
