package com.nexusshop.domain;

/**
 * Abstract base class representing a generic product in the inventory.
 * Demonstrates OOP principles: Abstraction and Encapsulation.
 * 
 * This class defines the common attributes and behaviors of all products,
 * enforcing subclasses to implement specific descriptions.
 * 
 * @author Nexus-Shop Team
 * @version 2.0
 * @since 2024-09-22
 */
public abstract class Producto {
    
    // Private attributes (Encapsulation)
    private String nombre;
    private double precio;
    
    /**
     * Default constructor.
     */
    public Producto() {
    }
    
    /**
     * Parameterized constructor.
     * 
     * @param nombre Product name
     * @param precio Product price
     */
    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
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
     * Abstract method to get product description.
     * Each subclass must implement this method (Polymorphism).
     * 
     * @return Product description
     */
    public abstract String getDescripcion();
    
    /**
     * Returns a string representation of the product.
     * 
     * @return String representation
     */
    @Override
    public String toString() {
        return String.format("%s - $%.2f", nombre, precio);
    }
}
