package com.example.studentgradesystem;

import java.util.Scanner;

/**
 * StudentInputManager class - Uses Scanner for user input
 * Demonstrates input validation using if-else statements
 * Uses break and continue in loops for input handling
 */
public class StudentInputManager {

    private Scanner scanner;

    // Constructor
    public StudentInputManager() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Get student ID from user with validation
     * Uses if-else for validation
     */
    public int getStudentId() {
        int studentId = -1;

        // Loop until valid input received
        while (true) {
            System.out.print("Enter Student ID (must be positive): ");

            if (scanner.hasNextInt()) {
                studentId = scanner.nextInt();

                if (studentId > 0) {
                    // Valid input, break the loop
                    break;
                } else {
                    System.out.println("Error: Student ID must be positive. Please try again.");
                    continue;
                }
            } else {
                System.out.println("Error: Invalid input! Please enter a valid integer.");
                scanner.nextLine(); // Clear invalid input
                continue;
            }
        }

        scanner.nextLine(); // Clear the newline from input buffer
        return studentId;
    }

    /**
     * Get student name from user with validation
     * Demonstrates if-else validation
     */
    public String getStudentName() {
        String name = "";

        while (true) {
            System.out.print("Enter Student Name (minimum 3 characters): ");
            name = scanner.nextLine().trim();

            if (name.length() >= 3) {
                // Check if name contains only alphabets and spaces
                if (isValidName(name)) {
                    break;
                } else {
                    System.out.println("Error: Name should contain only alphabets and spaces.");
                    continue;
                }
            } else {
                System.out.println("Error: Name must be at least 3 characters long.");
                continue;
            }
        }

        return name;
    }

    /**
     * Validate if name contains only alphabets and spaces
     * Uses if-else statements
     */
    private boolean isValidName(String name) {
        for (int i = 0; i < name.length(); i++) {
            char c = name.charAt(i);
            if (!Character.isLetter(c) && c != ' ') {
                return false;
            }
        }
        return true;
    }

    /**
     * Get marks from user for a specific subject with validation
     * Uses if-else in loop with break and continue
     */
    public double getMarksForSubject(String subjectName) {
        double marks = -1;

        while (true) {
            System.out.print("Enter marks for " + subjectName + " (0-100): ");

            if (scanner.hasNextDouble()) {
                marks = scanner.nextDouble();

                if (marks >= 0 && marks <= 100) {
                    // Valid marks, break the loop
                    break;
                } else {
                    System.out.println("Error: Marks must be between 0 and 100. Please try again.");
                    continue;
                }
            } else {
                System.out.println("Error: Invalid input! Please enter a valid decimal number.");
                scanner.nextLine(); // Clear invalid input
                continue;
            }
        }

        scanner.nextLine(); // Clear the newline from input buffer
        return marks;
    }

    /**
     * Get family income from user with validation
     * Demonstrates if-else validation for income
     */
    public double getFamilyIncome() {
        double income = -1;

        while (true) {
            System.out.print("Enter Family Annual Income (in rupees): ");

            if (scanner.hasNextDouble()) {
                income = scanner.nextDouble();

                if (income >= 0) {
                    // Valid income, break the loop
                    break;
                } else {
                    System.out.println("Error: Income cannot be negative. Please try again.");
                    continue;
                }
            } else {
                System.out.println("Error: Invalid input! Please enter a valid number.");
                scanner.nextLine(); // Clear invalid input
                continue;
            }
        }

        scanner.nextLine(); // Clear the newline from input buffer
        return income;
    }

    /**
     * Get menu choice from user
     * Uses if-else for validation with break and continue
     */
    public int getMenuChoice() {
        int choice = -1;

        while (true) {
            System.out.print("\nEnter your choice: ");

            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();

                if (choice >= 1 && choice <= 6) {
                    // Valid choice, break the loop
                    break;
                } else {
                    System.out.println("Error: Choice must be between 1 and 6. Please try again.");
                    continue;
                }
            } else {
                System.out.println("Error: Invalid input! Please enter a valid integer.");
                scanner.nextLine(); // Clear invalid input
                continue;
            }
        }

        scanner.nextLine(); // Clear the newline from input buffer
        return choice;
    }

    /**
     * Get confirmation from user (Yes/No)
     * Uses if-else statements
     */
    public boolean getConfirmation(String message) {
        String response = "";

        while (true) {
            System.out.print(message + " (Yes/No): ");
            response = scanner.nextLine().trim().toLowerCase();

            if (response.equals("yes") || response.equals("y")) {
                return true;
            } else if (response.equals("no") || response.equals("n")) {
                return false;
            } else {
                System.out.println("Error: Please enter 'Yes' or 'No'.");
                continue;
            }
        }
    }

    /**
     * Close the scanner
     */
    public void closeScanner() {
        if (scanner != null) {
            scanner.close();
        }
    }
}

