package com.nexusshop.util;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Factory class for managing database connections.
 * Implements Singleton pattern for connection configuration.
 * 
 * @author Nexus-Shop Team
 * @version 3.0
 * @since 2024-09-29
 */
public class ConnectionFactory {
    
    private static String url;
    private static String user;
    private static String password;
    private static String driver;
    private static boolean initialized = false;
    
    // Private constructor to prevent instantiation
    private ConnectionFactory() {
    }
    
    /**
     * Initializes the connection factory by loading database properties.
     * 
     * @throws IOException if properties file cannot be loaded
     * @throws ClassNotFoundException if JDBC driver is not found
     */
    private static void initialize() throws IOException, ClassNotFoundException {
        if (!initialized) {
            Properties props = new Properties();
            
            // Try to load from classpath
            InputStream input = ConnectionFactory.class.getClassLoader()
                    .getResourceAsStream("db.properties");
            
            if (input == null) {
                // Fallback to default configuration
                url = "jdbc:mysql://localhost:3306/nexusshop?useSSL=false&serverTimezone=UTC";
                user = "root";
                password = "";
                driver = "com.mysql.cj.jdbc.Driver";
            } else {
                props.load(input);
                url = props.getProperty("db.url");
                user = props.getProperty("db.user");
                password = props.getProperty("db.password");
                driver = props.getProperty("db.driver");
                input.close();
            }
            
            // Load JDBC driver
            Class.forName(driver);
            initialized = true;
        }
    }
    
    /**
     * Gets a database connection using DriverManager.
     * 
     * @return Database connection
     * @throws SQLException if connection fails
     */
    public static Connection getConnection() throws SQLException {
        try {
            initialize();
            return DriverManager.getConnection(url, user, password);
        } catch (IOException e) {
            throw new SQLException("Failed to load database configuration: " + e.getMessage(), e);
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC driver not found: " + e.getMessage(), e);
        }
    }
    
    /**
     * Closes a database connection safely.
     * 
     * @param connection Connection to close
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
