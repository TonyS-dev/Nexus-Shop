# Nexus-Shop

A Java-based mini-shop application that demonstrates progressive software development through multiple user stories, implementing SOLID principles, design patterns, and layered architecture.

## 📋 Project Overview

Nexus-Shop is an educational project that evolves through four user stories, each building upon the previous one:

1. **US1**: Mini-shop with JOptionPane (Arrays + ArrayList + HashMap)
2. **US2**: Mini-shop with OOP and Data Structures
3. **US3**: Mini-shop with Interfaces + Basic JDBC
4. **US4**: Mini-shop with Layered Architecture and Custom Exception Handling

## 🏗️ Architecture

The project follows a **Layered Architecture Pattern**:

```
┌─────────────────────────────────┐
│   Presentation Layer (UI)       │
│   - JOptionPane dialogs          │
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Service Layer (Business)       │
│   - Business logic               │
│   - Validations                  │
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Repository Layer (DAO)         │
│   - Data persistence             │
│   - JDBC operations              │
└─────────────────────────────────┘
              ↓
┌─────────────────────────────────┐
│   Domain Layer (Model)           │
│   - Domain entities              │
└─────────────────────────────────┘
```

## 🎯 SOLID Principles Applied

- **S**ingle Responsibility: Each class has one specific purpose
- **O**pen/Closed: Code is open for extension, closed for modification
- **L**iskov Substitution: Subclasses can replace parent classes
- **I**nterface Segregation: Small, focused interfaces
- **D**ependency Inversion: Depend on abstractions, not concretions

## 🔧 Technologies

- **Java 8+**
- **JDBC** for database connectivity
- **MySQL/PostgreSQL** (configurable)
- **Swing (JOptionPane)** for UI
- **Git/GitFlow** for version control

## 📂 Project Structure

```
Nexus-Shop/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── nexusshop/
│   │               ├── domain/          # Domain entities
│   │               │   ├── Producto.java
│   │               │   ├── Alimento.java
│   │               │   └── Electrodomestico.java
│   │               ├── repository/      # Data access layer
│   │               │   ├── Repositorio.java
│   │               │   ├── ProductoDAO.java
│   │               │   └── ProductoDAOImpl.java
│   │               ├── service/         # Business logic layer
│   │               │   ├── InventarioService.java
│   │               │   └── InventarioServiceImpl.java
│   │               ├── ui/              # Presentation layer
│   │               │   └── MainApp.java
│   │               ├── exceptions/      # Custom exceptions
│   │               │   ├── DatoInvalidoException.java
│   │               │   ├── DuplicadoException.java
│   │               │   └── PersistenciaException.java
│   │               └── util/            # Utilities
│   │                   └── ConnectionFactory.java
│   └── resources/
│       ├── db.properties
│       └── schema.sql
├── .gitignore
└── README.md
```

## 🌿 GitFlow Branching Strategy

```
main (production-ready code)
  └── development (integration branch)
      ├── feat/User-Story-1-Mini-shop-with-JOptionPane
      ├── feat/User-Story-2-Mini-shop-with-OOP
      ├── feat/User-Story-3-Mini-shop-with-JDBC
      └── feat/User-Story-4-Mini-shop-with-Layered-Architecture
```

### Development Timeline

- **US1**: September 15-19, 2024
- **US2**: September 22-26, 2024
- **US3**: September 29 - October 3, 2024
- **US4**: October 6-10, 2024

## 🚀 Getting Started

### Quick Start with Docker (Recommended for US3 and US4)

The easiest way to test User Stories 3 and 4 is with Docker:

```bash
# For US3
git checkout feat/User-Story-3-Mini-shop-with-JDBC
xhost +local:docker  # Allow GUI
docker-compose up --build

# For US4
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
xhost +local:docker  # Allow GUI
docker-compose up --build
```

**Docker benefits:**
- ✅ No MySQL installation required
- ✅ No JDBC driver download required
- ✅ Auto-configured database
- ✅ One command to start everything
- ✅ Data persists between runs

See [DOCKER_README.md](DOCKER_README.md) for detailed instructions.

### Manual Setup (Alternative)

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL or PostgreSQL database server (for US3/US4)
- Git
- IDE (IntelliJ IDEA, Eclipse, or VS Code)
- MySQL Connector/J (for US3/US4)

### Installation

1. **Clone the repository:**
```bash
git clone https://github.com/yourusername/Nexus-Shop.git
cd Nexus-Shop
```

2. **For US1 and US2 (no database required):**
```bash
# Use the interactive test script
./test-user-stories.sh

# Or manually:
git checkout feat/User-Story-1-Mini-shop-with-JOptionPane
javac -d bin src/main/java/com/nexusshop/**/*.java
java -cp bin com.nexusshop.ui.MainApp
```

3. **For US3 and US4 (database required):**

   **Option A: Use Docker (Recommended)**
   ```bash
   # See Docker Quick Start above
   ```

   **Option B: Manual Setup**
   
   Download MySQL Connector/J:
   ```bash
   # Download from https://dev.mysql.com/downloads/connector/j/
   # Place the JAR file in project root as mysql-connector-java.jar
   ```

   Configure database connection:
   ```bash
   cp src/resources/db.properties.example src/resources/db.properties
   # Edit db.properties with your database credentials
   ```

   Create database schema:
   ```bash
   mysql -u your_username -p < src/resources/schema.sql
   ```

   Use test script:
   ```bash
   ./test-user-stories.sh  # Select option 3 or 4, then "Manual"
   ```

## 🧪 Testing

### Interactive Test Script

The project includes an interactive test script to easily test each user story:

```bash
chmod +x test-user-stories.sh
./test-user-stories.sh
```

The script offers:
- **User Story 1**: Test basic inventory with arrays and ArrayList
- **User Story 2**: Test OOP with inheritance and polymorphism
- **User Story 3**: Test JDBC persistence (Docker or Manual)
- **User Story 4**: Test layered architecture with custom exceptions (Docker or Manual)

### Testing Each User Story

#### User Story 1 & 2 (No Database)
```bash
./test-user-stories.sh
# Select 1 or 2
```

#### User Story 3 & 4 (With Database)
**Docker method (easiest):**
```bash
./test-user-stories.sh
# Select 3 or 4, then option 1 (Docker)
```

**Manual method:**
```bash
./test-user-stories.sh
# Select 3 or 4, then option 2 (Manual)
# Ensure MySQL is running and configured
```

### Test Scenarios for US4

When testing US4, try these scenarios to see custom exception handling:

1. **DatoInvalidoException**: Try adding product with empty name or negative price
2. **DuplicadoException**: Add a product, then try adding another with same name
3. **PersistenciaException**: Stop MySQL during operation (if testing manually)

All exceptions show user-friendly messages!

## 📖 User Stories

### User Story 1: Mini-shop with JOptionPane
**Story Points**: 20  
**Duration**: Sep 15-19

Basic inventory management using:
- ArrayList for product names
- Array for prices
- HashMap for stock
- JOptionPane for UI

**Features**:
- Add products
- List inventory
- Purchase products
- Show statistics (cheapest/most expensive)
- Search products by name
- Exit with final ticket

### User Story 2: Mini-shop with OOP
**Story Points**: 20  
**Duration**: Sep 22-26

Enhanced with Object-Oriented Programming:
- Abstract class `Producto`
- Subclasses: `Alimento`, `Electrodomestico`
- Encapsulation (private attributes + getters/setters)
- Polymorphism (method overriding)
- Inheritance

### User Story 3: Mini-shop with Interfaces + JDBC
**Story Points**: 20  
**Duration**: Sep 29 - Oct 3

Added persistence layer:
- Interface-based design (`Repositorio<T>`, `ServicioInventario`)
- JDBC connectivity with PreparedStatement
- CRUD operations
- Database connection management
- Try-with-resources for resource management

### User Story 4: Layered Architecture + Custom Exceptions
**Story Points**: 25  
**Duration**: Oct 6-10

Complete architecture refactoring:
- **Presentation Layer**: UI logic
- **Service Layer**: Business logic and validations
- **Repository Layer**: Data access
- **Domain Layer**: Entities
- **Custom Exceptions**: `DatoInvalidoException`, `DuplicadoException`, `PersistenciaException`

## 🧪 Testing

Each user story includes validation criteria:
- Compilation without errors
- Functional menu options
- Input validation
- Error handling
- Data persistence (US3+)
- Layered architecture adherence (US4)

## 📝 Design Patterns Used

1. **Repository Pattern**: Abstracts data access logic
2. **Service Layer Pattern**: Encapsulates business logic
3. **Factory Pattern**: `ConnectionFactory` for database connections
4. **Template Method**: Abstract `Producto` class
5. **Strategy Pattern**: Different implementations of repositories

## 🤝 Contributing

This is an educational project following GitFlow:

1. Create a feature branch from `development`
2. Implement your changes
3. Commit with descriptive messages
4. Create a pull request to `development`
5. After review, merge to `development`
6. When a release is ready, merge `development` to `main`

## 📄 License

This project is for educational purposes.

## 👥 Authors

- **Development Team** - Initial work

## 🙏 Acknowledgments

- Project developed as part of software engineering coursework
- Demonstrates progressive software development methodologies
- Implements industry-standard design patterns and principles

---

**Note**: This project demonstrates the evolution of a simple application through multiple iterations, each adding complexity and best practices. Each user story builds upon the previous one, showcasing how software can be incrementally improved while maintaining clean code principles.
