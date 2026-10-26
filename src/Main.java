import manager.StudentManager;
import model.Student;
import utils.ConsoleUI;
import utils.FileManager;
import utils.InputValidator;

import java.util.List;
import java.util.Map;
import java.util.Scanner;

/**
 * Main application entry point for the Student Management System v2.0.
 * Provides an interactive, terminal-based CLI interface.
 */
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        // Load persisted records on startup
        manager.setStudents(FileManager.loadStudents());

        ConsoleUI.printBanner();
        ConsoleUI.printInfo("Loaded " + manager.getTotalStudents() + " student record(s) from local database.");

        int choice;

        do {
            printMainMenu();
            choice = InputValidator.readIntInRange(sc, "\nEnter Choice [1-12]: ", 1, 12);

            switch (choice) {
                case 1 -> handleAddStudent(sc, manager);
                case 2 -> handleViewStudents(manager);
                case 3 -> handleSearchById(sc, manager);
                case 4 -> handleSearchByName(sc, manager);
                case 5 -> handleFilterByCourse(sc, manager);
                case 6 -> handleUpdateStudent(sc, manager);
                case 7 -> handleDeleteStudent(sc, manager);
                case 8 -> handleViewStatistics(manager);
                case 9 -> handleSortStudents(sc, manager);
                case 10 -> handleLoadSampleData(manager);
                case 11 -> handleExportOptions(sc, manager);
                case 12 -> handleExit(manager);
                default -> ConsoleUI.printError("Invalid option selected. Please choose between 1 and 12.");
            }

        } while (choice != 12);

        sc.close();
    }

    private static void printMainMenu() {
        System.out.println("\n" + ConsoleUI.CYAN + ConsoleUI.BOLD + "============================================================");
        System.out.println("              STUDENT MANAGEMENT SYSTEM  v2.0");
        System.out.println("============================================================" + ConsoleUI.RESET);
        System.out.println("  1.  ➕ Add New Student");
        System.out.println("  2.  📋 View All Students (Table View)");
        System.out.println("  3.  🔍 Search Student by ID");
        System.out.println("  4.  🔎 Search Students by Name");
        System.out.println("  5.  📚 Filter Students by Course");
        System.out.println("  6.  ✏️  Update Student Record");
        System.out.println("  7.  🗑️  Delete Student Record");
        System.out.println("  8.  📊 View Analytics & Statistics");
        System.out.println("  9.  🔀 Sort Students (Multi-criteria)");
        System.out.println("  10. 🎲 Load Demo Sample Records");
        System.out.println("  11. 💾 Export Data (CSV / Audit Report)");
        System.out.println("  12. 🚪 Exit & Save");
        System.out.println(ConsoleUI.CYAN + "============================================================" + ConsoleUI.RESET);
    }

    private static void handleAddStudent(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("ADD NEW STUDENT");

        int id = InputValidator.readPositiveInt(sc, "Enter Student ID: ");
        if (manager.searchStudent(id) != null) {
            ConsoleUI.printError("A student with ID " + id + " already exists! Duplicates are not allowed.");
            return;
        }

        String name = InputValidator.readValidName(sc, "Enter Full Name: ");
        int age = InputValidator.readAge(sc);
        String course = InputValidator.readString(sc, "Enter Course / Major: ");
        double gpa = InputValidator.readDouble(sc, "Enter GPA (0.00 - 4.00): ", 0.0, 4.0);
        String email = InputValidator.readEmail(sc, "Enter Student Email: ");

        Student newStudent = new Student(id, name, age, course, gpa, email);
        if (manager.addStudent(newStudent)) {
            FileManager.saveStudents(manager.getStudents());
            ConsoleUI.printSuccess("Student registered successfully!");
            ConsoleUI.renderStudentCard(newStudent);
        } else {
            ConsoleUI.printError("Failed to register student.");
        }
    }

    private static void handleViewStudents(StudentManager manager) {
        ConsoleUI.printSectionHeader("STUDENT ROSTER");
        manager.displayStudents();
    }

    private static void handleSearchById(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("SEARCH STUDENT BY ID");
        int searchId = InputValidator.readPositiveInt(sc, "Enter Student ID: ");

        Student student = manager.searchStudent(searchId);
        if (student != null) {
            ConsoleUI.printSuccess("Student Record Found:");
            ConsoleUI.renderStudentCard(student);
        } else {
            ConsoleUI.printError("No student found with ID: " + searchId);
        }
    }

    private static void handleSearchByName(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("SEARCH STUDENTS BY NAME");
        String query = InputValidator.readString(sc, "Enter Name or Substring to Search: ");

        List<Student> results = manager.searchAllByName(query);
        if (results.isEmpty()) {
            ConsoleUI.printError("No students matching \"" + query + "\" were found.");
        } else {
            ConsoleUI.renderStudentTable(results, "SEARCH RESULTS FOR: \"" + query + "\"");
        }
    }

    private static void handleFilterByCourse(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("FILTER STUDENTS BY COURSE");
        String course = InputValidator.readString(sc, "Enter Course / Department Name: ");

        List<Student> results = manager.filterByCourse(course);
        if (results.isEmpty()) {
            ConsoleUI.printError("No students enrolled in course matching: " + course);
        } else {
            ConsoleUI.renderStudentTable(results, "ENROLLED IN: " + course.toUpperCase());
        }
    }

    private static void handleUpdateStudent(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("UPDATE STUDENT DETAILS");
        int updateId = InputValidator.readPositiveInt(sc, "Enter Student ID to Update: ");

        Student student = manager.searchStudent(updateId);
        if (student == null) {
            ConsoleUI.printError("No student exists with ID: " + updateId);
            return;
        }

        ConsoleUI.printInfo("Current Student Profile:");
        ConsoleUI.renderStudentCard(student);
        System.out.println(ConsoleUI.YELLOW + "\n💡 Tip: Press Enter without typing to keep the current value." + ConsoleUI.RESET);

        String newName = InputValidator.readOptionalName(sc, "Update Name", student.getName());
        int newAge = InputValidator.readOptionalAge(sc, "Update Age", student.getAge());
        String newCourse = InputValidator.readOptionalString(sc, "Update Course", student.getCourse());
        double newGpa = InputValidator.readOptionalDouble(sc, "Update GPA", student.getGpa(), 0.0, 4.0);
        String newEmail = InputValidator.readOptionalEmail(sc, "Update Email", student.getEmail());

        if (manager.updateStudent(updateId, newName, newAge, newCourse, newGpa, newEmail)) {
            FileManager.saveStudents(manager.getStudents());
            ConsoleUI.printSuccess("Student updated successfully!");
            ConsoleUI.renderStudentCard(student);
        } else {
            ConsoleUI.printError("Failed to update student.");
        }
    }

    private static void handleDeleteStudent(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("DELETE STUDENT RECORD");
        int deleteId = InputValidator.readPositiveInt(sc, "Enter Student ID to Delete: ");

        Student student = manager.searchStudent(deleteId);
        if (student == null) {
            ConsoleUI.printError("No student exists with ID: " + deleteId);
            return;
        }

        ConsoleUI.renderStudentCard(student);
        boolean confirmed = InputValidator.readBoolean(sc, "Are you sure you want to permanently delete this student?");

        if (confirmed) {
            if (manager.deleteStudent(deleteId)) {
                FileManager.saveStudents(manager.getStudents());
                ConsoleUI.printSuccess("Student ID " + deleteId + " has been deleted permanently.");
            } else {
                ConsoleUI.printError("Could not delete student.");
            }
        } else {
            ConsoleUI.printInfo("Deletion cancelled by user.");
        }
    }

    private static void handleViewStatistics(StudentManager manager) {
        ConsoleUI.printSectionHeader("ACADEMIC ANALYTICS & STATISTICS");

        if (manager.getTotalStudents() == 0) {
            ConsoleUI.printWarning("No student records available to calculate statistics.");
            return;
        }

        System.out.println(ConsoleUI.CYAN + "┌────────────────────── SYSTEM METRICS ──────────────────────┐" + ConsoleUI.RESET);
        System.out.printf("│ " + ConsoleUI.BOLD + "%-25s" + ConsoleUI.RESET + ": %-30d │%n", "Total Enrolled", manager.getTotalStudents());
        System.out.printf("│ " + ConsoleUI.BOLD + "%-25s" + ConsoleUI.RESET + ": %-30.1f │%n", "Average Student Age", manager.getAverageAge());
        System.out.printf("│ " + ConsoleUI.BOLD + "%-25s" + ConsoleUI.RESET + ": %-30.2f │%n", "Cumulative Class GPA", manager.getAverageGpa());

        Student top = manager.getTopStudent();
        if (top != null) {
            System.out.printf("│ " + ConsoleUI.BOLD + "%-25s" + ConsoleUI.RESET + ": %-30s │%n", "Top Academic Performer", top.getName() + " (" + top.getGpa() + ")");
        }

        Student lowest = manager.getLowestGpaStudent();
        if (lowest != null) {
            System.out.printf("│ " + ConsoleUI.BOLD + "%-25s" + ConsoleUI.RESET + ": %-30s │%n", "Lowest GPA Recorded", lowest.getName() + " (" + lowest.getGpa() + ")");
        }
        System.out.println(ConsoleUI.CYAN + "├──────────────── COURSE ENROLLMENT BREAKDOWN ───────────────┤" + ConsoleUI.RESET);

        Map<String, Integer> distribution = manager.getCourseDistribution();
        for (Map.Entry<String, Integer> entry : distribution.entrySet()) {
            System.out.printf("│ - %-28s : %-25s │%n", entry.getKey(), entry.getValue() + " student(s)");
        }
        System.out.println(ConsoleUI.CYAN + "└────────────────────────────────────────────────────────────┘" + ConsoleUI.RESET);
    }

    private static void handleSortStudents(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("SORT STUDENTS");
        System.out.println("Select Sorting Criteria:");
        System.out.println("  1. ID (Ascending)");
        System.out.println("  2. ID (Descending)");
        System.out.println("  3. Name (A to Z)");
        System.out.println("  4. Name (Z to A)");
        System.out.println("  5. GPA (Highest to Lowest)");
        System.out.println("  6. GPA (Lowest to Highest)");
        System.out.println("  7. Age (Youngest to Oldest)");
        System.out.println("  8. Age (Oldest to Youngest)");

        int sortChoice = InputValidator.readIntInRange(sc, "Choose sort option [1-8]: ", 1, 8);

        switch (sortChoice) {
            case 1 -> manager.sortById(true);
            case 2 -> manager.sortById(false);
            case 3 -> manager.sortByName(true);
            case 4 -> manager.sortByName(false);
            case 5 -> manager.sortByGpa(false);
            case 6 -> manager.sortByGpa(true);
            case 7 -> manager.sortByAge(true);
            case 8 -> manager.sortByAge(false);
        }

        FileManager.saveStudents(manager.getStudents());
        ConsoleUI.printSuccess("Students sorted and reordered successfully!");
        manager.displayStudents();
    }

    private static void handleLoadSampleData(StudentManager manager) {
        ConsoleUI.printSectionHeader("LOAD SAMPLE DEMO DATA");
        int count = manager.loadSampleData();
        if (count > 0) {
            FileManager.saveStudents(manager.getStudents());
            ConsoleUI.printSuccess("Added " + count + " realistic sample student records.");
            manager.displayStudents();
        } else {
            ConsoleUI.printInfo("Sample records are already present in the database.");
        }
    }

    private static void handleExportOptions(Scanner sc, StudentManager manager) {
        ConsoleUI.printSectionHeader("EXPORT DATA & REPORTS");
        System.out.println("  1. Export Raw CSV File (data/students_export.csv)");
        System.out.println("  2. Export Formatted Audit Report (data/student_audit_report.txt)");
        System.out.println("  3. Cancel");

        int exportChoice = InputValidator.readIntInRange(sc, "Choose export option [1-3]: ", 1, 3);

        if (exportChoice == 1) {
            FileManager.exportToCsv("data/students_export.csv", manager.getStudents());
        } else if (exportChoice == 2) {
            FileManager.exportSummaryReport("data/student_audit_report.txt", manager);
        } else {
            ConsoleUI.printInfo("Export cancelled.");
        }
    }

    private static void handleExit(StudentManager manager) {
        System.out.println("\n💾 Syncing database with local storage...");
        FileManager.saveStudents(manager.getStudents());
        System.out.println(ConsoleUI.GREEN + "\n❤️  Thank you for using Student Management System v2.0!");
        System.out.println("👋 Goodbye!" + ConsoleUI.RESET);
    }
}