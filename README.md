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

### Prerequisites

- Java Development Kit (JDK) 8 or higher
- MySQL or PostgreSQL database server
- Git
- IDE (IntelliJ IDEA, Eclipse, or VS Code)

### Installation

1. **Clone the repository:**
```bash
git clone https://github.com/yourusername/Nexus-Shop.git
cd Nexus-Shop
```

2. **Configure database connection:**
   
   Edit `src/resources/db.properties`:
```properties
db.url=jdbc:mysql://localhost:3306/nexusshop
db.user=your_username
db.password=your_password
db.driver=com.mysql.cj.jdbc.Driver
```

3. **Create database schema:**
```bash
mysql -u your_username -p < src/resources/schema.sql
```

4. **Compile the project:**
```bash
javac -d bin -sourcepath src/main/java src/main/java/com/nexusshop/ui/MainApp.java
```

5. **Run the application:**
```bash
java -cp bin com.nexusshop.ui.MainApp
```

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
