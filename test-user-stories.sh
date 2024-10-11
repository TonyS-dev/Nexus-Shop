#!/bin/bash

# Nexus-Shop Testing Script
# This script helps you compile and run each User Story

echo "🏪 Nexus-Shop - User Story Testing Script"
echo "=========================================="
echo ""

# Colors for output
GREEN='\033[0;32m'
BLUE='\033[0;34m'
YELLOW='\033[1;33m'
RED='\033[0;31m'
NC='\033[0m' # No Color

# Function to test US1
test_us1() {
    echo -e "${BLUE}=== Testing User Story 1: Arrays + ArrayList + HashMap ===${NC}"
    echo "Checking out branch..."
    git checkout feat/User-Story-1-Mini-shop-with-JOptionPane
    
    echo "Cleaning and creating bin directory..."
    rm -rf bin
    mkdir -p bin
    
    echo "Compiling..."
    javac -d bin \
        src/main/java/com/nexusshop/util/InventoryManager.java \
        src/main/java/com/nexusshop/ui/MainApp.java
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ Compilation successful!${NC}"
        echo ""
        echo "Running User Story 1..."
        echo "This will open JOptionPane dialogs."
        echo ""
        java -cp bin com.nexusshop.ui.MainApp
    else
        echo -e "${RED}✗ Compilation failed!${NC}"
        return 1
    fi
}

# Function to test US2
test_us2() {
    echo -e "${BLUE}=== Testing User Story 2: OOP with Inheritance ===${NC}"
    echo "Checking out branch..."
    git checkout feat/User-Story-2-Mini-shop-with-OOP
    
    echo "Cleaning and creating bin directory..."
    rm -rf bin
    mkdir -p bin
    
    echo "Compiling..."
    javac -d bin \
        src/main/java/com/nexusshop/domain/Producto.java \
        src/main/java/com/nexusshop/domain/Alimento.java \
        src/main/java/com/nexusshop/domain/Electrodomestico.java \
        src/main/java/com/nexusshop/ui/MainApp.java
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ Compilation successful!${NC}"
        echo ""
        echo "Running User Story 2..."
        echo "You'll be able to select product types (Food/Appliance)."
        echo ""
        java -cp bin com.nexusshop.ui.MainApp
    else
        echo -e "${RED}✗ Compilation failed!${NC}"
        return 1
    fi
}

# Function to test US3
test_us3() {
    echo -e "${BLUE}=== Testing User Story 3: Interfaces + JDBC ===${NC}"
    echo ""
    echo "Choose testing method:"
    echo "  1) Docker (recommended - no setup required)"
    echo "  2) Manual (requires MySQL and JDBC driver)"
    read -p "Enter choice [1-2]: " method_choice
    
    if [ "$method_choice" = "1" ]; then
        test_us3_docker
    else
        test_us3_manual
    fi
}

# Function to test US3 with Docker
test_us3_docker() {
    echo -e "${BLUE}=== Testing US3 with Docker ===${NC}"
    
    # Check if Docker is available
    if ! command -v docker &> /dev/null; then
        echo -e "${RED}✗ Docker not found. Please install Docker first.${NC}"
        return 1
    fi
    
    if ! command -v docker-compose &> /dev/null; then
        echo -e "${RED}✗ Docker Compose not found. Please install Docker Compose first.${NC}"
        return 1
    fi
    
    echo "Checking out branch..."
    git checkout feat/User-Story-3-Mini-shop-with-JDBC
    
    echo "Allowing X11 connections..."
    xhost +local:docker 2>/dev/null || echo "Note: X11 forwarding may not work"
    
    echo ""
    echo -e "${GREEN}Starting US3 with Docker...${NC}"
    echo "This will:"
    echo "  - Start MySQL database"
    echo "  - Download JDBC driver automatically"
    echo "  - Compile and run the application"
    echo ""
    echo "Press Ctrl+C to stop when finished."
    echo ""
    
    docker-compose up --build
    
    echo ""
    read -p "Clean up Docker containers? (y/n) " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        docker-compose down
        echo "Containers stopped."
        read -p "Remove database data too? (y/n) " -n 1 -r
        echo
        if [[ $REPLY =~ ^[Yy]$ ]]; then
            docker-compose down -v
            echo "Database data removed."
        fi
    fi
}

# Function to test US3 manually
test_us3_manual() {
    echo -e "${BLUE}=== Testing US3 Manually ===${NC}"
    
    # Check for MySQL connector
    if [ ! -f "mysql-connector-java.jar" ]; then
        echo -e "${YELLOW}⚠ Warning: mysql-connector-java.jar not found${NC}"
        echo "Download from: https://dev.mysql.com/downloads/connector/j/"
        echo "Or if already downloaded, create a symlink:"
        echo "  ln -s /path/to/mysql-connector-java-*.jar mysql-connector-java.jar"
        echo ""
        read -p "Do you want to continue anyway? (y/n) " -n 1 -r
        echo
        if [[ ! $REPLY =~ ^[Yy]$ ]]; then
            return 1
        fi
    fi
    
    # Check database configuration
    if [ ! -f "src/resources/db.properties" ]; then
        echo -e "${YELLOW}⚠ Database not configured${NC}"
        echo "Copying example configuration..."
        cp src/resources/db.properties.example src/resources/db.properties
        echo ""
        echo -e "${RED}Please edit src/resources/db.properties with your database credentials${NC}"
        echo "Then run this script again."
        return 1
    fi
    
    echo "Checking out branch..."
    git checkout feat/User-Story-3-Mini-shop-with-JDBC
    
    echo "Cleaning and creating bin directory..."
    rm -rf bin
    mkdir -p bin
    
    echo "Compiling..."
    javac -d bin -cp .:mysql-connector-java.jar \
        src/main/java/com/nexusshop/domain/Producto.java \
        src/main/java/com/nexusshop/repository/Repositorio.java \
        src/main/java/com/nexusshop/repository/ProductoDAO.java \
        src/main/java/com/nexusshop/repository/ProductoDAOImpl.java \
        src/main/java/com/nexusshop/service/InventarioService.java \
        src/main/java/com/nexusshop/service/InventarioServiceImpl.java \
        src/main/java/com/nexusshop/util/ConnectionFactory.java \
        src/main/java/com/nexusshop/ui/MainAppJDBC.java
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ Compilation successful!${NC}"
        echo ""
        echo "Running User Story 3..."
        echo "This version uses database persistence."
        echo ""
        java -cp bin:mysql-connector-java.jar com.nexusshop.ui.MainAppJDBC
    else
        echo -e "${RED}✗ Compilation failed!${NC}"
        return 1
    fi
}

# Function to test US4
test_us4() {
    echo -e "${BLUE}=== Testing User Story 4: Layered Architecture + Custom Exceptions ===${NC}"
    echo ""
    echo "Choose testing method:"
    echo "  1) Docker (recommended - no setup required)"
    echo "  2) Manual (requires MySQL and JDBC driver)"
    read -p "Enter choice [1-2]: " method_choice
    
    if [ "$method_choice" = "1" ]; then
        test_us4_docker
    else
        test_us4_manual
    fi
}

# Function to test US4 with Docker
test_us4_docker() {
    echo -e "${BLUE}=== Testing US4 with Docker ===${NC}"
    
    # Check if Docker is available
    if ! command -v docker &> /dev/null; then
        echo -e "${RED}✗ Docker not found. Please install Docker first.${NC}"
        return 1
    fi
    
    if ! command -v docker-compose &> /dev/null; then
        echo -e "${RED}✗ Docker Compose not found. Please install Docker Compose first.${NC}"
        return 1
    fi
    
    echo "Checking out branch..."
    git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
    
    echo "Allowing X11 connections..."
    xhost +local:docker 2>/dev/null || echo "Note: X11 forwarding may not work"
    
    echo ""
    echo -e "${GREEN}Starting US4 with Docker...${NC}"
    echo "This will:"
    echo "  - Start MySQL database"
    echo "  - Download JDBC driver automatically"
    echo "  - Compile and run the application with custom exceptions"
    echo ""
    echo "Try these test scenarios:"
    echo "  - Add product with empty name → DatoInvalidoException"
    echo "  - Add product with negative price → Business validation"
    echo "  - Add duplicate product → DuplicadoException"
    echo ""
    echo "Press Ctrl+C to stop when finished."
    echo ""
    
    docker-compose up --build
    
    echo ""
    read -p "Clean up Docker containers? (y/n) " -n 1 -r
    echo
    if [[ $REPLY =~ ^[Yy]$ ]]; then
        docker-compose down
        echo "Containers stopped."
        read -p "Remove database data too? (y/n) " -n 1 -r
        echo
        if [[ $REPLY =~ ^[Yy]$ ]]; then
            docker-compose down -v
            echo "Database data removed."
        fi
    fi
}

# Function to test US4 manually
test_us4_manual() {
    echo -e "${BLUE}=== Testing US4 Manually ===${NC}"
    
    # Same checks as US3
    if [ ! -f "mysql-connector-java.jar" ]; then
        echo -e "${YELLOW}⚠ Warning: mysql-connector-java.jar not found${NC}"
        read -p "Continue anyway? (y/n) " -n 1 -r
        echo
        if [[ ! $REPLY =~ ^[Yy]$ ]]; then
            return 1
        fi
    fi
    
    if [ ! -f "src/resources/db.properties" ]; then
        echo -e "${RED}Please configure database first (see US3)${NC}"
        return 1
    fi
    
    echo "Checking out branch..."
    git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
    
    echo "Cleaning and creating bin directory..."
    rm -rf bin
    mkdir -p bin
    
    echo "Compiling..."
    javac -d bin -cp .:mysql-connector-java.jar \
        src/main/java/com/nexusshop/domain/Producto.java \
        src/main/java/com/nexusshop/exceptions/DatoInvalidoException.java \
        src/main/java/com/nexusshop/exceptions/DuplicadoException.java \
        src/main/java/com/nexusshop/exceptions/PersistenciaException.java \
        src/main/java/com/nexusshop/repository/Repositorio.java \
        src/main/java/com/nexusshop/repository/ProductoDAO.java \
        src/main/java/com/nexusshop/repository/ProductoDAOImpl.java \
        src/main/java/com/nexusshop/service/InventarioService.java \
        src/main/java/com/nexusshop/service/InventarioServiceImpl.java \
        src/main/java/com/nexusshop/util/ConnectionFactory.java \
        src/main/java/com/nexusshop/ui/MainAppJDBC.java
    
    if [ $? -eq 0 ]; then
        echo -e "${GREEN}✓ Compilation successful!${NC}"
        echo ""
        echo "Running User Story 4..."
        echo "This version has custom exceptions and layered architecture."
        echo ""
        java -cp bin:mysql-connector-java.jar com.nexusshop.ui.MainAppJDBC
    else
        echo -e "${RED}✗ Compilation failed!${NC}"
        return 1
    fi
}

# Main menu
show_menu() {
    echo ""
    echo "Select User Story to test:"
    echo "  1) User Story 1 - Arrays + ArrayList + HashMap"
    echo "  2) User Story 2 - OOP with Inheritance"
    echo "  3) User Story 3 - Interfaces + JDBC"
    echo "  4) User Story 4 - Layered Architecture + Exceptions"
    echo "  5) Test All (in sequence)"
    echo "  6) Exit"
    echo ""
}

# Test all function
test_all() {
    echo -e "${GREEN}Testing all User Stories in sequence...${NC}"
    echo ""
    
    test_us1
    echo ""
    read -p "Press Enter to continue to US2..." 
    
    test_us2
    echo ""
    read -p "Press Enter to continue to US3..." 
    
    test_us3
    echo ""
    read -p "Press Enter to continue to US4..." 
    
    test_us4
    
    echo ""
    echo -e "${GREEN}All tests completed!${NC}"
}

# Main script
while true; do
    show_menu
    read -p "Enter choice [1-6]: " choice
    
    case $choice in
        1)
            test_us1
            ;;
        2)
            test_us2
            ;;
        3)
            test_us3
            ;;
        4)
            test_us4
            ;;
        5)
            test_all
            ;;
        6)
            echo "Goodbye!"
            exit 0
            ;;
        *)
            echo -e "${RED}Invalid choice. Please select 1-6.${NC}"
            ;;
    esac
done
