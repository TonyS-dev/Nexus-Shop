# Nexus-Shop - Layer Architecture Documentation

## Overview
This document describes the complete layered architecture implementation for User Story 4.

## Architecture Layers

### 1. Presentation Layer (UI)
**Package**: `com.nexusshop.ui`

**Responsibility**: 
- User interaction via JOptionPane dialogs
- Input collection and formatting
- Output display
- Exception handling at UI level

**Classes**:
- `MainApp.java` - Main application with menu system

**Communication**:
- Calls → Service Layer only
- Never accesses DAO or Database directly

### 2. Service Layer (Business Logic)
**Package**: `com.nexusshop.service`

**Responsibility**:
- Business logic implementation
- Data validation (empty values, ranges, business rules)
- Exception transformation (DAO → Service exceptions)
- Transaction coordination

**Classes**:
- `InventarioService.java` (interface)
- `InventarioServiceImpl.java` (implementation)

**Communication**:
- Called by → Presentation Layer
- Calls → DAO Layer
- Throws → DatoInvalidoException, DuplicadoException

### 3. Repository/DAO Layer (Data Access)
**Package**: `com.nexusshop.repository`

**Responsibility**:
- CRUD operations with JDBC
- PreparedStatement usage
- SQL query execution
- ResultSet to Entity mapping
- SQLException handling

**Classes**:
- `Repositorio.java` (generic interface)
- `ProductoDAO.java` (specific interface)
- `ProductoDAOImpl.java` (JDBC implementation)

**Communication**:
- Called by → Service Layer
- Accesses → Database via ConnectionFactory
- Throws → PersistenciaException

### 4. Domain Layer (Model)
**Package**: `com.nexusshop.domain`

**Responsibility**:
- Entity definition (POJOs)
- Encapsulation (private fields + getters/setters)
- Data representation

**Classes**:
- `Producto.java` - Product entity

### 5. Exception Layer
**Package**: `com.nexusshop.exceptions`

**Responsibility**:
- Custom exception definitions
- Error categorization
- Exception propagation control

**Classes**:
- `DatoInvalidoException` - Invalid input data
- `DuplicadoException` - Duplicate record violation
- `PersistenciaException` - Database/persistence errors

### 6. Utility Layer
**Package**: `com.nexusshop.util`

**Responsibility**:
- Helper classes
- Database connection management
- Configuration loading

**Classes**:
- `ConnectionFactory.java` - Database connection provider
- `InventoryManager.java` - Utility methods (US1/US2)

## Exception Flow

```
DAO Layer (PersistenciaException)
    ↓
Service Layer (catches → validates → transforms)
    ↓ DatoInvalidoException
    ↓ DuplicadoException  
    ↓ PersistenciaException
    ↓
UI Layer (catches → displays user-friendly messages)
```

## Key Principles Applied

### SOLID Principles
1. **Single Responsibility**: Each class has one specific purpose
2. **Open/Closed**: Interfaces allow extension without modification
3. **Liskov Substitution**: Implementations can replace interfaces
4. **Interface Segregation**: Small, focused interfaces
5. **Dependency Inversion**: Layers depend on abstractions (interfaces)

### Design Patterns
1. **Repository Pattern**: ProductoDAO abstracts data access
2. **Service Layer Pattern**: Business logic separation
3. **Factory Pattern**: ConnectionFactory
4. **DAO Pattern**: Data Access Objects for persistence

## Exception Handling Strategy

### Layer Responsibilities

**DAO Layer**:
- Catches SQLException
- Wraps in PersistenciaException
- Detects duplicate key violations → DuplicadoException
- Uses try-with-resources for proper cleanup

**Service Layer**:
- Validates business rules
- Throws DatoInvalidoException for invalid data
- Propagates PersistenciaException and DuplicadoException
- Does NOT expose technical details

**UI Layer**:
- Catches all exceptions
- Displays user-friendly messages
- Continues application execution
- No technical stack traces shown to user

## Benefits of This Architecture

1. **Maintainability**: Clear separation makes code easy to understand
2. **Testability**: Each layer can be tested independently
3. **Flexibility**: Easy to swap implementations (e.g., different databases)
4. **Reusability**: Service layer can be used by different UIs
5. **Security**: PreparedStatement prevents SQL injection
6. **Error Control**: Custom exceptions provide meaningful error information

## Complete Application Flow Example

### Adding a Product

```
User enters data in UI
    ↓
MainApp.addProduct()
    ↓ validates empty fields
    ↓
InventarioService.agregarProducto()
    ↓ validates business rules (price > 0, stock >= 0)
    ↓ creates Producto object
    ↓
ProductoDAO.crear()
    ↓ opens connection (ConnectionFactory)
    ↓ prepares SQL with PreparedStatement
    ↓ executes INSERT
    ↓ handles duplicate name → DuplicadoException
    ↓ handles SQLException → PersistenciaException
    ↓ closes resources (try-with-resources)
    ↓
Returns Producto with ID
    ↓
Service returns to UI
    ↓
UI displays success message
```

### Error Scenario

```
Duplicate product name entered
    ↓
DAO detects UNIQUE constraint violation
    ↓
Throws DuplicadoException("Product 'X' already exists")
    ↓
Service propagates exception
    ↓
UI catches DuplicadoException
    ↓
Shows user-friendly error dialog
    ↓
Application continues running
```

## File Organization

```
com/nexusshop/
├── domain/
│   └── Producto.java (Entity)
├── repository/
│   ├── Repositorio.java (Generic Interface)
│   ├── ProductoDAO.java (Product Interface)
│   └── ProductoDAOImpl.java (JDBC Implementation)
├── service/
│   ├── InventarioService.java (Service Interface)
│   └── InventarioServiceImpl.java (Service Implementation)
├── ui/
│   ├── MainApp.java (US1/US2 - Arrays/OOP)
│   ├── MainAppJDBC.java (US3 - JDBC)
│   └── MainApp.java (US4 - Final with layers)
├── exceptions/
│   ├── DatoInvalidoException.java
│   ├── DuplicadoException.java
│   └── PersistenciaException.java
└── util/
    ├── ConnectionFactory.java
    └── InventoryManager.java
```

## Summary

This layered architecture provides:
- ✅ Clear separation of concerns
- ✅ Interface-based design
- ✅ Custom exception hierarchy
- ✅ Proper error handling
- ✅ SOLID principles implementation
- ✅ Testable and maintainable code
- ✅ Database independence (via interfaces)
- ✅ Security (PreparedStatement, no SQL injection)

Each layer has well-defined responsibilities and communicates only with adjacent layers, creating a robust and professional application structure.
