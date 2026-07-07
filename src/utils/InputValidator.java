package utils;

import java.util.Scanner;

public class InputValidator {

    // Read Integer Safely
    public static int readInt(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            try {

                return Integer.parseInt(sc.nextLine());

            } catch (NumberFormatException e) {

                System.out.println("❌ Invalid number! Try again.");
            }
        }
    }

    // Read Non-Empty String
    public static String readString(Scanner sc, String message) {

        while (true) {

            System.out.print(message);

            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("❌ Input cannot be empty!");
        }
    }

    // Read Valid Age
    public static int readAge(Scanner sc) {

        while (true) {

            int age = readInt(sc, "Enter Age: ");

            if (age > 0 && age <= 120) {
                return age;
            }

            System.out.println("❌ Enter age between 1 and 120.");
        }
    }

}