package utils;

import model.Student;

import java.util.List;
import java.util.Map;

/**
 * Utility for formatted console presentation, including banners,
 * box-drawing tables, and visual cards.
 */
public class ConsoleUI {

    // ANSI Colors for enhanced terminal display
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String CYAN = "\u001B[36m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String RED = "\u001B[31m";
    public static final String BLUE = "\u001B[34m";
    public static final String PURPLE = "\u001B[35m";

    public static void printBanner() {
        System.out.println(CYAN + BOLD);
        System.out.println("  ╔════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("  ║               🎓  STUDENT MANAGEMENT SYSTEM  v2.0 - PROFESSIONAL EDITION               ║");
        System.out.println("  ╚════════════════════════════════════════════════════════════════════════════════════════╝" + RESET);
    }

    public static void printSectionHeader(String title) {
        System.out.println("\n" + CYAN + BOLD + "─── [ " + title + " ] " + "─".repeat(Math.max(1, 65 - title.length())) + RESET + "\n");
    }

    public static void printSuccess(String message) {
        System.out.println(GREEN + "✅ " + message + RESET);
    }

    public static void printError(String message) {
        System.out.println(RED + "❌ " + message + RESET);
    }

    public static void printWarning(String message) {
        System.out.println(YELLOW + "⚠️  " + message + RESET);
    }

    public static void printInfo(String message) {
        System.out.println(BLUE + "ℹ️  " + message + RESET);
    }

    /**
     * Renders a list of students in a high-precision ASCII/Unicode box-drawing table.
     */
    public static void renderStudentTable(List<Student> students, String tableTitle) {
        if (students == null || students.isEmpty()) {
            printWarning("No student records available to display.");
            return;
        }

        if (tableTitle != null && !tableTitle.isEmpty()) {
            System.out.println(BOLD + "\n📋 " + tableTitle + " (" + students.size() + " record" + (students.size() == 1 ? "" : "s") + ")" + RESET);
        }

        int idWidth = 7;
        int nameWidth = 22;
        int ageWidth = 6;
        int courseWidth = 24;
        int gpaWidth = 7;
        int emailWidth = 28;

        String topBorder = "┌" + "─".repeat(idWidth) + "┬" + "─".repeat(nameWidth) + "┬" + "─".repeat(ageWidth)
                + "┬" + "─".repeat(courseWidth) + "┬" + "─".repeat(gpaWidth) + "┬" + "─".repeat(emailWidth) + "┐";

        String midBorder = "├" + "─".repeat(idWidth) + "┼" + "─".repeat(nameWidth) + "┼" + "─".repeat(ageWidth)
                + "┼" + "─".repeat(courseWidth) + "┼" + "─".repeat(gpaWidth) + "┼" + "─".repeat(emailWidth) + "┤";

        String botBorder = "└" + "─".repeat(idWidth) + "┴" + "─".repeat(nameWidth) + "┴" + "─".repeat(ageWidth)
                + "┴" + "─".repeat(courseWidth) + "┴" + "─".repeat(gpaWidth) + "┴" + "─".repeat(emailWidth) + "┘";

        System.out.println(CYAN + topBorder + RESET);
        System.out.printf(
                CYAN + "│" + BOLD + " %-5s " + CYAN + "│" + BOLD + " %-20s " + CYAN + "│" + BOLD + " %-4s " + CYAN
                        + "│" + BOLD + " %-22s " + CYAN + "│" + BOLD + " %-5s " + CYAN + "│" + BOLD + " %-26s " + CYAN + "│%n" + RESET,
                "ID", "Name", "Age", "Course", "GPA", "Email"
        );
        System.out.println(CYAN + midBorder + RESET);

        for (Student s : students) {
            String name = truncate(s.getName(), nameWidth - 2);
            String course = truncate(s.getCourse(), courseWidth - 2);
            String email = truncate(s.getEmail(), emailWidth - 2);

            System.out.printf(
                    "│ %-5d │ %-20s │ %-4d │ %-22s │ %-5.2f │ %-26s │%n",
                    s.getId(), name, s.getAge(), course, s.getGpa(), email
            );
        }

        System.out.println(CYAN + botBorder + RESET);
    }

    /**
     * Renders a detailed single student profile card.
     */
    public static void renderStudentCard(Student student) {
        if (student == null) {
            printError("Student details not found.");
            return;
        }

        System.out.println(CYAN + "┌────────────────── STUDENT PROFILE ──────────────────┐" + RESET);
        System.out.printf("│ " + BOLD + "%-15s" + RESET + ": %-33s │%n", "ID", student.getId());
        System.out.printf("│ " + BOLD + "%-15s" + RESET + ": %-33s │%n", "Name", truncate(student.getName(), 33));
        System.out.printf("│ " + BOLD + "%-15s" + RESET + ": %-33s │%n", "Age", student.getAge() + " years");
        System.out.printf("│ " + BOLD + "%-15s" + RESET + ": %-33s │%n", "Course", truncate(student.getCourse(), 33));
        System.out.printf("│ " + BOLD + "%-15s" + RESET + ": %-33s │%n", "GPA", String.format("%.2f / 4.00", student.getGpa()));
        System.out.printf("│ " + BOLD + "%-15s" + RESET + ": %-33s │%n", "Email", truncate(student.getEmail(), 33));
        System.out.println(CYAN + "└─────────────────────────────────────────────────────┘" + RESET);
    }

    /**
     * Truncates a string to fit column widths.
     */
    private static String truncate(String text, int maxLength) {
        if (text == null) return "";
        if (text.length() <= maxLength) return text;
        if (maxLength <= 3) return text.substring(0, maxLength);
        return text.substring(0, maxLength - 3) + "...";
    }
}
