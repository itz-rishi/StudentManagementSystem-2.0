package utils;

import manager.StudentManager;
import model.Student;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Handles persistent storage and file I/O operations for student records.
 * Supports CSV persistence, error-resilient loading, and report exports.
 */
public class FileManager {

    private static final String DEFAULT_FILE_PATH = "data/students.txt";

    /**
     * Saves all students to the default persistence file.
     */
    public static boolean saveStudents(List<Student> students) {
        return saveStudentsToFile(DEFAULT_FILE_PATH, students, true);
    }

    /**
     * Saves students to a specified file path.
     */
    public static boolean saveStudentsToFile(String filePath, List<Student> students, boolean silent) {
        File file = new File(filePath);

        // Ensure parent directories exist
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Student student : students) {
                writer.write(student.toCsv());
                writer.newLine();
            }
            if (!silent) {
                ConsoleUI.printSuccess("Saved " + students.size() + " record(s) to " + filePath);
            }
            return true;
        } catch (IOException e) {
            ConsoleUI.printError("Failed to save student records to " + filePath + ": " + e.getMessage());
            return false;
        }
    }

    /**
     * Loads student records from the default persistence file.
     * Tolerant of corrupted lines; skips invalid rows without aborting.
     */
    public static ArrayList<Student> loadStudents() {
        return loadStudentsFromFile(DEFAULT_FILE_PATH);
    }

    /**
     * Loads student records from a specified file.
     */
    public static ArrayList<Student> loadStudentsFromFile(String filePath) {
        ArrayList<Student> students = new ArrayList<>();
        File file = new File(filePath);

        if (!file.exists()) {
            return students;
        }

        int lineNumber = 0;
        int corruptedLines = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#")) {
                    continue;
                }

                try {
                    String[] data = line.split(",");
                    if (data.length >= 4) {
                        int id = Integer.parseInt(data[0].trim());
                        String name = data[1].trim();
                        int age = Integer.parseInt(data[2].trim());
                        String course = data[3].trim();
                        double gpa = 0.0;
                        String email = "N/A";

                        if (data.length >= 5) {
                            gpa = Double.parseDouble(data[4].trim());
                        }
                        if (data.length >= 6) {
                            email = data[5].trim();
                        }

                        students.add(new Student(id, name, age, course, gpa, email));
                    } else {
                        corruptedLines++;
                    }
                } catch (Exception e) {
                    corruptedLines++;
                }
            }

            if (corruptedLines > 0) {
                ConsoleUI.printWarning("Loaded with " + corruptedLines + " skipped corrupted line(s) in " + filePath);
            }

        } catch (IOException e) {
            ConsoleUI.printError("Error loading student records from " + filePath + ": " + e.getMessage());
        }

        return students;
    }

    /**
     * Exports student data to a clean CSV file with standard column headers.
     */
    public static boolean exportToCsv(String exportPath, List<Student> students) {
        File file = new File(exportPath);
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("ID,Name,Age,Course,GPA,Email");
            writer.newLine();

            for (Student s : students) {
                writer.write(s.toCsv());
                writer.newLine();
            }
            ConsoleUI.printSuccess("CSV exported successfully to: " + exportPath);
            return true;
        } catch (IOException e) {
            ConsoleUI.printError("Failed to export CSV: " + e.getMessage());
            return false;
        }
    }

    /**
     * Generates and exports a comprehensive formatted text report.
     */
    public static boolean exportSummaryReport(String reportPath, StudentManager manager) {
        File file = new File(reportPath);
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }

        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String timestamp = dtf.format(LocalDateTime.now());

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("========================================================================\n");
            writer.write("                   STUDENT MANAGEMENT SYSTEM AUDIT REPORT               \n");
            writer.write("========================================================================\n");
            writer.write("Generated At       : " + timestamp + "\n");
            writer.write("Total Students     : " + manager.getTotalStudents() + "\n");
            writer.write(String.format("Average Age        : %.1f years\n", manager.getAverageAge()));
            writer.write(String.format("Average GPA        : %.2f / 4.00\n", manager.getAverageGpa()));

            Student topStudent = manager.getTopStudent();
            if (topStudent != null) {
                writer.write(String.format("Top Performer      : %s (ID: %d) - GPA: %.2f\n",
                        topStudent.getName(), topStudent.getId(), topStudent.getGpa()));
            }

            writer.write("\n----------------- COURSE ENROLLMENT BREAKDOWN -----------------\n");
            Map<String, Integer> courseStats = manager.getCourseDistribution();
            for (Map.Entry<String, Integer> entry : courseStats.entrySet()) {
                writer.write(String.format("  - %-25s : %d student(s)\n", entry.getKey(), entry.getValue()));
            }

            writer.write("\n----------------------- STUDENT ROSTER ------------------------\n");
            writer.write(String.format("%-6s | %-22s | %-4s | %-22s | %-5s | %s\n",
                    "ID", "Name", "Age", "Course", "GPA", "Email"));
            writer.write("-".repeat(85) + "\n");

            for (Student s : manager.getStudents()) {
                writer.write(String.format("%-6d | %-22s | %-4d | %-22s | %-5.2f | %s\n",
                        s.getId(), s.getName(), s.getAge(), s.getCourse(), s.getGpa(), s.getEmail()));
            }

            writer.write("========================================================================\n");
            writer.write("                             END OF REPORT                              \n");
            writer.write("========================================================================\n");

            ConsoleUI.printSuccess("Summary report exported successfully to: " + reportPath);
            return true;
        } catch (IOException e) {
            ConsoleUI.printError("Failed to write report to " + reportPath + ": " + e.getMessage());
            return false;
        }
    }
}