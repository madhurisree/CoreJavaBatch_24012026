package com.example.simplecalculator.util;

/**
 * ValidationUtil class - Handles validation operations
 * Demonstrates:
 * - Logical operators (&&, ||, !)
 * - Relational operators (>, <, ==)
 */
public class ValidationUtil {

    /**
     * Validate if a number is within acceptable range
     * Demonstrates: Logical operators (&&), relational operators
     */
    public static boolean isValidNumber(double number) {
        // Logical operator: && (AND)
        return number >= -1000000 && number <= 1000000;
    }

    /**
     * Check if number is positive
     * Demonstrates: Relational operator (>)
     */
    public static boolean isPositive(double number) {
        return number > 0;
    }

    /**
     * Check if number is zero
     * Demonstrates: Relational operator (==)
     */
    public static boolean isZero(double number) {
        return number == 0;
    }

    /**
     * Check if both numbers are valid
     * Demonstrates: Logical operators (&&)
     */
    public static boolean areBothValid(double num1, double num2) {
        return isValidNumber(num1) && isValidNumber(num2);
    }

    /**
     * Check if operation is valid
     * Demonstrates: Logical operators (||)
     */
    public static boolean isValidOperation(int choice) {
        // Using relational and logical operators
        return (choice >= 1 && choice <= 8);  // Choice between 1 and 8
    }

    /**
     * Validate choice for menu
     */
    public static boolean validateMenuChoice(int choice) {
        return isValidOperation(choice);
    }
}

