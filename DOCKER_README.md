# Docker Setup for Nexus-Shop US3 and US4

This guide explains how to run User Story 3 and 4 using Docker, eliminating the need to manually configure MySQL and JDBC drivers.

## Prerequisites

- Docker installed
- Docker Compose installed
- X11 server running (for GUI on Linux)

## User Story 3: Run with Docker

### Step 1: Allow X11 connections (Linux/Mac)
```bash
xhost +local:docker
```

### Step 2: Build and run
```bash
# Make sure you're on the US3 branch
git checkout feat/User-Story-3-Mini-shop-with-JDBC

# Build and start
docker-compose up --build
```

### Step 3: Interact with the application
The JOptionPane dialogs will appear on your screen. Use them to:
- Add products
- List inventory
- Update prices
- Update stock
- Delete products
- Search products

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

## User Story 4: Run with Docker

### Step 1: Switch to US4 branch
```bash
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
```

### Step 2: Run
```bash
xhost +local:docker
docker-compose up --build
```

The process is the same as US3, but with enhanced exception handling.

## Database Access

If you want to check the database directly:

### Option 1: Using MySQL client in container
```bash
docker exec -it nexusshop-mysql-us3 mysql -u nexusshop -pnexusshop123 nexusshop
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
# Start US3
git checkout feat/User-Story-3-Mini-shop-with-JDBC
docker-compose up

# Start US4
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
docker-compose up

# Stop
docker-compose down

# View logs
docker-compose logs -f app

# Check database
docker exec -it nexusshop-mysql-us3 mysql -u nexusshop -pnexusshop123 nexusshop -e "SELECT * FROM productos;"
```

## What Docker Does

1. **MySQL Container**: 
   - Creates nexusshop database
   - Creates nexusshop user with password
   - Initializes schema from schema.sql
   - Exposes port 3306

2. **App Container**:
   - Compiles Java application
   - Downloads MySQL Connector/J automatically
   - Creates db.properties with correct settings
   - Connects to MySQL container
   - Runs MainAppJDBC

## Benefits of Docker Approach

✅ No manual MySQL installation  
✅ No manual JDBC driver download  
✅ No manual db.properties configuration  
✅ Consistent environment across machines  
✅ Easy cleanup and restart  
✅ Database data persists between runs  
✅ One command to start everything  

## Notes

- The application will wait for MySQL to be fully ready before starting
- Database data persists in a Docker volume named `mysql_data`
- Each user story (US3 and US4) uses the same Docker setup
- The container will exit when you close the JOptionPane dialogs
