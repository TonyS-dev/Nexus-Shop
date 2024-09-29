-- Nexus-Shop Database Schema
-- MySQL version

CREATE DATABASE IF NOT EXISTS nexusshop;
USE nexusshop;

-- Products table with UNIQUE constraint on name
CREATE TABLE IF NOT EXISTS productos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    precio DECIMAL(10, 2) NOT NULL CHECK (precio > 0),
    stock INT NOT NULL DEFAULT 0 CHECK (stock >= 0),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Index for faster searches by name
CREATE INDEX idx_nombre ON productos(nombre);

-- Sample data (optional)
-- INSERT INTO productos (nombre, precio, stock) VALUES 
-- ('Apple', 1.50, 100),
-- ('Laptop', 999.99, 10),
-- ('Milk', 3.25, 50);
