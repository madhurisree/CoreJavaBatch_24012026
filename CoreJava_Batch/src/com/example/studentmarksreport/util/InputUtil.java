package com.example.studentmarksreport.util;

import java.util.Scanner;

/**
 * InputUtil - Utility class for handling user input
 * Production-grade input handling with Scanner
 *
 * Key Concepts Demonstrated:
 * - Scanner class for console input
 * - String manipulation and parsing
 * - Error handling for input operations
 * - Logging of user interactions
 */
public class InputUtil {
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Read integer input from user
     * @param prompt - Prompt message to display
     * @return Integer value entered by user
     */
    public static int readInteger(String prompt) {
        System.out.print(prompt);
        int value = 0;

        try {
            value = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            System.out.println("[DEBUG] Integer input received: " + value);
        } catch (java.util.InputMismatchException e) {
            System.out.println("[ERROR] Invalid input. Please enter an integer.");
            scanner.nextLine(); // Clear the invalid input
            value = -1;
        }

        return value;
    }

    /**
     * Read double input from user
     * @param prompt - Prompt message to display
     * @return Double value entered by user
     */
    public static double readDouble(String prompt) {
        System.out.print(prompt);
        double value = 0;

        try {
            value = scanner.nextDouble();
            scanner.nextLine(); // Consume newline
            System.out.println("[DEBUG] Double input received: " + value);
        } catch (java.util.InputMismatchException e) {
            System.out.println("[ERROR] Invalid input. Please enter a decimal number.");
            scanner.nextLine(); // Clear the invalid input
            value = -1;
        }

        return value;
    }

    /**
     * Read string input from user
     * @param prompt - Prompt message to display
     * @return String value entered by user
     */
    public static String readString(String prompt) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        System.out.println("[DEBUG] String input received: " + value);
        return value;
    }

    /**
     * Read character input from user
     * @param prompt - Prompt message to display
     * @return Character entered by user
     */
    public static char readChar(String prompt) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();

        if (input.length() > 0) {
            System.out.println("[DEBUG] Character input received: " + input.charAt(0));
            return input.charAt(0);
        } else {
            System.out.println("[WARN] No input provided, returning space character");
            return ' ';
        }
    }

    /**
     * Display a menu and get user choice
     * @param menuTitle - Title of the menu
     * @param menuItems - Array of menu items
     * @return Selected option (1-based index)
     */
    public static int displayMenuAndGetChoice(String menuTitle, String[] menuItems) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(menuTitle);
        System.out.println("=".repeat(60));

        for (int i = 0; i < menuItems.length; i++) {
            System.out.println((i + 1) + ". " + menuItems[i]);
        }

        System.out.println("=".repeat(60));

        int choice = readInteger("Enter your choice: ");
        System.out.println("[DEBUG] Menu choice selected: " + choice);

        return choice;
    }

    /**
     * Display message and wait for user to continue
     * @param message - Message to display
     */
    public static void pressEnterToContinue(String message) {
        System.out.print(message);
        scanner.nextLine();
    }

    /**
     * Display a formatted section header
     * @param header - Header text
     */
    public static void displayHeader(String header) {
        System.out.println("\n");
        System.out.println("*".repeat(70));
        System.out.println(String.format("%40s", header));
        System.out.println("*".repeat(70));
    }

    /**
     * Display a message with formatting
     * @param message - Message to display
     * @param level - Log level (INFO, DEBUG, WARN, ERROR)
     */
    public static void displayMessage(String message, String level) {
        System.out.println("[" + level + "] " + message);
    }

    /**
     * Display success message
     * @param message - Success message
     */
    public static void displaySuccess(String message) {
        System.out.println("\n[SUCCESS] " + message);
    }

    /**
     * Display error message
     * @param message - Error message
     */
    public static void displayError(String message) {
        System.out.println("\n[ERROR] " + message);
    }

    /**
     * Display warning message
     * @param message - Warning message
     */
    public static void displayWarning(String message) {
        System.out.println("\n[WARN] " + message);
    }

    /**
     * Close the scanner (should be called at application exit)
     */
    public static void closeScanner() {
        if (scanner != null) {
            scanner.close();
            System.out.println("[INFO] Scanner closed");
        }
    }
}

