package com.example.employeemanagementsystem.util;

import com.example.employeemanagementsystem.exception.InvalidInputException;

/**
 * Validation utility class for input validation
 * Demonstrates encapsulation and utility pattern
 */
public final class ValidationUtil {

    // Email regex pattern
    private static final String EMAIL_PATTERN =
        "^[A-Za-z0-9+_.-]+@(.+)$";

    // Private constructor to prevent instantiation
    private ValidationUtil() {
        throw new AssertionError("Cannot instantiate ValidationUtil class");
    }

    /**
     * Validates if name is valid
     * @param name Employee name
     * @throws InvalidInputException if name is invalid
     */
    public static void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name", "Cannot be empty");
        }
        if (name.length() < Constants.MIN_NAME_LENGTH) {
            throw new InvalidInputException("Name",
                "Must be at least " + Constants.MIN_NAME_LENGTH + " characters");
        }
        if (name.length() > Constants.MAX_NAME_LENGTH) {
            throw new InvalidInputException("Name",
                "Cannot exceed " + Constants.MAX_NAME_LENGTH + " characters");
        }
        if (!name.matches("[a-zA-Z\\s]+")) {
            throw new InvalidInputException("Name", "Can only contain alphabets and spaces");
        }
    }

    /**
     * Validates if email is valid
     * @param email Employee email
     * @throws InvalidInputException if email is invalid
     */
    public static void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidInputException("Email", "Cannot be empty");
        }
        if (!email.matches(EMAIL_PATTERN)) {
            throw new InvalidInputException("Email", "Invalid email format");
        }
    }

    /**
     * Validates if phone number is valid
     * @param phone Employee phone number
     * @throws InvalidInputException if phone is invalid
     */
    public static void validatePhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            throw new InvalidInputException("Phone", "Cannot be empty");
        }
        if (phone.length() != Constants.PHONE_LENGTH) {
            throw new InvalidInputException("Phone",
                "Must be exactly " + Constants.PHONE_LENGTH + " digits");
        }
        if (!phone.matches("[0-9]+")) {
            throw new InvalidInputException("Phone", "Can only contain digits");
        }
    }

    /**
     * Validates if salary is valid
     * @param salary Employee salary
     * @throws InvalidInputException if salary is invalid
     */
    public static void validateSalary(double salary) {
        if (salary < Constants.MINIMUM_SALARY) {
            throw new InvalidInputException("Salary",
                "Must be at least " + Constants.MINIMUM_SALARY);
        }
        if (salary > Constants.MAXIMUM_SALARY) {
            throw new InvalidInputException("Salary",
                "Cannot exceed " + Constants.MAXIMUM_SALARY);
        }
    }

    /**
     * Validates if department name is valid
     * @param deptName Department name
     * @throws InvalidInputException if department name is invalid
     */
    public static void validateDepartmentName(String deptName) {
        if (deptName == null || deptName.trim().isEmpty()) {
            throw new InvalidInputException("Department Name", "Cannot be empty");
        }
        if (deptName.length() < Constants.MIN_DEPT_LENGTH) {
            throw new InvalidInputException("Department Name",
                "Must be at least " + Constants.MIN_DEPT_LENGTH + " characters");
        }
        if (deptName.length() > Constants.MAX_DEPT_LENGTH) {
            throw new InvalidInputException("Department Name",
                "Cannot exceed " + Constants.MAX_DEPT_LENGTH + " characters");
        }
    }

    /**
     * Validates if ID is valid (not empty)
     * @param id Employee/Department ID
     * @throws InvalidInputException if ID is invalid
     */
    public static void validateId(String id) {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidInputException("ID", "Cannot be empty");
        }
    }

    /**
     * Validates if string is not empty
     * @param value String value to validate
     * @param fieldName Name of the field
     * @throws InvalidInputException if string is empty
     */
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName, "Cannot be empty");
        }
    }

    /**
     * Validates if number is positive
     * @param value Number to validate
     * @param fieldName Name of the field
     * @throws InvalidInputException if number is not positive
     */
    public static void validatePositive(double value, String fieldName) {
        if (value <= 0) {
            throw new InvalidInputException(fieldName, "Must be a positive number");
        }
    }
}

