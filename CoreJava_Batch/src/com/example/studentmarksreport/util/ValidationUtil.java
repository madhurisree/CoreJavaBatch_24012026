package com.example.studentmarksreport.util;

/**
 * ValidationUtil - Utility class for input validation
 * Production-grade validation with comprehensive checks
 *
 * Key Concepts Demonstrated:
 * - Input validation logic
 * - Range checking and boundary conditions
 * - String manipulation and validation
 * - Conditional logic (if-else statements)
 */
public class ValidationUtil {

    /**
     * Validate student ID
     * @param studentId - ID to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidStudentId(int studentId) {
        System.out.println("[DEBUG] Validating student ID: " + studentId);

        if (studentId <= 0) {
            System.out.println("[ERROR] Student ID must be greater than 0");
            return false;
        }

        if (studentId > 9999) {
            System.out.println("[ERROR] Student ID must be less than 9999");
            return false;
        }

        System.out.println("[DEBUG] Student ID validation passed");
        return true;
    }

    /**
     * Validate student name
     * @param studentName - Name to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidStudentName(String studentName) {
        System.out.println("[DEBUG] Validating student name: " + studentName);

        if (studentName == null || studentName.trim().isEmpty()) {
            System.out.println("[ERROR] Student name cannot be empty");
            return false;
        }

        if (studentName.length() < 2) {
            System.out.println("[ERROR] Student name must be at least 2 characters long");
            return false;
        }

        if (studentName.length() > 50) {
            System.out.println("[ERROR] Student name must not exceed 50 characters");
            return false;
        }

        System.out.println("[DEBUG] Student name validation passed");
        return true;
    }

    /**
     * Validate marks
     * @param marks - Marks to validate
     * @return true if valid (0-100), false otherwise
     */
    public static boolean isValidMarks(double marks) {
        System.out.println("[DEBUG] Validating marks: " + marks);

        if (marks < 0 || marks > 100) {
            System.out.println("[ERROR] Marks must be between 0 and 100");
            return false;
        }

        System.out.println("[DEBUG] Marks validation passed");
        return true;
    }

    /**
     * Validate subject index
     * @param subjectIndex - Subject index to validate
     * @param maxSubjects - Maximum number of subjects
     * @return true if valid, false otherwise
     */
    public static boolean isValidSubjectIndex(int subjectIndex, int maxSubjects) {
        System.out.println("[DEBUG] Validating subject index: " + subjectIndex + " (max: " + maxSubjects + ")");

        if (subjectIndex < 0 || subjectIndex >= maxSubjects) {
            System.out.println("[ERROR] Invalid subject index. Must be between 0 and " + (maxSubjects - 1));
            return false;
        }

        System.out.println("[DEBUG] Subject index validation passed");
        return true;
    }

    /**
     * Validate percentage threshold
     * @param percentage - Percentage to validate
     * @return true if valid (0-100), false otherwise
     */
    public static boolean isValidPercentage(double percentage) {
        System.out.println("[DEBUG] Validating percentage: " + percentage);

        if (percentage < 0 || percentage > 100) {
            System.out.println("[ERROR] Percentage must be between 0 and 100");
            return false;
        }

        System.out.println("[DEBUG] Percentage validation passed");
        return true;
    }

    /**
     * Validate menu choice
     * @param choice - Menu choice to validate
     * @param minOption - Minimum valid option
     * @param maxOption - Maximum valid option
     * @return true if valid, false otherwise
     */
    public static boolean isValidMenuChoice(int choice, int minOption, int maxOption) {
        System.out.println("[DEBUG] Validating menu choice: " + choice + " (range: " + minOption + "-" + maxOption + ")");

        if (choice < minOption || choice > maxOption) {
            System.out.println("[ERROR] Invalid choice. Please select between " + minOption + " and " + maxOption);
            return false;
        }

        System.out.println("[DEBUG] Menu choice validation passed");
        return true;
    }

    /**
     * Validate grade
     * @param grade - Grade to validate
     * @return true if valid grade, false otherwise
     */
    public static boolean isValidGrade(String grade) {
        System.out.println("[DEBUG] Validating grade: " + grade);

        String[] validGrades = {"A+", "A", "B+", "B", "C", "F"};

        for (int i = 0; i < validGrades.length; i++) {
            if (validGrades[i].equalsIgnoreCase(grade)) {
                System.out.println("[DEBUG] Grade validation passed");
                return true;
            }
        }

        System.out.println("[ERROR] Invalid grade. Valid grades are: A+, A, B+, B, C, F");
        return false;
    }

    /**
     * Validate top performers count
     * @param count - Count to validate
     * @param maxCount - Maximum allowed count
     * @return true if valid, false otherwise
     */
    public static boolean isValidCount(int count, int maxCount) {
        System.out.println("[DEBUG] Validating count: " + count + " (max: " + maxCount + ")");

        if (count <= 0) {
            System.out.println("[ERROR] Count must be greater than 0");
            return false;
        }

        if (count > maxCount) {
            System.out.println("[ERROR] Count cannot exceed " + maxCount);
            return false;
        }

        System.out.println("[DEBUG] Count validation passed");
        return true;
    }

    /**
     * Validate integer range
     * @param value - Value to validate
     * @param min - Minimum allowed value
     * @param max - Maximum allowed value
     * @return true if within range, false otherwise
     */
    public static boolean isInRange(int value, int min, int max) {
        System.out.println("[DEBUG] Validating range: " + value + " (between " + min + " and " + max + ")");

        if (value >= min && value <= max) {
            System.out.println("[DEBUG] Range validation passed");
            return true;
        } else {
            System.out.println("[ERROR] Value must be between " + min + " and " + max);
            return false;
        }
    }

    /**
     * Validate double range
     * @param value - Value to validate
     * @param min - Minimum allowed value
     * @param max - Maximum allowed value
     * @return true if within range, false otherwise
     */
    public static boolean isInDoubleRange(double value, double min, double max) {
        System.out.println("[DEBUG] Validating double range: " + value + " (between " + min + " and " + max + ")");

        if (value >= min && value <= max) {
            System.out.println("[DEBUG] Double range validation passed");
            return true;
        } else {
            System.out.println("[ERROR] Value must be between " + min + " and " + max);
            return false;
        }
    }
}

