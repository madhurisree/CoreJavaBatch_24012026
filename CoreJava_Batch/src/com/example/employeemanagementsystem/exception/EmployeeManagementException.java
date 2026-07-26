package com.example.employeemanagementsystem.exception;

/**
 * Root custom exception for Employee Management System
 * All system-specific exceptions extend from this class
 */
public class EmployeeManagementException extends RuntimeException {

    private static final long serialVersionUID = 1L;

    public EmployeeManagementException() {
        super();
    }

    public EmployeeManagementException(String message) {
        super(message);
    }

    public EmployeeManagementException(String message, Throwable cause) {
        super(message, cause);
    }

    public EmployeeManagementException(Throwable cause) {
        super(cause);
    }
}

