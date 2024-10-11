# Docker Setup for Nexus-Shop US3 and US4

This guide explains how to run User Story 3 and 4 using Docker, eliminating the need to manually configure MySQL and JDBC drivers.

## Prerequisites

- Docker installed
- Docker Compose installed
- X11 server running (for GUI on Linux)

## User Story 4: Run with Docker (Layered Architecture + Custom Exceptions)

### Step 1: Allow X11 connections (Linux/Mac)
```bash
xhost +local:docker
```

### Step 2: Build and run
```bash
# Make sure you're on the US4 branch
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions

# Build and start
docker-compose up --build
```

### Step 3: Interact with the application
The JOptionPane dialogs will appear on your screen. 

**Test the enhanced exception handling:**
- Try adding a product with empty name → See DatoInvalidoException
- Try negative price → See business rule validation
- Try duplicate product name → See DuplicadoException
- All errors show user-friendly messages (no stack traces!)

### Step 4: Stop the application
Press `Ctrl+C` in the terminal, then:
```bash
docker-compose down
```

### Step 5: Clean up (optional)
To remove database data:
```bash
docker-compose down -v
```

## User Story 3: Run with Docker

### Step 1: Switch to US3 branch
```bash
git checkout feat/User-Story-3-Mini-shop-with-JDBC
```

### Step 2: Run
```bash
xhost +local:docker
docker-compose up --build
```

The process is the same as US4, but without the custom exception handling.

## Database Access

If you want to check the database directly:

### Option 1: Using MySQL client in container
```bash
# For US3
docker exec -it nexusshop-mysql-us3 mysql -u nexusshop -pnexusshop123 nexusshop

# For US4
docker exec -it nexusshop-mysql-us4 mysql -u nexusshop -pnexusshop123 nexusshop
```

### Option 2: From host (if MySQL client installed)
```bash
mysql -h 127.0.0.1 -P 3306 -u nexusshop -pnexusshop123 nexusshop
```

### Useful SQL commands
```sql
-- View all products
SELECT * FROM productos;

-- Count products
SELECT COUNT(*) FROM productos;

-- View table structure
DESCRIBE productos;

-- Clear all data (for fresh start)
DELETE FROM productos;

-- Test UNIQUE constraint
INSERT INTO productos (nombre, precio, stock) VALUES ('Test', 10.00, 5);
INSERT INTO productos (nombre, precio, stock) VALUES ('Test', 20.00, 10);  -- Will fail
```

## Troubleshooting

### GUI not showing
1. Check X11 is running: `echo $DISPLAY`
2. Allow Docker access: `xhost +local:docker`
3. On WSL2, install VcXsrv or X410
4. On Mac, install XQuartz

### Cannot connect to MySQL
```bash
# Check if MySQL is healthy
docker-compose ps

# View logs
docker-compose logs mysql

# Restart
docker-compose restart mysql
```

### Compilation errors
```bash
# Rebuild from scratch
docker-compose down
docker-compose build --no-cache
docker-compose up
```

### Database persists between runs
This is intentional! Data is saved in a Docker volume.
To start fresh:
```bash
docker-compose down -v  # Remove volumes
docker-compose up --build
```

## Quick Commands

```bash
# Start US4 (Layered Architecture + Exceptions)
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
docker-compose up

# Start US3 (JDBC)
git checkout feat/User-Story-3-Mini-shop-with-JDBC
docker-compose up

# Stop
docker-compose down

# View logs
docker-compose logs -f app

# Check database (adjust container name for US3/US4)
docker exec -it nexusshop-mysql-us4 mysql -u nexusshop -pnexusshop123 nexusshop -e "SELECT * FROM productos;"
```

## What Docker Does

1. **MySQL Container**: 
   - Creates nexusshop database
   - Creates nexusshop user with password
   - Initializes schema from schema.sql
   - Exposes port 3306

2. **App Container**:
   - Compiles Java application with all layers
   - Downloads MySQL Connector/J automatically
   - Creates db.properties with correct settings
   - Connects to MySQL container
   - Runs MainAppJDBC

## Testing Custom Exceptions (US4)

When running US4, test these scenarios:

### DatoInvalidoException
1. Try adding product with empty name
2. Try negative price
3. Try negative stock
**Expected**: User-friendly error messages

### DuplicadoException
1. Add product "Apple"
2. Try adding "Apple" again
**Expected**: "Product with name 'Apple' already exists"

### PersistenciaException
1. Stop MySQL: `docker-compose stop mysql`
2. Try any operation in the app
**Expected**: Database connection error (not SQLException details)

### Exception Flow Verification
- Errors are caught and handled gracefully
- Application continues running after errors
- No technical stack traces shown to user

## Benefits of Docker Approach

✅ No manual MySQL installation  
✅ No manual JDBC driver download  
✅ No manual db.properties configuration  
✅ Consistent environment across machines  
✅ Easy cleanup and restart  
✅ Database data persists between runs  
✅ One command to start everything  
✅ Same setup works for both US3 and US4  

## Architecture Layers (US4)

When testing US4, remember the architecture:

```
UI Layer (MainAppJDBC)
    ↓ catches exceptions
    ↓ displays friendly messages
Service Layer (InventarioServiceImpl)
    ↓ validates business rules
    ↓ throws DatoInvalidoException
    ↓ propagates DuplicadoException
DAO Layer (ProductoDAOImpl)
    ↓ catches SQLException
    ↓ throws PersistenciaException
    ↓ throws DuplicadoException
Database (MySQL in Docker)
```

## Notes

- The application will wait for MySQL to be fully ready before starting
- Database data persists in a Docker volume
- Each user story uses its own container names to avoid conflicts
- The container will exit when you close the JOptionPane dialogs
- US4 includes all exception classes in the compilation
