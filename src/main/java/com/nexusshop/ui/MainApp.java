package com.nexusshop.ui;

import com.nexusshop.util.InventoryManager;
import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.HashMap;
import java.text.DecimalFormat;

/**
 * Main application class for Mini-Shop with JOptionPane.
 * Manages inventory using ArrayList (names), Array (prices), and HashMap (stock).
 * 
 * This application provides a menu-driven interface for:
 * - Adding products
 * - Listing inventory
 * - Purchasing products
 * - Viewing statistics
 * - Searching products
 * - Exiting with purchase summary
 * 
 * @author Nexus-Shop Team
 * @version 1.0
 * @since 2024-09-15
 */
public class MainApp {
    
    // Data structures for inventory management
    private static ArrayList<String> productNames;
    private static double[] productPrices;
    private static HashMap<String, Integer> productStock;
    
    // Session tracking
    private static double totalPurchases = 0.0;
    private static DecimalFormat currencyFormat = new DecimalFormat("$#,##0.00");
    
    // Menu options constants
    private static final String MENU_TITLE = "Mini-Shop - Inventory Management";
    private static final String[] MENU_OPTIONS = {
        "Add Product",
        "List Inventory",
        "Purchase Product",
        "Show Statistics",
        "Search Product",
        "Exit"
    };
    
    /**
     * Main entry point of the application.
     * Initializes data structures and displays the main menu.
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
        productNames = new ArrayList<>();
        productPrices = new double[10]; // Initial capacity
        productStock = new HashMap<>();
    }
    
    /**
     * Displays a welcome message to the user.
     */
    private static void showWelcomeMessage() {
        String welcomeMsg = "Welcome to Nexus-Shop!\n\n" +
                          "Manage your inventory with ease.\n" +
                          "Let's get started!";
        JOptionPane.showMessageDialog(null, welcomeMsg, "Welcome", 
                                     JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * Runs the main menu loop.
     * Continuously displays the menu until the user chooses to exit.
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
     * Displays the main menu and returns the user's choice.
     * 
     * @return Index of the selected option, or -1 if canceled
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
     * TASK 3 - Option 1: Adds a new product to the inventory.
     * Validates inputs and checks for duplicates.
     */
    private static void addProduct() {
        try {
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
            if (InventoryManager.existsProducto(productNames, name)) {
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
            
            // Add product to inventory
            productPrices = InventoryManager.addProducto(
                productNames, productPrices, productStock, name, price, stock
            );
            
            String successMsg = String.format(
                "Product added successfully!\n\n" +
                "Name: %s\n" +
                "Price: %s\n" +
                "Stock: %d units",
                name, currencyFormat.format(price), stock
            );
            
            JOptionPane.showMessageDialog(null, successMsg, 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            showError("Invalid number format. Please enter valid numbers.");
        }
    }
    
    /**
     * TASK 3 - Option 2: Lists all products in the inventory.
     */
    private static void listInventory() {
        if (productNames.isEmpty()) {
            JOptionPane.showMessageDialog(null, 
                "Inventory is empty.\nAdd some products first!", 
                "Empty Inventory", 
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        StringBuilder inventory = new StringBuilder();
        inventory.append("=== INVENTORY ===\n\n");
        
        for (int i = 0; i < productNames.size(); i++) {
            String name = productNames.get(i);
            double price = productPrices[i];
            int stock = productStock.get(name);
            
            inventory.append(String.format("%d. %s\n", (i + 1), name));
            inventory.append(String.format("   Price: %s\n", currencyFormat.format(price)));
            inventory.append(String.format("   Stock: %d units\n\n", stock));
        }
        
        inventory.append(String.format("Total products: %d", productNames.size()));
        
        JOptionPane.showMessageDialog(null, inventory.toString(), 
            "Inventory List", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 3 - Option 3: Processes a product purchase.
     * Validates stock availability and updates inventory.
     */
    private static void purchaseProduct() {
        if (productNames.isEmpty()) {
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
            int index = InventoryManager.indexOfNombre(productNames, name);
            
            if (index == -1) {
                showError("Product '" + name + "' not found in inventory.");
                return;
            }
            
            String actualName = productNames.get(index);
            int availableStock = productStock.get(actualName);
            double price = productPrices[index];
            
            // Show product details
            String productInfo = String.format(
                "Product: %s\n" +
                "Price: %s\n" +
                "Available stock: %d units\n\n" +
                "Enter quantity to purchase:",
                actualName, currencyFormat.format(price), availableStock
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
     * TASK 3 - Option 4: Shows price statistics (cheapest and most expensive products).
     */
    private static void showStatistics() {
        if (productNames.isEmpty()) {
            showError("Inventory is empty. No statistics available.");
            return;
        }
        
        int minIndex = InventoryManager.findMinPrecio(productPrices, productNames.size());
        int maxIndex = InventoryManager.findMaxPrecio(productPrices, productNames.size());
        
        String stats = String.format(
            "=== PRICE STATISTICS ===\n\n" +
            "Cheapest Product:\n" +
            "  • %s\n" +
            "  • Price: %s\n" +
            "  • Stock: %d units\n\n" +
            "Most Expensive Product:\n" +
            "  • %s\n" +
            "  • Price: %s\n" +
            "  • Stock: %d units\n\n" +
            "Price Range: %s",
            productNames.get(minIndex),
            currencyFormat.format(productPrices[minIndex]),
            productStock.get(productNames.get(minIndex)),
            productNames.get(maxIndex),
            currencyFormat.format(productPrices[maxIndex]),
            productStock.get(productNames.get(maxIndex)),
            currencyFormat.format(productPrices[maxIndex] - productPrices[minIndex])
        );
        
        JOptionPane.showMessageDialog(null, stats, 
            "Statistics", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 3 - Option 5: Searches for products by name (partial match).
     */
    private static void searchProduct() {
        if (productNames.isEmpty()) {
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
        
        ArrayList<Integer> results = InventoryManager.searchByName(productNames, searchTerm.trim());
        
        if (results.isEmpty()) {
            showError("No products found matching '" + searchTerm + "'.");
            return;
        }
        
        StringBuilder searchResults = new StringBuilder();
        searchResults.append(String.format("=== SEARCH RESULTS ===\n"));
        searchResults.append(String.format("Found %d product(s) matching '%s'\n\n", 
                                          results.size(), searchTerm));
        
        for (int index : results) {
            String name = productNames.get(index);
            double price = productPrices[index];
            int stock = productStock.get(name);
            
            searchResults.append(String.format("• %s\n", name));
            searchResults.append(String.format("  Price: %s\n", currencyFormat.format(price)));
            searchResults.append(String.format("  Stock: %d units\n\n", stock));
        }
        
        JOptionPane.showMessageDialog(null, searchResults.toString(), 
            "Search Results", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 3 - Option 6: Shows the final purchase ticket when exiting.
     */
    private static void showFinalTicket() {
        String ticket = String.format(
            "=== FINAL PURCHASE TICKET ===\n\n" +
            "Total purchases in this session:\n" +
            "%s\n\n" +
            "Thank you for using Nexus-Shop!\n" +
            "Come back soon!",
            currencyFormat.format(totalPurchases)
        );
        
        JOptionPane.showMessageDialog(null, ticket, 
            "Session Summary", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 4: Displays an error message to the user.
     * 
     * @param message Error message to display
     */
    private static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, 
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}
