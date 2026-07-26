package com.example.employeemanagementsystem.exception;

/**
 * Exception thrown when trying to add duplicate employee
 */
public class DuplicateEmployeeException extends EmployeeManagementException {

    private static final long serialVersionUID = 1L;

    public DuplicateEmployeeException() {
        super("Employee already exists in the system");
    }

    public DuplicateEmployeeException(String empId) {
        super("Employee with ID " + empId + " already exists");
    }

    public DuplicateEmployeeException(String fieldName, String value) {
        super("Duplicate entry - " + fieldName + ": " + value + " already exists");
    }
}

