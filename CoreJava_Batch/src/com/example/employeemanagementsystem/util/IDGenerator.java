package com.example.employeemanagementsystem.util;

import java.util.UUID;

/**
 * ID Generator utility class
 * Generates unique IDs for employees and departments
 */
public final class IDGenerator {

    // Counters for sequential IDs
    private static int employeeCounter = 1000;
    private static int departmentCounter = 100;

    // Private constructor to prevent instantiation
    private IDGenerator() {
        throw new AssertionError("Cannot instantiate IDGenerator class");
    }

    /**
     * Generates unique employee ID
     * Format: EMP followed by 4-digit number
     * @return Unique employee ID
     */
    public static String generateEmployeeId() {
        return "EMP" + (++employeeCounter);
    }

    /**
     * Generates unique department ID
     * Format: DEPT followed by 3-digit number
     * @return Unique department ID
     */
    public static String generateDepartmentId() {
        return "DEPT" + (++departmentCounter);
    }

    /**
     * Generates UUID for other purposes
     * @return UUID string
     */
    public static String generateUUID() {
        return UUID.randomUUID().toString();
    }

    /**
     * Reset counters (for testing purposes)
     */
    protected static void resetCounters() {
        employeeCounter = 1000;
        departmentCounter = 100;
    }
}

