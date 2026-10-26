<div align="center">

# 🎓 Student Management System v2.0
### *A Modular, Production-Ready Console Application Built with Clean Java & OOP*

[![Java Version](https://img.shields.io/badge/Java-17%20%7C%2021%20%7C%2025-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Build Status](https://img.shields.io/badge/Build-Passing-brightgreen?style=for-the-badge&logo=githubactions&logoColor=white)]()
[![Tests](https://img.shields.io/badge/Tests-63%2F63%20Passing-success?style=for-the-badge&logo=checkmarx&logoColor=white)]()
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg?style=for-the-badge)](LICENSE)
[![PRs Welcome](https://img.shields.io/badge/PRs-welcome-brightgreen.svg?style=for-the-badge)](CONTRIBUTING.md)

<p align="center">
  <a href="#-features">Features</a> •
  <a href="#-architecture">Architecture</a> •
  <a href="#-project-structure">Project Structure</a> •
  <a href="#-quick-start">Quick Start</a> •
  <a href="#-automated-tests">Automated Tests</a> •
  <a href="#-data-persistence">Data Persistence</a> •
  <a href="#-roadmap">Roadmap</a>
</p>

---

</div>

## 📖 Overview

**Student Management System (SMS) v2.0** is an enterprise-inspired, terminal-based academic records management system developed in modern Java. Engineered around **Object-Oriented Programming (OOP)** principles, clean separation of concerns, and robust error resilience, it elevates standard console applications into a complete software utility.

Whether you are managing classroom enrollments, calculating semester GPAs, filtering department cohorts, or exporting compliance audit reports, SMS v2.0 provides an intuitive and foolproof terminal interface.

---

## ⚡ What's New in Version 2.0?

| Capability | Version 1.0 (Legacy Prototype) | Version 2.0 (Current Release) |
| :--- | :--- | :--- |
| **Architecture** | Single flat package, procedural | Modular layered architecture (`model`, `manager`, `utils`) |
| **Data Model** | ID, Name, Age | ID, Name, Age, Course, **GPA**, **Email** |
| **UI Presentation** | Raw unstructured `println` | **Box-drawing Unicode tables**, visual profile cards, ANSI styling |
| **Search Engine** | Exact ID only | **ID lookup**, **Case-insensitive Name substring**, **Course filter** |
| **Update Safety** | Blind overwrite | **Existence check first**, shows profile, **press Enter to keep values** |
| **Deletion** | Immediate deletion | **Confirmation prompt** (`y/n`) with full student review |
| **Sorting** | Not supported | **Multi-attribute**: ID, Name, GPA, Age (Ascending / Descending) |
| **Analytics** | Raw student count | **Class Average Age, Cumulative GPA, Valedictorian, Department Breakdown** |
| **Data Resilience** | Crash on missing directory | **Auto-directory creation**, **skips corrupted rows safely** |
| **Exports** | None | **Clean CSV Export**, **Formatted Audit Report Generator** |
| **Test Suite** | None | **63 automated test assertions** (`TestRunner.java`) |

---

## 🚀 Features

### 1. ➕ Student Registration
- Enforces strict validation for IDs, names, ages (1–120), GPAs (0.00–4.00), and email format.
- Proactively blocks duplicate student IDs before adding.

### 2. 📋 High-Precision Box-Drawing Tables
- Renders records using clean Unicode border grids with automatic text truncation and alignment:
```
┌──────┬──────────────────────┬─────┬────────────────────────┬──────┬──────────────────────────────┐
│ ID   │ Name                 │ Age │ Course                 │ GPA  │ Email                        │
├──────┼──────────────────────┼─────┼────────────────────────┼──────┼──────────────────────────────┤
│ 101  │ Aarav Sharma         │  20 │ Computer Science       │ 3.85 │ aarav.sharma@example.edu     │
│ 102  │ Diya Patel           │  21 │ Data Science           │ 3.92 │ diya.patel@example.edu       │
│ 103  │ Rohan Verma          │  22 │ Mechanical Engineering │ 3.40 │ rohan.verma@example.edu      │
└──────┴──────────────────────┴─────┴────────────────────────┴──────┴──────────────────────────────┘
```

### 3. 🔍 Multi-Criteria Search & Filtering
- **Search by ID**: Rapid O(n) exact match returning an interactive student profile card.
- **Search by Name**: Substring matching (e.g. searching `"sharma"` or `"aarav"` finds all relevant students).
- **Filter by Course**: Instant department-level filtering (e.g., Computer Science, Data Science).

### 4. ✏️ Non-Destructive Update Workflow
- Validates student existence **before** prompting for inputs.
- Shows current attributes and allows the user to simply press **Enter** to preserve existing values.

### 5. 🗑️ Safe Deletion Guard
- Displays the student record and asks for explicit confirmation (`y/n`) to prevent accidental data loss.

### 6. 📊 Academic Analytics & Statistics
- Instant calculation of:
  - Total student enrollment
  - Average student age
  - Cumulative class GPA
  - Top Academic Performer (Valedictorian)
  - Course enrollment frequency breakdown

### 7. 🔀 Multi-Attribute Sorting Engine
- Sort by **ID** (Ascending / Descending)
- Sort by **Name** (A–Z / Z–A)
- Sort by **GPA** (Honor Roll / Descending or Ascending)
- Sort by **Age** (Youngest to Oldest or Oldest to Youngest)

### 8. 💾 Resilient Persistence & Error Recovery
- Automatic local disk storage in `data/students.txt`.
- Self-healing loader: skips corrupted rows without crashing or losing remaining data.
- Automatically initializes missing parent directories.

### 9. 📤 Export & Audit Reporting
- **Raw CSV Export** (`data/students_export.csv`) for integration with Excel, Google Sheets, or database tools.
- **Formatted Audit Report** (`data/student_audit_report.txt`) with timestamps, statistics, and full roster.

### 10. 🎲 Built-in Sample Generator
- One-click loading of realistic student records for immediate evaluation.

---

## 🏗️ Architecture

The system follows a clean **Separation of Concerns (SoC)** architecture:

```
src/
├── Main.java               # CLI Controller & interactive menu loop
├── model/
│   └── Student.java        # Domain entity (Encapsulation, CSV formatting, validation)
├── manager/
│   └── StudentManager.java # Business logic service (CRUD, Search, Sort, Analytics)
└── utils/
    ├── ConsoleUI.java      # Table formatting, ANSI colors, ASCII art
    ├── FileManager.java    # Persistence layer (CSV I/O, Error tolerance, Exports)
    └── InputValidator.java # Defensive input parsing, regex validation, ranges
```

---

## 📁 Project Structure

```bash
StudentManagementSystem/
│
├── .gitignore              # Git ignore rules for Java, IDEs, and artifacts
├── LICENSE                 # MIT Open-Source License
├── README.md               # Comprehensive project documentation
├── CONTRIBUTING.md         # Open-source contribution guidelines
├── run.bat                 # One-click Windows runner
├── run.sh                  # One-click Linux / macOS runner
├── test.bat                # Windows test suite runner
├── test.sh                 # Linux / macOS test suite runner
│
├── data/                   # Persistent storage directory
│   └── students.txt        # Active CSV database
│
├── src/                    # Source code
│   ├── Main.java           # Entry point
│   ├── model/
│   │   └── Student.java    # Student model
│   ├── manager/
│   │   └── StudentManager.java # Management logic
│   └── utils/
│       ├── ConsoleUI.java  # UI presentation helpers
│       ├── FileManager.java# File storage & export
│       └── InputValidator.java # Validation utilities
│
├── test/                   # Automated testing suite
│   └── TestRunner.java     # 63 unit & integration test assertions
│
└── legacy/                 # Historical archive
    └── v1.0/               # Version 1.0 console prototype archive
        ├── README.md
        └── src/
            ├── Main.java
            └── student.java
```

---

## ⚡ Quick Start

### Prerequisites
- **Java Development Kit (JDK)**: Version 17, 21, or 25+ installed.
  - Verify with: `javac -version` and `java -version`.

---

### Method 1: One-Click Launch Script (Recommended)

#### On Windows:
Double-click `run.bat` or run:
```cmd
run.bat
```

#### On Linux / macOS:
```bash
chmod +x run.sh
./run.sh
```

---

### Method 2: Manual Terminal Commands

1. **Compile all source files:**
   ```bash
   javac -d out src/model/*.java src/utils/*.java src/manager/*.java src/*.java
   ```

2. **Run the application:**
   ```bash
   java -cp out Main
   ```

---

### Method 3: Opening in IDEs
- **IntelliJ IDEA**: Open the project folder `StudentManagementSystem`. Mark `src` as *Sources Root*. Run `Main.java`.
- **VS Code**: Open folder in VS Code with the *Extension Pack for Java*. Press `F5` to run `Main.java`.
- **Eclipse**: Import as an *Existing Java Project*, configure source directory to `src`, and launch.

---

## 🧪 Automated Tests

The project includes a standalone test suite with **63 test assertions** validating:
- Model getters, setters, and CSV formatting.
- Duplicate ID rejection and CRUD integrity.
- Case-insensitive search and course filtering.
- Multi-criteria sorting logic (Ascending & Descending).
- Analytics (average age, average GPA, top student, course distribution).
- File persistence round-trip and corrupted line resilience.
- CSV and summary report exports.

### Running the Test Suite:

#### Windows:
```cmd
test.bat
```

#### Linux / macOS:
```bash
chmod +x test.sh
./test.sh
```

#### Direct Java Command:
```bash
javac -d out test/TestRunner.java src/model/*.java src/utils/*.java src/manager/*.java src/*.java
java -cp out TestRunner
```

**Test Output:**
```
============================================================
       RUNNING AUTOMATED TEST SUITE - SMS v2.0
============================================================
...
============================================================
TEST SUMMARY: Total: 63 | Passed: 63 | Failed: 0
============================================================
✅ All tests passed successfully!
```

---

## 💾 Data Persistence Format

Records are stored in `data/students.txt` in a clean CSV format:
```csv
101,Aarav Sharma,20,Computer Science,3.85,aarav.sharma@example.edu
102,Diya Patel,21,Data Science,3.92,diya.patel@example.edu
103,Rohan Verma,22,Mechanical Engineering,3.40,rohan.verma@example.edu
```

> [!NOTE]
> **Backward Compatibility**: If an older 4-column record (`id,name,age,course`) is loaded, the system automatically assigns default values (`gpa = 0.0`, `email = "N/A"`) without errors.

---

## 🗺️ Roadmap & Future Enhancements

- [x] Version 2.0 Modular Architecture & Package Organization
- [x] Box-drawing Unicode table CLI UI
- [x] Multi-criteria search & course filtering
- [x] GPA & Email attributes with academic statistics
- [x] CSV & audit report export capabilities
- [x] Comprehensive automated test suite
- [ ] Version 3.0: Graphical User Interface (JavaFX / Swing)
- [ ] Database integration via JDBC (SQLite / PostgreSQL)
- [ ] REST API backend with Spring Boot

---

## 👤 Author

**Rishi Mathur**
- GitHub: [@itz-rishi](https://github.com/itz-rishi)
- Repository: [StudentManagementSystem-2.0](https://github.com/itz-rishi/StudentManagementSystem-2.0.git)

---

## 📄 License

This project is open-source and licensed under the [MIT License](LICENSE).
Feel free to use, modify, and distribute this project for educational and professional purposes.
