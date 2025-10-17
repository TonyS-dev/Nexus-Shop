package com.nexusshop.repository;

import com.nexusshop.domain.Producto;
import com.nexusshop.exceptions.DuplicadoException;
import com.nexusshop.exceptions.PersistenciaException;
import com.nexusshop.util.ConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * JDBC implementation of ProductoDAO interface.
 * Uses PreparedStatement for all database operations and try-with-resources.
 * 
 * @author Nexus-Shop Team
 * @version 4.0
 * @since 2024-10-06
 */
public class ProductoDAOImpl implements ProductoDAO {
    
    /**
     * Creates a new product in the database.
     * Uses INSERT statement with PreparedStatement.
     * 
     * @param producto Product to create
     * @return Created product with generated ID
     * @throws PersistenciaException if database operation fails
     * @throws DuplicadoException if product with same name already exists
     */
    @Override
    public Producto crear(Producto producto) throws PersistenciaException, DuplicadoException {
        String sql = "INSERT INTO productos (nombre, precio, stock) VALUES (?, ?, ?)";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, producto.getNombre());
            stmt.setDouble(2, producto.getPrecio());
            stmt.setInt(3, producto.getStock());
            
            int affectedRows = stmt.executeUpdate();
            
            if (affectedRows == 0) {
                throw new SQLException("Creating product failed, no rows affected.");
            }
            
            // Get generated ID
            try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                if (generatedKeys.next()) {
                    producto.setId(generatedKeys.getInt(1));
                } else {
                    throw new SQLException("Creating product failed, no ID obtained.");
                }
            }
            
            return producto;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                throw new DuplicadoException("Product with name '" + producto.getNombre() + "' already exists.");
            }
            throw new PersistenciaException("Error creating product: " + e.getMessage(), e);
        }
    }
    
    /**
     * Finds a product by its ID.
     * 
     * @param id Product ID
     * @return Product if found, null otherwise
     * @throws PersistenciaException if database operation fails
     */
    @Override
    public Producto buscarPorId(int id) throws PersistenciaException {
        String sql = "SELECT id, nombre, precio, stock FROM productos WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return extractProductoFromResultSet(rs);
                }
                return null;
            }
            
        } catch (SQLException e) {
            throw new PersistenciaException("Error finding product by ID: " + e.getMessage(), e);
        }
    }
    
    /**
     * Retrieves all products from the database.
     * 
     * @return List of all products
     * @throws PersistenciaException if database operation fails
     */
    @Override
    public List<Producto> buscarTodos() throws PersistenciaException {
        String sql = "SELECT id, nombre, precio, stock FROM productos ORDER BY nombre";
        List<Producto> productos = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            
            while (rs.next()) {
                productos.add(extractProductoFromResultSet(rs));
            }
            
            return productos;
            
        } catch (SQLException e) {
            throw new PersistenciaException("Error retrieving all products: " + e.getMessage(), e);
        }
    }
    
    /**
     * Updates an existing product.
     * 
     * @param producto Product with updated data (ID must be set)
     * @return true if update was successful
     * @throws PersistenciaException if database operation fails
     * @throws DuplicadoException if update violates unique constraints
     */
    @Override
    public boolean actualizar(Producto producto) throws PersistenciaException, DuplicadoException {
        String sql = "UPDATE productos SET nombre = ?, precio = ?, stock = ? WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, producto.getNombre());
            stmt.setDouble(2, producto.getPrecio());
            stmt.setInt(3, producto.getStock());
            stmt.setInt(4, producto.getId());
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            if (e.getMessage().contains("Duplicate entry")) {
                throw new DuplicadoException("Product with name '" + producto.getNombre() + "' already exists.");
            }
            throw new PersistenciaException("Error updating product: " + e.getMessage(), e);
        }
    }
    
    /**
     * Deletes a product by its ID.
     * 
     * @param id Product ID to delete
     * @return true if deletion was successful
     * @throws PersistenciaException if database operation fails
     */
    @Override
    public boolean eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM productos WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, id);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            throw new PersistenciaException("Error deleting product: " + e.getMessage(), e);
        }
    }
    
    /**
     * Searches for products by name using LIKE.
     * 
     * @param nombre Product name or partial name
     * @return List of matching products
     * @throws PersistenciaException if database operation fails
     */
    @Override
    public List<Producto> buscarPorNombre(String nombre) throws PersistenciaException {
        String sql = "SELECT id, nombre, precio, stock FROM productos WHERE nombre LIKE ? ORDER BY nombre";
        List<Producto> productos = new ArrayList<>();
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, "%" + nombre + "%");
            
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    productos.add(extractProductoFromResultSet(rs));
                }
            }
            
            return productos;
            
        } catch (SQLException e) {
            throw new PersistenciaException("Error searching products by name: " + e.getMessage(), e);
        }
    }
    
    /**
     * Updates only the price of a product.
     * 
     * @param id Product ID
     * @param nuevoPrecio New price
     * @return true if update was successful
     * @throws PersistenciaException if database operation fails
     */
    @Override
    public boolean actualizarPrecio(int id, double nuevoPrecio) throws PersistenciaException {
        String sql = "UPDATE productos SET precio = ? WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setDouble(1, nuevoPrecio);
            stmt.setInt(2, id);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            throw new PersistenciaException("Error updating product price: " + e.getMessage(), e);
        }
    }
    
    /**
     * Updates only the stock of a product.
     * 
     * @param id Product ID
     * @param nuevoStock New stock quantity
     * @return true if update was successful
     * @throws PersistenciaException if database operation fails
     */
    @Override
    public boolean actualizarStock(int id, int nuevoStock) throws PersistenciaException {
        String sql = "UPDATE productos SET stock = ? WHERE id = ?";
        
        try (Connection conn = ConnectionFactory.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, nuevoStock);
            stmt.setInt(2, id);
            
            int affectedRows = stmt.executeUpdate();
            return affectedRows > 0;
            
        } catch (SQLException e) {
            throw new PersistenciaException("Error updating product stock: " + e.getMessage(), e);
        }
    }
    
    /**
     * Helper method to extract a Producto object from ResultSet.
     * 
     * @param rs ResultSet positioned at a product row
     * @return Producto object
     * @throws SQLException if extraction fails
     */
    private Producto extractProductoFromResultSet(ResultSet rs) throws SQLException {
        return new Producto(
            rs.getInt("id"),
            rs.getString("nombre"),
            rs.getDouble("precio"),
            rs.getInt("stock")
        );
    }
}
