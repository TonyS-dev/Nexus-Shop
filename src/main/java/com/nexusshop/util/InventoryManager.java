package com.nexusshop.util;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Utility class for managing inventory data structures.
 * This class provides static methods to work with product data using
 * ArrayList (names), Array (prices), and HashMap (stock).
 * 
 * @author Nexus-Shop Team
 * @version 1.0
 * @since 2024-09-15
 */
public class InventoryManager {
    
    /**
     * Adds a new product to the inventory structures.
     * 
     * @param names ArrayList of product names
     * @param prices Array of product prices
     * @param stock HashMap of product stock
     * @param nombre Product name
     * @param precio Product price
     * @param stockAmount Stock quantity
     * @return Updated prices array (may be expanded)
     */
    public static double[] addProducto(ArrayList<String> names, double[] prices, 
                                       HashMap<String, Integer> stock, 
                                       String nombre, double precio, int stockAmount) {
        // Add name to ArrayList
        names.add(nombre);
        
        // Add stock to HashMap
        stock.put(nombre, stockAmount);
        
        // Expand prices array if needed
        prices = expandPrecios(prices, names.size());
        prices[names.size() - 1] = precio;
        
        return prices;
    }
    
    /**
     * Expands the prices array to accommodate more products.
     * 
     * @param originalPrices Original prices array
     * @param newSize Required size
     * @return Expanded prices array
     */
    public static double[] expandPrecios(double[] originalPrices, int newSize) {
        if (newSize <= originalPrices.length) {
            return originalPrices;
        }
        
        // Create new array with double capacity or exact size
        int newCapacity = Math.max(newSize, originalPrices.length * 2);
        double[] newPrices = new double[newCapacity];
        
        // Copy existing prices
        System.arraycopy(originalPrices, 0, newPrices, 0, originalPrices.length);
        
        return newPrices;
    }
    
    /**
     * Finds the index of a product by name.
     * 
     * @param names ArrayList of product names
     * @param nombre Product name to search
     * @return Index of the product, or -1 if not found
     */
    public static int indexOfNombre(ArrayList<String> names, String nombre) {
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).equalsIgnoreCase(nombre)) {
                return i;
            }
        }
        return -1;
    }
    
    /**
     * Checks if a product name already exists in the inventory.
     * 
     * @param names ArrayList of product names
     * @param nombre Product name to check
     * @return true if product exists, false otherwise
     */
    public static boolean existsProducto(ArrayList<String> names, String nombre) {
        return indexOfNombre(names, nombre) != -1;
    }
    
    /**
     * Finds the minimum price in the inventory.
     * 
     * @param prices Array of prices
     * @param size Current number of products
     * @return Index of the cheapest product, or -1 if empty
     */
    public static int findMinPrecio(double[] prices, int size) {
        if (size == 0) {
            return -1;
        }
        
        int minIndex = 0;
        double minPrice = prices[0];
        
        for (int i = 1; i < size; i++) {
            if (prices[i] < minPrice) {
                minPrice = prices[i];
                minIndex = i;
            }
        }
        
        return minIndex;
    }
    
    /**
     * Finds the maximum price in the inventory.
     * 
     * @param prices Array of prices
     * @param size Current number of products
     * @return Index of the most expensive product, or -1 if empty
     */
    public static int findMaxPrecio(double[] prices, int size) {
        if (size == 0) {
            return -1;
        }
        
        int maxIndex = 0;
        double maxPrice = prices[0];
        
        for (int i = 1; i < size; i++) {
            if (prices[i] > maxPrice) {
                maxPrice = prices[i];
                maxIndex = i;
            }
        }
        
        return maxIndex;
    }
    
    /**
     * Searches for products by partial name match.
     * 
     * @param names ArrayList of product names
     * @param searchTerm Search term (case-insensitive)
     * @return ArrayList of matching product indices
     */
    public static ArrayList<Integer> searchByName(ArrayList<String> names, String searchTerm) {
        ArrayList<Integer> results = new ArrayList<>();
        String lowerSearchTerm = searchTerm.toLowerCase();
        
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).toLowerCase().contains(lowerSearchTerm)) {
                results.add(i);
            }
        }
        
        return results;
    }
}
