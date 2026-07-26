package com.example.employeemanagementsystem.factory;

import com.example.employeemanagementsystem.model.*;
import com.example.employeemanagementsystem.exception.InvalidInputException;
import com.example.employeemanagementsystem.util.Constants;
import com.example.employeemanagementsystem.util.IDGenerator;

/**
 * EmployeeFactory class - Implements Factory Design Pattern
 * Creates different types of employees based on type
 */
public class EmployeeFactory {

    // Private constructor to prevent instantiation
    private EmployeeFactory() {
        throw new AssertionError("Cannot instantiate EmployeeFactory class");
    }

    /**
     * Create employee based on type
     * Factory Method - Demonstrates Factory Pattern
     *
     * @param empId Employee ID
     * @param name Employee name
     * @param email Employee email
     * @param phone Employee phone
     * @param baseSalary Base salary
     * @param department Department
     * @param address Address
     * @param empType Employee type (FULLTIME, PARTTIME, CONTRACTOR)
     * @return Created employee object
     * @throws InvalidInputException if employee type is invalid
     */
    public static Employee createEmployee(String empId, String name, String email,
                                         String phone, double baseSalary,
                                         Department department, Address address,
                                         String empType) {

        if (empType == null || empType.trim().isEmpty()) {
            throw new InvalidInputException("Employee Type", "Cannot be empty");
        }

        empType = empType.toUpperCase().trim();

        switch(empType) {
            case Constants.FULLTIME:
                return new FullTimeEmployee(empId, name, email, phone,
                                           baseSalary, department, address);

            case Constants.PARTTIME:
                return new PartTimeEmployee(empId, name, email, phone,
                                           baseSalary, department, address);

            case Constants.CONTRACTOR:
                return new ContractorEmployee(empId, name, email, phone,
                                             baseSalary, department, address);

            default:
                throw new InvalidInputException("Employee Type",
                    "Invalid type: " + empType +
                    ". Must be FULLTIME, PARTTIME, or CONTRACTOR");
        }
    }

    /**
     * Create employee with default values
     * @param name Employee name
     * @param baseSalary Base salary
     * @param empType Employee type
     * @return Created employee object
     */
    public static Employee createDefaultEmployee(String name, double baseSalary, String empType) {
        String empId = IDGenerator.generateEmployeeId();
        Department defaultDept = new Department("DEPT001", "Information Technology", "IT", "Manager");
        Address defaultAddr = new Address("123 Main Street", "New York", "10001", "USA");

        return createEmployee(empId, name, "employee@company.com", "0000000000",
                            baseSalary, defaultDept, defaultAddr, empType);
    }

    /**
     * Generate unique employee ID
     * @return Unique employee ID - uses IDGenerator utility class
     */
    public static String generateEmployeeId() {
        return IDGenerator.generateEmployeeId();
    }

    /**
     * Get employee type description
     * @param empType Employee type code
     * @return Description
     */
    public static String getEmployeeTypeDescription(String empType) {
        if (empType == null) return "Unknown";

        switch(empType.toUpperCase()) {
            case Constants.FULLTIME:
                return "Full-Time Employee (Permanent)";
            case Constants.PARTTIME:
                return "Part-Time Employee (Hourly)";
            case Constants.CONTRACTOR:
                return "Contractor Employee (Contract-based)";
            default:
                return "Unknown Type";
        }
    }

    /**
     * Validate employee type
     * @param empType Employee type to validate
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmployeeType(String empType) {
        if (empType == null) return false;

        empType = empType.toUpperCase().trim();
        return empType.equals(Constants.FULLTIME) ||
               empType.equals(Constants.PARTTIME) ||
               empType.equals(Constants.CONTRACTOR);
    }
}

