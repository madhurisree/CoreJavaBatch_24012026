package com.example.simplecalculator.util;

import java.util.Scanner;

/**
 * InputUtil class - Handles user input operations
 * Demonstrates:
 * - Scanner usage for input
 * - Type conversion
 * - Error handling
 */
public class InputUtil {
    private static Scanner scanner = new Scanner(System.in);

    /**
     * Get a double value from user
     * Demonstrates: Type conversion, input validation
     */
    public static double getDoubleInput(String prompt) {
        System.out.print(prompt);
        try {
            return scanner.nextDouble();
        } catch (Exception e) {
            scanner.nextLine();  // Clear invalid input
            System.out.println("[ERROR] Invalid input! Please enter a valid number.");
            return 0;
        }
    }

    /**
     * Get an integer choice from user
     * Demonstrates: nextInt(), input validation
     */
    public static int getIntInput(String prompt) {
        System.out.print(prompt);
        try {
            int choice = scanner.nextInt();
            scanner.nextLine();  // Consume newline
            return choice;
        } catch (Exception e) {
            scanner.nextLine();  // Clear invalid input
            System.out.println("[ERROR] Invalid input! Please enter a valid number.");
            return 0;
        }
    }

    /**
     * Get a string input from user
     */
    public static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Close the scanner resource
     */
    public static void closeScanner() {
        if (scanner != null) {
            scanner.close();
            System.out.println("\n[OK] Scanner closed properly.");
        }
    }
}



