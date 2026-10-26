package utils;

import java.util.Scanner;
import java.util.regex.Pattern;

/**
 * Robust input reader and validator for user console interactions.
 * Handles parsing exceptions, boundary limits, and regex format validations.
 */
public class InputValidator {

    private static final Pattern EMAIL_PATTERN = Pattern.compile(
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}$"
    );

    private static final Pattern NAME_PATTERN = Pattern.compile(
            "^[A-Za-z .'-]{2,50}$"
    );

    /**
     * Reads any integer safely.
     */
    public static int readInt(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                ConsoleUI.printError("Invalid integer! Please enter a valid whole number.");
            }
        }
    }

    /**
     * Reads a strictly positive integer (> 0), ideal for student IDs.
     */
    public static int readPositiveInt(Scanner sc, String message) {
        while (true) {
            int val = readInt(sc, message);
            if (val > 0) {
                return val;
            }
            ConsoleUI.printError("Value must be a positive integer greater than zero!");
        }
    }

    /**
     * Reads an integer within a specified range [min, max].
     */
    public static int readIntInRange(Scanner sc, String message, int min, int max) {
        while (true) {
            int val = readInt(sc, message);
            if (val >= min && val <= max) {
                return val;
            }
            ConsoleUI.printError("Please enter a number between " + min + " and " + max + ".");
        }
    }

    /**
     * Reads a non-empty string.
     */
    public static String readString(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            ConsoleUI.printError("Input cannot be blank or whitespace only!");
        }
    }

    /**
     * Reads a person's name with basic validation (letters, spaces, dots, hyphens; min 2 chars).
     */
    public static String readValidName(Scanner sc, String message) {
        while (true) {
            String name = readString(sc, message);
            if (NAME_PATTERN.matcher(name).matches()) {
                return name;
            }
            ConsoleUI.printError("Please enter a valid full name (letters only, min 2 characters).");
        }
    }

    /**
     * Reads a valid student age between 1 and 120.
     */
    public static int readAge(Scanner sc) {
        return readIntInRange(sc, "Enter Age (1-120): ", 1, 120);
    }

    /**
     * Reads a floating-point number within [min, max], e.g., GPA (0.0 to 4.0).
     */
    public static double readDouble(Scanner sc, String message, double min, double max) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();
            try {
                double val = Double.parseDouble(input);
                if (val >= min && val <= max) {
                    return Math.round(val * 100.0) / 100.0;
                }
                ConsoleUI.printError(String.format("Please enter a value between %.2f and %.2f.", min, max));
            } catch (NumberFormatException e) {
                ConsoleUI.printError("Invalid decimal number! Please try again.");
            }
        }
    }

    /**
     * Reads a valid email address.
     */
    public static String readEmail(Scanner sc, String message) {
        while (true) {
            System.out.print(message);
            String email = sc.nextLine().trim();
            if (EMAIL_PATTERN.matcher(email).matches()) {
                return email;
            }
            ConsoleUI.printError("Invalid email format! Example: student@university.edu");
        }
    }

    /**
     * Reads a boolean yes/no response.
     */
    public static boolean readBoolean(Scanner sc, String message) {
        while (true) {
            System.out.print(message + " (y/n): ");
            String input = sc.nextLine().trim().toLowerCase();
            if (input.equals("y") || input.equals("yes")) {
                return true;
            }
            if (input.equals("n") || input.equals("no")) {
                return false;
            }
            ConsoleUI.printError("Please type 'y' for yes or 'n' for no.");
        }
    }

    /**
     * Optional string reader for update workflows:
     * User can press Enter to retain the current value.
     */
    public static String readOptionalString(Scanner sc, String prompt, String currentValue) {
        System.out.print(prompt + " [Current: " + currentValue + "] (Press Enter to keep): ");
        String input = sc.nextLine().trim();
        if (input.isEmpty()) {
            return currentValue;
        }
        return input;
    }

    /**
     * Optional name reader for update workflows.
     */
    public static String readOptionalName(Scanner sc, String prompt, String currentName) {
        while (true) {
            System.out.print(prompt + " [Current: " + currentName + "] (Press Enter to keep): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return currentName;
            }
            if (NAME_PATTERN.matcher(input).matches()) {
                return input;
            }
            ConsoleUI.printError("Invalid name! Letters, spaces, dots and hyphens only.");
        }
    }

    /**
     * Optional age reader for update workflows.
     */
    public static int readOptionalAge(Scanner sc, String prompt, int currentAge) {
        while (true) {
            System.out.print(prompt + " [Current: " + currentAge + "] (Press Enter to keep): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return currentAge;
            }
            try {
                int val = Integer.parseInt(input);
                if (val >= 1 && val <= 120) {
                    return val;
                }
                ConsoleUI.printError("Age must be between 1 and 120.");
            } catch (NumberFormatException e) {
                ConsoleUI.printError("Invalid number! Please enter an integer.");
            }
        }
    }

    /**
     * Optional GPA reader for update workflows.
     */
    public static double readOptionalDouble(Scanner sc, String prompt, double currentVal, double min, double max) {
        while (true) {
            System.out.print(prompt + " [Current: " + String.format("%.2f", currentVal) + "] (Press Enter to keep): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return currentVal;
            }
            try {
                double val = Double.parseDouble(input);
                if (val >= min && val <= max) {
                    return Math.round(val * 100.0) / 100.0;
                }
                ConsoleUI.printError(String.format("Value must be between %.2f and %.2f.", min, max));
            } catch (NumberFormatException e) {
                ConsoleUI.printError("Invalid decimal number!");
            }
        }
    }

    /**
     * Optional email reader for update workflows.
     */
    public static String readOptionalEmail(Scanner sc, String prompt, String currentEmail) {
        while (true) {
            System.out.print(prompt + " [Current: " + currentEmail + "] (Press Enter to keep): ");
            String input = sc.nextLine().trim();
            if (input.isEmpty()) {
                return currentEmail;
            }
            if (EMAIL_PATTERN.matcher(input).matches()) {
                return input;
            }
            ConsoleUI.printError("Invalid email format! Example: student@university.edu");
        }
    }
}