package com.nexusshop.ui;

import com.nexusshop.domain.Producto;
import com.nexusshop.service.InventarioService;
import com.nexusshop.service.InventarioServiceImpl;
import java.text.DecimalFormat;
import java.util.List;
import javax.swing.JOptionPane;

/**
 * Main application class for Mini-Shop with JDBC.
 * Implements CRUD operations using interfaces and service layer.
 * 
 * @author Nexus-Shop Team
 * @version 3.0
 * @since 2024-09-30
 */
public class MainAppJDBC {
    
    private static InventarioService inventarioService;
    private static DecimalFormat currencyFormat = new DecimalFormat("$#,##0.00");
    
    // Operation counters for summary
    private static int operacionesAlta = 0;
    private static int operacionesBaja = 0;
    private static int operacionesActualizacion = 0;
    
    private static final String MENU_TITLE = "Mini-Shop - JDBC Version";
    private static final String[] MENU_OPTIONS = {
        "Add Product",
        "List Inventory",
        "Update Price",
        "Update Stock",
        "Delete Product",
        "Search Product",
        "Exit"
    };
    
    public static void main(String[] args) {
        inventarioService = new InventarioServiceImpl();
        showWelcomeMessage();
        runMainMenu();
    }
    
    private static void showWelcomeMessage() {
        String welcomeMsg = "Welcome to Nexus-Shop 4.0!\n\n" +
                          "Now with Layered Architecture and Custom Exceptions:\n" +
                          "• Service Layer for business logic\n" +
                          "• Repository pattern\n" +
                          "• Custom exception handling\n" +
                          "• Full separation of concerns\n\n" +
                          "Let's manage your database!";
        JOptionPane.showMessageDialog(null, welcomeMsg, "Welcome", 
                                     JOptionPane.INFORMATION_MESSAGE);
    }
    
    private static void runMainMenu() {
        boolean running = true;
        
        while (running) {
            int choice = showMainMenu();
            
            switch (choice) {
                case 0: addProduct(); break;
                case 1: listInventory(); break;
                case 2: updatePrice(); break;
                case 3: updateStock(); break;
                case 4: deleteProduct(); break;
                case 5: searchProduct(); break;
                case 6:
                case -1:
                    running = false;
                    showSummary();
                    break;
            }
        }
    }
    
    private static int showMainMenu() {
        return JOptionPane.showOptionDialog(
            null, "Select an option:", MENU_TITLE,
            JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE,
            null, MENU_OPTIONS, MENU_OPTIONS[0]
        );
    }
    
    /**
     * TASK 3.1: Add product (INSERT with PreparedStatement).
     */
    private static void addProduct() {
        try {
            String nombre = JOptionPane.showInputDialog(null, 
                "Enter product name:", "Add Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (nombre == null || nombre.trim().isEmpty()) {
                showError("Product name cannot be empty.");
                return;
            }
            
            String precioStr = JOptionPane.showInputDialog(null, 
                "Enter price:", "Add Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (precioStr == null || precioStr.trim().isEmpty()) {
                showError("Price cannot be empty.");
                return;
            }
            
            double precio = Double.parseDouble(precioStr.trim());
            
            String stockStr = JOptionPane.showInputDialog(null, 
                "Enter stock quantity:", "Add Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (stockStr == null || stockStr.trim().isEmpty()) {
                showError("Stock cannot be empty.");
                return;
            }
            
            int stock = Integer.parseInt(stockStr.trim());
            
            Producto producto = inventarioService.agregarProducto(nombre, precio, stock);
            operacionesAlta++;
            
            String successMsg = String.format(
                "Product added successfully!\n\n" +
                "ID: %d\n" +
                "Name: %s\n" +
                "Price: %s\n" +
                "Stock: %d units",
                producto.getId(), producto.getNombre(),
                currencyFormat.format(producto.getPrecio()),
                producto.getStock()
            );
            
            JOptionPane.showMessageDialog(null, successMsg, 
                "Success", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            showError("Invalid number format.");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }
    
    /**
     * TASK 3.2: List inventory (SELECT all).
     */
    private static void listInventory() {
        try {
            List<Producto> productos = inventarioService.listarInventario();
            
            if (productos.isEmpty()) {
                JOptionPane.showMessageDialog(null, 
                    "Inventory is empty.", "Empty Inventory", 
                    JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            
            StringBuilder sb = new StringBuilder();
            sb.append("=== INVENTORY (DATABASE) ===\n\n");
            
            for (Producto p : productos) {
                sb.append(String.format("ID: %d\n", p.getId()));
                sb.append(String.format("Name: %s\n", p.getNombre()));
                sb.append(String.format("Price: %s\n", currencyFormat.format(p.getPrecio())));
                sb.append(String.format("Stock: %d units\n\n", p.getStock()));
            }
            
            sb.append(String.format("Total products: %d", productos.size()));
            
            JOptionPane.showMessageDialog(null, sb.toString(), 
                "Inventory", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            showError("Error listing inventory: " + e.getMessage());
        }
    }
    
    /**
     * TASK 3.3: Update price (UPDATE).
     */
    private static void updatePrice() {
        try {
            String idStr = JOptionPane.showInputDialog(null, 
                "Enter product ID:", "Update Price", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (idStr == null || idStr.trim().isEmpty()) {
                return;
            }
            
            int id = Integer.parseInt(idStr.trim());
            
            // Check if product exists
            Producto producto = inventarioService.buscarPorId(id);
            if (producto == null) {
                showError("Product with ID " + id + " not found.");
                return;
            }
            
            String infoMsg = String.format(
                "Current product:\n" +
                "Name: %s\n" +
                "Current price: %s\n\n" +
                "Enter new price:",
                producto.getNombre(),
                currencyFormat.format(producto.getPrecio())
            );
            
            String precioStr = JOptionPane.showInputDialog(null, 
                infoMsg, "Update Price", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (precioStr == null || precioStr.trim().isEmpty()) {
                return;
            }
            
            double nuevoPrecio = Double.parseDouble(precioStr.trim());
            
            if (inventarioService.actualizarPrecio(id, nuevoPrecio)) {
                operacionesActualizacion++;
                JOptionPane.showMessageDialog(null, 
                    "Price updated successfully!\n" +
                    "New price: " + currencyFormat.format(nuevoPrecio),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                showError("Failed to update price.");
            }
            
        } catch (NumberFormatException e) {
            showError("Invalid number format.");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }
    
    /**
     * TASK 3.4: Update stock (UPDATE).
     */
    private static void updateStock() {
        try {
            String idStr = JOptionPane.showInputDialog(null, 
                "Enter product ID:", "Update Stock", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (idStr == null || idStr.trim().isEmpty()) {
                return;
            }
            
            int id = Integer.parseInt(idStr.trim());
            
            // Check if product exists
            Producto producto = inventarioService.buscarPorId(id);
            if (producto == null) {
                showError("Product with ID " + id + " not found.");
                return;
            }
            
            String infoMsg = String.format(
                "Current product:\n" +
                "Name: %s\n" +
                "Current stock: %d units\n\n" +
                "Enter new stock:",
                producto.getNombre(),
                producto.getStock()
            );
            
            String stockStr = JOptionPane.showInputDialog(null, 
                infoMsg, "Update Stock", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (stockStr == null || stockStr.trim().isEmpty()) {
                return;
            }
            
            int nuevoStock = Integer.parseInt(stockStr.trim());
            
            if (inventarioService.actualizarStock(id, nuevoStock)) {
                operacionesActualizacion++;
                JOptionPane.showMessageDialog(null, 
                    "Stock updated successfully!\n" +
                    "New stock: " + nuevoStock + " units",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                showError("Failed to update stock.");
            }
            
        } catch (NumberFormatException e) {
            showError("Invalid number format.");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }
    
    /**
     * TASK 3.5: Delete product (DELETE).
     */
    private static void deleteProduct() {
        try {
            String idStr = JOptionPane.showInputDialog(null, 
                "Enter product ID to delete:", "Delete Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (idStr == null || idStr.trim().isEmpty()) {
                return;
            }
            
            int id = Integer.parseInt(idStr.trim());
            
            // Check if product exists
            Producto producto = inventarioService.buscarPorId(id);
            if (producto == null) {
                showError("Product with ID " + id + " not found.");
                return;
            }
            
            int confirm = JOptionPane.showConfirmDialog(null, 
                String.format("Are you sure you want to delete:\n\n" +
                             "ID: %d\n" +
                             "Name: %s\n" +
                             "Price: %s\n" +
                             "Stock: %d units", 
                             producto.getId(), producto.getNombre(),
                             currencyFormat.format(producto.getPrecio()),
                             producto.getStock()),
                "Confirm Deletion", 
                JOptionPane.YES_NO_OPTION);
            
            if (confirm == JOptionPane.YES_OPTION) {
                if (inventarioService.eliminarProducto(id)) {
                    operacionesBaja++;
                    JOptionPane.showMessageDialog(null, 
                        "Product deleted successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    showError("Failed to delete product.");
                }
            }
            
        } catch (NumberFormatException e) {
            showError("Invalid number format.");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }
    
    /**
     * TASK 3.6: Search product (SELECT with LIKE).
     */
    private static void searchProduct() {
        try {
            String searchTerm = JOptionPane.showInputDialog(null, 
                "Enter product name to search:", "Search Product", 
                JOptionPane.QUESTION_MESSAGE);
            
            if (searchTerm == null || searchTerm.trim().isEmpty()) {
                return;
            }
            
            List<Producto> productos = inventarioService.buscarPorNombre(searchTerm);
            
            if (productos.isEmpty()) {
                showError("No products found matching '" + searchTerm + "'.");
                return;
            }
            
            StringBuilder sb = new StringBuilder();
            sb.append("=== SEARCH RESULTS ===\n");
            sb.append(String.format("Found %d product(s)\n\n", productos.size()));
            
            for (Producto p : productos) {
                sb.append(String.format("ID: %d\n", p.getId()));
                sb.append(String.format("Name: %s\n", p.getNombre()));
                sb.append(String.format("Price: %s\n", currencyFormat.format(p.getPrecio())));
                sb.append(String.format("Stock: %d units\n\n", p.getStock()));
            }
            
            JOptionPane.showMessageDialog(null, sb.toString(), 
                "Search Results", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (Exception e) {
            showError("Error searching products: " + e.getMessage());
        }
    }
    
    /**
     * TASK 3.7: Show summary of operations.
     */
    private static void showSummary() {
        String summary = String.format(
            "=== SESSION SUMMARY ===\n\n" +
            "Operations performed:\n" +
            "• Products added: %d\n" +
            "• Products deleted: %d\n" +
            "• Updates: %d\n\n" +
            "Total operations: %d\n\n" +
            "Thank you for using Nexus-Shop 4.0!\n" +
            "Data persisted in database.",
            operacionesAlta, operacionesBaja, operacionesActualizacion,
            operacionesAlta + operacionesBaja + operacionesActualizacion
        );
        
        JOptionPane.showMessageDialog(null, summary, 
            "Session Summary", JOptionPane.INFORMATION_MESSAGE);
    }
    
    /**
     * TASK 4: Display error message.
     * 
     * @param message Error message
     */
    private static void showError(String message) {
        JOptionPane.showMessageDialog(null, message, 
            "Error", JOptionPane.ERROR_MESSAGE);
    }
}
