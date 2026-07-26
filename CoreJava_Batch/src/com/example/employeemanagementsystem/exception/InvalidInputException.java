package com.example.employeemanagementsystem.exception;

/**
 * Exception thrown when invalid input is provided
 */
public class InvalidInputException extends EmployeeManagementException {

    private static final long serialVersionUID = 1L;

    public InvalidInputException(String message) {
        super("Invalid Input: " + message);
    }

    public InvalidInputException(String fieldName, String reason) {
        super("Invalid Input - Field: " + fieldName + ", Reason: " + reason);
    }
}

