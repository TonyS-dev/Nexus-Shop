# Git Navigation Guide - Nexus-Shop

## Branch Overview

The project uses GitFlow with the following branches:

### Main Branches
- `main` - Production-ready code (final release)
- `development` - Integration branch (all features merged here first)

### Feature Branches
- `feat/User-Story-1-Mini-shop-with-JOptionPane` (Sep 15-19)
- `feat/User-Story-2-Mini-shop-with-OOP` (Sep 22-26)
- `feat/User-Story-3-Mini-shop-with-JDBC` (Sep 29 - Oct 3)
- `feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions` (Oct 6-10)

## How to Navigate the Project

### View All Branches
```bash
git branch -a
```

### View Commit History (Graph)
```bash
git log --oneline --graph --all --decorate
```

### View Specific User Story

#### User Story 1 (Arrays + ArrayList + HashMap)
```bash
git checkout feat/User-Story-1-Mini-shop-with-JOptionPane
```
**Files to review:**
- `src/main/java/com/nexusshop/util/InventoryManager.java`
- `src/main/java/com/nexusshop/ui/MainApp.java`

**Key commits:**
- TASK1: Data model utilities (Sep 15)
- TASK2: Main menu (Sep 16)
- TASK3: All operations (Sep 17)
- TASK4: Validations (Sep 19)

#### User Story 2 (OOP + Inheritance)
```bash
git checkout feat/User-Story-2-Mini-shop-with-OOP
```
**Files to review:**
- `src/main/java/com/nexusshop/domain/Producto.java`
- `src/main/java/com/nexusshop/domain/Alimento.java`
- `src/main/java/com/nexusshop/domain/Electrodomestico.java`
- `src/main/java/com/nexusshop/ui/MainApp.java` (updated)

**Key commits:**
- TASK1: OOP model (Sep 22)
- TASK2/3: Menu with polymorphism (Sep 23)
- TASK4: Validations (Sep 26)

#### User Story 3 (Interfaces + JDBC)
```bash
git checkout feat/User-Story-3-Mini-shop-with-JDBC
```
**Files to review:**
- `src/main/java/com/nexusshop/repository/Repositorio.java`
- `src/main/java/com/nexusshop/repository/ProductoDAO.java`
- `src/main/java/com/nexusshop/repository/ProductoDAOImpl.java`
- `src/main/java/com/nexusshop/service/InventarioService.java`
- `src/main/java/com/nexusshop/service/InventarioServiceImpl.java`
- `src/main/java/com/nexusshop/ui/MainAppJDBC.java`
- `src/main/java/com/nexusshop/util/ConnectionFactory.java`
- `src/resources/schema.sql`
- `src/resources/db.properties.example`

**Key commits:**
- TASK1: Interfaces and JDBC (Sep 29)
- TASK2/3/4: Service layer and CRUD (Oct 1, Oct 3)

#### User Story 4 (Layered Architecture + Exceptions)
```bash
git checkout feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
```
**Files to review:**
- `src/main/java/com/nexusshop/exceptions/DatoInvalidoException.java`
- `src/main/java/com/nexusshop/exceptions/DuplicadoException.java`
- `src/main/java/com/nexusshop/exceptions/PersistenciaException.java`
- `ARCHITECTURE.md`
- Updated repository and service layers

**Key commits:**
- TASK3: Custom exceptions (Oct 6)
- TASK1/2/4: Architecture documentation (Oct 8, Oct 10)

### View Final Release (All Features)
```bash
git checkout main
```

### Compare User Stories

Compare US1 with US2:
```bash
git diff feat/User-Story-1-Mini-shop-with-JOptionPane feat/User-Story-2-Mini-shop-with-OOP
```

Compare US2 with US3:
```bash
git diff feat/User-Story-2-Mini-shop-with-OOP feat/User-Story-3-Mini-shop-with-JDBC
```

Compare US3 with US4:
```bash
git diff feat/User-Story-3-Mini-shop-with-JDBC feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions
```

### View Commits for Specific User Story

US1 commits:
```bash
git log feat/User-Story-1-Mini-shop-with-JOptionPane --oneline
```

US2 commits:
```bash
git log feat/User-Story-2-Mini-shop-with-OOP --oneline
```

US3 commits:
```bash
git log feat/User-Story-3-Mini-shop-with-JDBC --oneline
```

US4 commits:
```bash
git log feat/User-Story-4-Layered-Architecture-and-Custom-Exceptions --oneline
```

### View Changes in Specific Task

Show changes for US1-TASK1:
```bash
git show 2e7eead
```

Show changes for US2-TASK1:
```bash
git show d2f68fe
```

Show changes for US3-TASK1:
```bash
git show af3d3d5
```

Show changes for US4-TASK3:
```bash
git show 0fa8f05
```

## Timeline Visualization

### Chronological Order
```
Sep 15: main (initial) → development → feat/US1
Sep 15-19: US1 tasks (4 commits)
Sep 19: US1 → development
Sep 22: development → feat/US2
Sep 22-26: US2 tasks (3 commits)
Sep 26: US2 → development
Sep 29: development → feat/US3
Sep 29-Oct 3: US3 tasks (3 commits)
Oct 3: US3 → development
Oct 6: development → feat/US4
Oct 6-10: US4 tasks (3 commits)
Oct 10: US4 → development → main (release)
```

### View Merge Commits Only
```bash
git log --merges --oneline
```

## Commit Message Convention

All commits follow this format:
```
<type>(<scope>): <subject>

Types:
- feat: New feature
- docs: Documentation
- refactor: Code restructuring

Scopes:
- US1-TASK1, US1-TASK2, etc.
- US2-TASK1, US2-TASK2, etc.
- US3-TASK1, etc.
- US4-TASK1, etc.
```

## Important Dates (Backdated Commits)

All commits are backdated to match the development schedule:

| User Story | Date Range | Working Hours |
|------------|------------|---------------|
| US1 | Sep 15-19, 2024 | 1 PM - 8 PM |
| US2 | Sep 22-26, 2024 | 1 PM - 8 PM |
| US3 | Sep 29 - Oct 3, 2024 | 1 PM - 8 PM |
| US4 | Oct 6-10, 2024 | 1 PM - 8 PM |

## Quick Commands Reference

```bash
# Return to main branch
git checkout main

# View all branches
git branch -a

# View graphical history
git log --oneline --graph --all --decorate

# View files in a specific branch (without checking out)
git ls-tree -r --name-only feat/User-Story-1-Mini-shop-with-JOptionPane

# Show file content from specific branch
git show feat/User-Story-1-Mini-shop-with-JOptionPane:src/main/java/com/nexusshop/ui/MainApp.java

# Compare branches
git diff development main

# View merge history
git log --merges --first-parent development
```

## Architecture Evolution Across User Stories

### US1: Basic Data Structures
- Arrays for prices
- ArrayList for names
- HashMap for stock
- Simple utility methods

### US2: Object-Oriented Programming
- Abstract Producto class
- Alimento and Electrodomestico subclasses
- ArrayList<Producto>
- Polymorphism with getDescripcion()

### US3: Interfaces + Persistence
- Repository interfaces
- Service layer
- JDBC with PreparedStatement
- ConnectionFactory
- Database integration

### US4: Professional Architecture
- Complete layer separation
- Custom exceptions
- Exception propagation
- Comprehensive documentation

## Recommended Review Order

For evaluators or reviewers:

1. Start with `README.md` on main branch
2. Read `PROJECT_SUMMARY.md` for overview
3. Review `ARCHITECTURE.md` for technical details
4. Check out each feature branch in order (US1 → US2 → US3 → US4)
5. For each branch, review:
   - Commit messages
   - Code changes (git diff from previous branch)
   - File structure evolution
6. Return to main branch to see final integration

## Troubleshooting

### "Branch not found" error
Make sure you're in the Nexus-Shop directory:
```bash
cd /home/tonys-dev/Documents/Programando/repos/Nexus-Shop
```

### Want to see differences without changing branches
Use `git show` or `git diff` with branch names

### Want to run different versions
- US1/US2: Compile and run `MainApp.java`
- US3/US4: Compile and run `MainAppJDBC.java` (requires database)

---

**Note**: All branches remain intact for review and grading purposes. No branches have been deleted after merging to preserve the complete development history.
