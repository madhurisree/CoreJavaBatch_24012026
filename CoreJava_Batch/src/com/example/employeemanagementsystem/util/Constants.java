package com.example.employeemanagementsystem.util;

/**
 * Application-wide constants
 */
public final class Constants {

    // Application Title
    public static final String APP_TITLE = "Employee Management System";

    // Employee Type Constants
    public static final String FULLTIME = "FULLTIME";
    public static final String PARTTIME = "PARTTIME";
    public static final String CONTRACTOR = "CONTRACTOR";

    // Salary-related Constants
    public static final double MINIMUM_SALARY = 5000.0;
    public static final double MAXIMUM_SALARY = 9999999.0;
    public static final double FULLTIME_BONUS_PERCENTAGE = 10.0;
    public static final double PARTTIME_BONUS_PERCENTAGE = 5.0;

    // Validation Constants
    public static final int MIN_NAME_LENGTH = 3;
    public static final int MAX_NAME_LENGTH = 50;
    public static final int MIN_DEPT_LENGTH = 3;
    public static final int MAX_DEPT_LENGTH = 30;
    public static final int PHONE_LENGTH = 10;

    // File paths
    public static final String DATA_DIRECTORY = "data";
    public static final String EMPLOYEES_FILE = "data/employees.dat";
    public static final String DEPARTMENTS_FILE = "data/departments.dat";

    // Menu Options
    public static final int EXIT_CHOICE = 0;
    public static final int ADD_EMPLOYEE = 1;
    public static final int UPDATE_EMPLOYEE = 2;
    public static final int DELETE_EMPLOYEE = 3;
    public static final int VIEW_EMPLOYEE = 4;
    public static final int LIST_EMPLOYEES = 5;
    public static final int SEARCH_EMPLOYEE = 6;

    // Private constructor to prevent instantiation
    private Constants() {
        throw new AssertionError("Cannot instantiate Constants class");
    }
}

