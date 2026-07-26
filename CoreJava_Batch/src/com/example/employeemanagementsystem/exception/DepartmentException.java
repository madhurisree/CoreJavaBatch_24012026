package com.example.employeemanagementsystem.exception;

/**
 * Exception thrown for department-related errors
 */
public class DepartmentException extends EmployeeManagementException {

    private static final long serialVersionUID = 1L;

    public DepartmentException(String message) {
        super("Department Error: " + message);
    }

    public DepartmentException(String deptName, String reason) {
        super("Department Error - " + deptName + ": " + reason);
    }
}

