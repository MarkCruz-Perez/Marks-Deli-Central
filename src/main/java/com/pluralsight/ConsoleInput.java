package com.pluralsight;

import java.util.Scanner;

// Handles customer input and validates their answers.
public class ConsoleInput {

    // One Scanner is shared throughout the application.
    private static final Scanner scanner = new Scanner(System.in);

    // Prevents users from entering numbers outside the allowed range.
    public static int getInt(String message, int min, int max) {

        while (true) {

            System.out.print(message);

            String input = scanner.nextLine();

            try {

                int number = Integer.parseInt(input);

                if (number >= min && number <= max) {
                    return number;
                }

            } catch (NumberFormatException e) {

                // If the input is not a number, ask again.
            }

            System.out.println(
                    "Please enter a number between " + min + " and " + max
            );
        }
    }

    // Makes sure the customer enters Y or N.
    public static boolean getYesNo(String message) {

        while (true) {

            System.out.print(message);

            String answer = scanner.nextLine().trim();

            if (answer.equalsIgnoreCase("Y")) {
                return true;
            }

            if (answer.equalsIgnoreCase("N")) {
                return false;
            }

            System.out.println("Please enter Y or N.");
        }
    }

    // Prevents empty answers for drink flavors and chip types.
    public static String getNonEmpty(String message) {

        while (true) {

            System.out.print(message);

            String answer = scanner.nextLine().trim();

            if (!answer.isEmpty()) {
                return answer;
            }

            System.out.println("This field cannot be empty.");
        }
    }

    // Displays an array of choices and returns the selected option.
    public static String selectFromArray(
            String title, String[] options) {

        System.out.println("\n" + title);

        // Loop through the array to display available choices.
        for (int i = 0; i < options.length; i++) {

            System.out.println((i + 1) + ") " + options[i]);
        }

        // Get the customer's selection.
        int choice = getInt(
                "Select an option: ", 1, options.length);

        // Arrays start at index 0, so subtract 1.
        return options[choice - 1];
    }

    // Closes the scanner when the program ends.
    public static void close() {
        scanner.close();
    }
}

