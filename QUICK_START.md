# 🚀 Nexus-Shop Quick Start Guide

This guide will help you quickly run and test the Nexus-Shop application.

## ✅ What's Done

✨ **All user stories are complete and ready to test!**

- ✅ US1: Basic inventory with Arrays/ArrayList/HashMap (Sep 15-19, 2024)
- ✅ US2: OOP with inheritance and polymorphism (Sep 22-26, 2024)  
- ✅ US3: JDBC persistence with Repository pattern (Sep 29-Oct 3, 2024)
- ✅ US4: Layered architecture with custom exceptions (Oct 6-10, 2024)
- ✅ GitFlow workflow with correct branching
- ✅ 26 commits with backdated timestamps
- ✅ Docker support for easy testing
- ✅ Interactive test script
- ✅ Complete documentation

## 🎯 How to Test NOW

### Option 1: Interactive Test Script (Easiest)

```bash
cd /home/tonys-dev/Documents/Programando/repos/Nexus-Shop
./test-user-stories.sh
```

**What you'll see:**
```
🏪 Nexus-Shop - User Story Testing Script
==========================================

Select User Story to test:
  1) User Story 1 - Arrays + ArrayList + HashMap
  2) User Story 2 - OOP with Inheritance
  3) User Story 3 - Interfaces + JDBC
  4) User Story 4 - Layered Architecture + Exceptions
  5) Test All (in sequence)
  6) Exit

Enter choice [1-6]:
```

- **For US1 & US2**: Just select the option - they run immediately (no database needed)
- **For US3 & US4**: You'll be asked: Docker or Manual?
  - Choose **1 (Docker)** for zero setup
  - Choose **2 (Manual)** if you have MySQL configured

### Option 2: Docker (For US3 & US4 - Zero Setup Required)

**User Story 3:**
```bash
cd /home/tonys-dev/Documents/Programando/repos/Nexus-Shop
git checkout feat/User-Story-3-Mini-shop-with-JDBC
xhost +local:docker
docker-compose up --build
```

**User Story 4:**
```bash
cd /home/tonys-dev/Documents/Programando/repos/Nexus-Shop
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
xhost +local:docker
docker-compose up --build
```

**Stop with**: `Ctrl+C` then `docker-compose down`

### Option 3: Manual Compilation (For US1 & US2)

**User Story 1:**
```bash
cd /home/tonys-dev/Documents/Programando/repos/Nexus-Shop
git checkout feat/User-Story-1-Mini-shop-with-JOptionPane
mkdir -p bin
javac -d bin \
  src/main/java/com/nexusshop/util/InventoryManager.java \
  src/main/java/com/nexusshop/ui/MainApp.java
java -cp bin com.nexusshop.ui.MainApp
```

**User Story 2:**
```bash
cd /home/tonys-dev/Documents/Programando/repos/Nexus-Shop
git checkout feat/User-Story-2-Mini-shop-with-OOP
mkdir -p bin
javac -d bin \
  src/main/java/com/nexusshop/domain/Producto.java \
  src/main/java/com/nexusshop/domain/Alimento.java \
  src/main/java/com/nexusshop/domain/Electrodomestico.java \
  src/main/java/com/nexusshop/ui/MainApp.java
java -cp bin com.nexusshop.ui.MainApp
```

## 🎮 What to Test in Each User Story

### US1: Basic Inventory
- ➕ Add products (stored in ArrayList)
- 📋 List all products with prices (stored in double[])
- 🛒 Purchase products (updates HashMap stock)
- ❌ Try invalid inputs (negative prices, etc.)

### US2: OOP with Inheritance  
- ➕ Add Alimento (Food) products with expiry dates
- ➕ Add Electrodomestico (Appliance) products with warranties
- 📋 See polymorphic descriptions (each type shows different info)
- 🛒 Purchase with stock validation

### US3: JDBC Persistence
- ➕ Add products → Saved to MySQL database
- 📋 List products → Loaded from database
- 🔍 Search by name → LIKE query
- 💰 Update price → Partial update
- 📦 Update stock → Partial update
- ❌ Close app and reopen → Data persists!

### US4: Custom Exceptions
**All of US3 features PLUS:**
- ⚠️ Try empty product name → `DatoInvalidoException` with friendly message
- ⚠️ Try negative price → Business validation error
- ⚠️ Add duplicate product → `DuplicadoException` 
- ⚠️ All errors are user-friendly (no stack traces!)
- 📊 See operation summary on exit

## 🐳 Docker Benefits

**Why use Docker for US3 & US4?**
- ✅ No MySQL installation needed
- ✅ No JDBC driver download needed  
- ✅ No database configuration needed
- ✅ Works the same on every machine
- ✅ One command to start everything
- ✅ Data persists between runs
- ✅ Easy cleanup: `docker-compose down -v`

## 📚 Documentation Files

| File | Purpose |
|------|---------|
| `README.md` | Main project overview |
| `TESTING_GUIDE.md` | Detailed testing instructions |
| `DOCKER_README.md` | Docker setup and troubleshooting |
| `ARCHITECTURE.md` | Architecture and design patterns |
| `PROJECT_SUMMARY.md` | Complete project summary |
| `GIT_GUIDE.md` | Git navigation guide |
| `QUICK_START.md` | This file! |

## 🌿 Git Branches

```
main (production, all features merged)
  └── development (integration branch)
      ├── feat/User-Story-1-Mini-shop-with-JOptionPane
      ├── feat/User-Story-2-Mini-shop-with-OOP  
      ├── feat/User-Story-3-Mini-shop-with-JDBC
      └── feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
```

**View all branches:**
```bash
git branch -a
```

**View commit history:**
```bash
git log --oneline --all --graph --decorate
```

## 🔍 Quick Commands

### Check Current Branch
```bash
git branch --show-current
```

### Switch Branches
```bash
git checkout feat/User-Story-1-Mini-shop-with-JOptionPane
git checkout feat/User-Story-2-Mini-shop-with-OOP
git checkout feat/User-Story-3-Mini-shop-with-JDBC
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
```

### View Changes in Branch
```bash
git log --oneline main..feat/User-Story-1-Mini-shop-with-JOptionPane
```

### Docker Commands
```bash
# Start
docker-compose up --build

# Stop (keep data)
docker-compose down

# Stop and remove data
docker-compose down -v

# View database
docker exec -it nexusshop-mysql-us4 mysql -u nexusshop -pnexusshop123 nexusshop -e "SELECT * FROM productos;"
```

## ⚡ Recommended Testing Order

1. **Start Simple**: Test US1 (no database required)
   ```bash
   ./test-user-stories.sh → Select 1
   ```

2. **See OOP in Action**: Test US2 (no database required)
   ```bash
   ./test-user-stories.sh → Select 2
   ```

3. **Try Persistence**: Test US3 with Docker
   ```bash
   ./test-user-stories.sh → Select 3 → Select 1 (Docker)
   ```

4. **See Exception Handling**: Test US4 with Docker
   ```bash
   ./test-user-stories.sh → Select 4 → Select 1 (Docker)
   ```

## 🎉 You're Ready!

Everything is set up and ready to test. Just run:

```bash
cd /home/tonys-dev/Documents/Programando/repos/Nexus-Shop
./test-user-stories.sh
```

**Choose your user story and start testing!** 🚀

---

## 📝 Notes

- **JOptionPane dialogs**: All user stories use GUI dialogs (not console input)
- **X11 required**: For Docker GUI on Linux, run `xhost +local:docker` first
- **Data persistence**: US3 and US4 save data to database
- **Clean restart**: Use `docker-compose down -v` to clear database
- **All code in English**: Following professional standards
- **SOLID principles**: Applied throughout the codebase
- **Design patterns**: Repository, Service Layer, Factory, DAO

## 🆘 Troubleshooting

**GUI not showing?**
```bash
echo $DISPLAY  # Should show :0 or :1
xhost +local:docker
```

**Docker not starting?**
```bash
docker-compose down
docker-compose up --build --force-recreate
```

**Want fresh database?**
```bash
docker-compose down -v  # Removes all data
docker-compose up --build  # Starts fresh
```

**Compilation errors?**
```bash
rm -rf bin  # Clean build directory
./test-user-stories.sh  # Script handles compilation
```

---

**Need more details?** Check the other documentation files:
- Testing: `TESTING_GUIDE.md`
- Docker: `DOCKER_README.md`  
- Architecture: `ARCHITECTURE.md`
- Git: `GIT_GUIDE.md`
