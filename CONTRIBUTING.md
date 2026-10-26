# Contributing to Student Management System v2.0

Thank you for your interest in contributing to the **Student Management System** project! Contributions from the community are warmly welcome.

---

## 🛠 How Can You Contribute?

1. **Reporting Bugs**: Open an issue describing the bug, reproduction steps, and runtime environment.
2. **Suggesting Enhancements**: Propose new features such as a Graphical User Interface (JavaFX / Swing), database integration (SQLite/PostgreSQL), or REST APIs.
3. **Submitting Pull Requests**:
   - Fork the repository.
   - Create a feature branch: `git checkout -b feature/your-feature-name`.
   - Implement your changes following Java best practices and clean code conventions.
   - Run the automated test suite: `java -cp out TestRunner` or `./test.sh` / `test.bat`.
   - Commit your changes with clear, descriptive commit messages.
   - Push to your fork and submit a Pull Request.

---

## 📋 Code Standards

- **Formatting**: Adhere to standard Java naming and coding conventions (CamelCase, meaningful variables).
- **Documentation**: Add Javadoc comments to public classes and methods.
- **Testing**: Ensure all automated tests pass and add new test cases in `test/TestRunner.java` for new capabilities.
- **Backwards Compatibility**: Maintain compatibility with existing data files in `data/students.txt`.
