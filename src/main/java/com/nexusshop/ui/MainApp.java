package com.nexusshop.ui;

import com.nexusshop.domain.Producto;
import com.nexusshop.domain.Alimento;
import com.nexusshop.domain.Electrodomestico;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.HashMap;
import java.text.DecimalFormat;

/**
 * Main application class for Mini-Shop with OOP and JOptionPane.
 * Manages inventory using ArrayList<Producto> and HashMap for stock.
 * 
 * This application demonstrates OOP principles:
 * - Encapsulation: Private attributes with getters/setters
 * - Inheritance: Alimento and Electrodomestico extend Producto
 * - Polymorphism: Different implementations of getDescripcion()
 * - Abstraction: Abstract Producto class
 * 
 * @author Nexus-Shop Team
 * @version 2.0
 * @since 2024-09-22
 */
public class MainApp {
    
    // Data structures for inventory management (OOP approach)
    private static ArrayList<Producto> productos;
    private static HashMap<String, Integer> productStock;
    
    // Session tracking
    private static double totalPurchases = 0.0;
    private static DecimalFormat currencyFormat = new DecimalFormat("$#,##0.00");
    
    // Menu options constants
    private static final String MENU_TITLE = "Mini-Shop - OOP Inventory Management";
    private static final String[] MENU_OPTIONS = {
        "Add Product",
        "List Inventory",
        "Purchase Product",
        "Show Statistics",
        "Search Product",
        "Exit"
    };
    
    // Product type constants
    private static final String[] PRODUCT_TYPES = {
        "Alimento (Food)",
        "Electrodomestico (Appliance)"
    };
    
    /**
     * Main entry point of the application.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        initializeInventory();
        showWelcomeMessage();
        runMainMenu();
    }
    
    /**
     * Initializes the inventory data structures.
     */
    private static void initializeInventory() {
        productos = new ArrayList<>();
        productStock = new HashMap<>();
    }
    
    /**
     * Displays a welcome message.
     */
    private static void showWelcomeMessage() {
        String welcomeMsg = "Welcome to Nexus-Shop 2.0!\n\n" +
                          "Now with Object-Oriented Programming:\n" +
                          "• Encapsulation\n" +
                          "• Inheritance\n" +
                          "• Polymorphism\n" +
                          "• Abstraction\n\n" +
                          "Let's get started!";
        JOptionPane.showMessageDialog(null, welcomeMsg, "Welcome", 
                                     JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Runs the main menu loop.
     */
    private static void runMainMenu() {
        boolean running = true;
        
        while (running) {
            int choice = showMainMenu();
            
            switch (choice) {
                case 0: // Add Product
                    addProduct();
                    break;
                case 1: // List Inventory
                    listInventory();
                    break;
                case 2: // Purchase Product
                    purchaseProduct();
                    break;
                case 3: // Show Statistics
                    showStatistics();
                    break;
                case 4: // Search Product
                    searchProduct();
                    break;
                case 5: // Exit
                    running = false;
                    showFinalTicket();
                    break;
                default: // User closed dialog
                    running = false;
                    showFinalTicket();
                    break;
            }
        }
    }
    
    /**
     * Displays the main menu.
     * 
     * @return Index of the selected option
     */
    private static int showMainMenu() {
        return JOptionPane.showOptionDialog(
            null,
            "Select an option:",
            MENU_TITLE,
            JOptionPane.DEFAULT_OPTION,
            JOptionPane.QUESTION_MESSAGE,
            null,
            MENU_OPTIONS,
            MENU_OPTIONS[0]
        );
    }
    
    /**
     * TASK 3 - Option 1: Adds a new product (polymorphic).
     * Demonstrates polymorphism by creating different product types.
     */
    private static void addProduct() {
        try {
            // Select product type (Polymorphism in action)
            int typeChoice = JOptionPane.showOptionDialog(
                null,
                "Select product type:",
                "Add Product",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                PRODUCT_TYPES,
                PRODUCT_TYPES[0]
            );
            
            if (typeChoice == -1) {
                return;
            }
            
            // Request product name
            String name = JOptionPane.showInputDialog(null, 
                "Enter product name:", 
                "Add Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (name == null || name.trim().isEmpty()) {
                showError("Product name cannot be empty.");
                return;
            }
            
            name = name.trim();
            
            // Check for duplicates
            if (existsProducto(name)) {
                showError("Product '" + name + "' already exists in inventory.");
                return;
            }
            
            // Request price
            String priceStr = JOptionPane.showInputDialog(null, 
                "Enter price for '" + name + "':", 
                "Add Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (priceStr == null || priceStr.trim().isEmpty()) {
                showError("Price cannot be empty.");
                return;
            }
            
            double price = Double.parseDouble(priceStr.trim());
            
            if (price <= 0) {
                showError("Price must be greater than zero.");
                return;
            }
            
            // Request stock
            String stockStr = JOptionPane.showInputDialog(null, 
                "Enter stock quantity for '" + name + "':", 
                "Add Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (stockStr == null || stockStr.trim().isEmpty()) {
                showError("Stock quantity cannot be empty.");
                return;
            }
            
            int stock = Integer.parseInt(stockStr.trim());
            
            if (stock < 0) {
                showError("Stock quantity cannot be negative.");
                return;
            }
            
            // Create product instance based on type (Polymorphism)
            Producto producto;
            if (typeChoice == 0) {
                producto = new Alimento(name, price);
            } else {
                producto = new Electrodomestico(name, price);
            }
            
            // Add product to inventory
            productos.add(producto);
            productStock.put(name, stock);
            
            String successMsg = String.format(
                "Product added successfully!\n\n" +
                "Name: %s\n" +
                "Type: %s\n" +
                "Price: %s\n" +
                "Stock: %d units\n\n" +
                "Description: %s",
                producto.getNombre(),
                PRODUCT_TYPES[typeChoice],
                currencyFormat.format(producto.getPrecio()),
                stock,
                producto.getDescripcion() // Polymorphic call
            );
            
            JOptionPane.showMessageDialog(null, successMsg, 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            showError("Invalid number format. Please enter valid numbers.");
        }
    }
    
    /**
     * TASK 3 - Option 2: Lists all products with polymorphic description.
     */
    private static void listInventory() {
        if (productos.isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "Inventory is empty.\nAdd some products first!", 
                "Empty Inventory", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder inventory = new StringBuilder();
        inventory.append("=== INVENTORY (OOP Version) ===\n\n");
        
        for (int i = 0; i < productos.size(); i++) {
            Producto producto = productos.get(i);
            String name = producto.getNombre();
            double price = producto.getPrecio();
            int stock = productStock.get(name);
            String type = producto instanceof Alimento ? "Alimento" : "Electrodomestico";
            
            inventory.append(String.format("%d. %s [%s]\n", (i + 1), name, type));
            inventory.append(String.format("   Price: %s\n", currencyFormat.format(price)));
            inventory.append(String.format("   Stock: %d units\n", stock));
            inventory.append(String.format("   Info: %s\n\n", producto.getDescripcion()));
        }
        
        inventory.append(String.format("Total products: %d", productos.size()));
        
        JOptionPane.showMessageDialog(null, inventory.toString(), 
            "Inventory List", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 3 - Option 3: Processes a product purchase.
     */
    private static void purchaseProduct() {
        if (productos.isEmpty()) {
            showError("Inventory is empty. Cannot make purchases.");
            return;
        }
        
        try {
            // Request product name
            String name = JOptionPane.showInputDialog(null, 
                "Enter product name to purchase:", 
                "Purchase Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (name == null || name.trim().isEmpty()) {
                return;
            }
            
            name = name.trim();
            Producto producto = findProducto(name);
            
            if (producto == null) {
                showError("Product '" + name + "' not found in inventory.");
                return;
            }
            
            String actualName = producto.getNombre();
            int availableStock = productStock.get(actualName);
            double price = producto.getPrecio();
            
            // Show product details
            String productInfo = String.format(
                "Product: %s\n" +
                "Type: %s\n" +
                "Price: %s\n" +
                "Available stock: %d units\n\n" +
                "Enter quantity to purchase:",
                actualName,
                producto instanceof Alimento ? "Alimento" : "Electrodomestico",
                currencyFormat.format(price),
                availableStock
            );
            
            String quantityStr = JOptionPane.showInputDialog(null, 
                productInfo, 
                "Purchase Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (quantityStr == null || quantityStr.trim().isEmpty()) {
                return;
            }
            
            int quantity = Integer.parseInt(quantityStr.trim());
            
            if (quantity <= 0) {
                showError("Quantity must be greater than zero.");
                return;
            }
            
            if (quantity > availableStock) {
                showError(String.format(
                    "Insufficient stock!\n" +
                    "Requested: %d units\n" +
                    "Available: %d units",
                    quantity, availableStock
                ));
                return;
            }
            
            // Process purchase
            double subtotal = price * quantity;
            productStock.put(actualName, availableStock - quantity);
            totalPurchases += subtotal;
            
            // Show purchase confirmation
            String confirmation = String.format(
                "Purchase successful!\n\n" +
                "Product: %s\n" +
                "Quantity: %d units\n" +
                "Unit price: %s\n" +
                "Subtotal: %s\n\n" +
                "Remaining stock: %d units",
                actualName, quantity, 
                currencyFormat.format(price),
                currencyFormat.format(subtotal),
                productStock.get(actualName)
            );
            
            JOptionPane.showMessageDialog(null, confirmation, 
                "Purchase Confirmed", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            showError("Invalid number format. Please enter valid numbers.");
        }
    }
    
    /**
     * TASK 3 - Option 4: Shows price statistics.
     */
    private static void showStatistics() {
        if (productos.isEmpty()) {
            showError("Inventory is empty. No statistics available.");
            return;
        }
        
        Producto cheapest = productos.get(0);
        Producto mostExpensive = productos.get(0);
        
        for (Producto p : productos) {
            if (p.getPrecio() < cheapest.getPrecio()) {
                cheapest = p;
            }
            if (p.getPrecio() > mostExpensive.getPrecio()) {
                mostExpensive = p;
            }
        }
        
        String stats = String.format(
            "=== PRICE STATISTICS ===\n\n" +
            "Cheapest Product:\n" +
            "  • %s [%s]\n" +
            "  • Price: %s\n" +
            "  • Stock: %d units\n\n" +
            "Most Expensive Product:\n" +
            "  • %s [%s]\n" +
            "  • Price: %s\n" +
            "  • Stock: %d units\n\n" +
            "Price Range: %s",
            cheapest.getNombre(),
            cheapest instanceof Alimento ? "Alimento" : "Electrodomestico",
            currencyFormat.format(cheapest.getPrecio()),
            productStock.get(cheapest.getNombre()),
            mostExpensive.getNombre(),
            mostExpensive instanceof Alimento ? "Alimento" : "Electrodomestico",
            currencyFormat.format(mostExpensive.getPrecio()),
            productStock.get(mostExpensive.getNombre()),
            currencyFormat.format(mostExpensive.getPrecio() - cheapest.getPrecio())
        );
        
        JOptionPane.showMessageDialog(null, stats, 
            "Statistics", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 3 - Option 5: Searches for products by name.
     */
    private static void searchProduct() {
        if (productos.isEmpty()) {
            showError("Inventory is empty. Nothing to search.");
            return;
        }
        
        String searchTerm = JOptionPane.showInputDialog(null, 
            "Enter product name to search (partial match):", 
            "Search Product", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return;
        }
        
        ArrayList<Producto> results = searchByName(searchTerm.trim());
        
        if (results.isEmpty()) {
            showError("No products found matching '" + searchTerm + "'.");
            return;
        }
        
        StringBuilder searchResults = new StringBuilder();
        searchResults.append(String.format("=== SEARCH RESULTS ===\n"));
        searchResults.append(String.format("Found %d product(s) matching '%s'\n\n", 
                                          results.size(), searchTerm));
        
        for (Producto p : results) {
            String name = p.getNombre();
            double price = p.getPrecio();
            int stock = productStock.get(name);
            String type = p instanceof Alimento ? "Alimento" : "Electrodomestico";
            
            searchResults.append(String.format("• %s [%s]\n", name, type));
            searchResults.append(String.format("  Price: %s\n", currencyFormat.format(price)));
            searchResults.append(String.format("  Stock: %d units\n", stock));
            searchResults.append(String.format("  Info: %s\n\n", p.getDescripcion()));
        }
        
        JOptionPane.showMessageDialog(null, searchResults.toString(), 
            "Search Results", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 3 - Option 6: Shows final ticket.
     */
    private static void showFinalTicket() {
        String ticket = String.format(
            "=== FINAL PURCHASE TICKET ===\n\n" +
            "Total purchases in this session:\n" +
            "%s\n\n" +
            "Thank you for using Nexus-Shop 2.0!\n" +
            "Powered by OOP principles.\n" +
            "Come back soon!",
            currencyFormat.format(totalPurchases)
        );
        
        JOptionPane.showMessageDialog(null, ticket, 
            "Session Summary", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Checks if a product exists by name.
     * 
     * @param name Product name
     * @return true if exists, false otherwise
     */
    private static boolean existsProducto(String name) {
        return findProducto(name) != null;
    }
    
    /**
     * Finds a product by name (case-insensitive).
     * 
     * @param name Product name
     * @return Producto object or null if not found
     */
    private static Producto findProducto(String name) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }
    
    /**
     * Searches for products by partial name match.
     * 
     * @param searchTerm Search term
     * @return ArrayList of matching products
     */
    private static ArrayList<Producto> searchByName(String searchTerm) {
        ArrayList<Producto> results = new ArrayList<>();
        String lowerSearchTerm = searchTerm.toLowerCase();
        
        for (Producto p : productos) {
            if (p.getNombre().toLowerCase().contains(lowerSearchTerm)) {
                results.add(p);
            }
        }
        
        return results;
    }
    
    /**
     * TASK 4: Displays an error message.
     * 
     * @param message Error message
     */
    private static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, 
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}
