package com.example.employeemanagementsystem.exception;

/**
 * Exception thrown when an employee is not found in the system
 */
public class EmployeeNotFoundException extends EmployeeManagementException {

    private static final long serialVersionUID = 1L;

    public EmployeeNotFoundException() {
        super("Employee not found in the system");
    }

    public EmployeeNotFoundException(String empId) {
        super("Employee with ID " + empId + " not found");
    }
}

