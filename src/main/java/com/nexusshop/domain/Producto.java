package com.nexusshop.domain;

/**
 * Simple POJO class representing a product in the inventory.
 * Used for JDBC persistence.
 * 
 * @author Nexus-Shop Team
 * @version 3.0
 * @since 2024-09-29
 */
public class Producto {
    
    // Private attributes (Encapsulation)
    private int id;
    private String nombre;
    private double precio;
    private int stock;
    
    /**
     * Default constructor.
     */
    public Producto() {
    }
    
    /**
     * Parameterized constructor without ID (for new products).
     * 
     * @param nombre Product name
     * @param precio Product price
     * @param stock Product stock
     */
    public Producto(String nombre, double precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    
    /**
     * Full constructor with ID (for existing products from DB).
     * 
     * @param id Product ID
     * @param nombre Product name
     * @param precio Product price
     * @param stock Product stock
     */
    public Producto(int id, String nombre, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }
    
    /**
     * Gets the product ID.
     * 
     * @return Product ID
     */
    public int getId() {
        return id;
    }
    
    /**
     * Sets the product ID.
     * 
     * @param id Product ID
     */
    public void setId(int id) {
        this.id = id;
    }
    
    /**
     * Gets the product name.
     * 
     * @return Product name
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Sets the product name.
     * 
     * @param nombre Product name
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Gets the product price.
     * 
     * @return Product price
     */
    public double getPrecio() {
        return precio;
    }
    
    /**
     * Sets the product price.
     * 
     * @param precio Product price
     */
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    /**
     * Gets the product stock.
     * 
     * @return Product stock
     */
    public int getStock() {
        return stock;
    }
    
    /**
     * Sets the product stock.
     * 
     * @param stock Product stock
     */
    public void setStock(int stock) {
        this.stock = stock;
    }
    
    /**
     * Returns a string representation of the product.
     * 
     * @return String representation
     */
    @Override
    public String toString() {
        return String.format("Producto[id=%d, nombre=%s, precio=%.2f, stock=%d]", 
                           id, nombre, precio, stock);
    }
}
