package com.example.employeemanagementsystem;

import com.example.employeemanagementsystem.controller.MenuController;
import com.example.employeemanagementsystem.model.*;
import com.example.employeemanagementsystem.service.*;
import com.example.employeemanagementsystem.repository.*;
import com.example.employeemanagementsystem.factory.EmployeeFactory;
import com.example.employeemanagementsystem.util.IDGenerator;

/**
 * Main class - Application entry point
 * Demonstrates complete Employee Management System
 *
 * OOP Concepts Demonstrated:
 * 1. Encapsulation - Private fields with public getters/setters
 * 2. Inheritance - Employee hierarchy (FullTime, PartTime, Contractor)
 * 3. Polymorphism - Method overriding in calculateSalary()
 * 4. Abstraction - Abstract classes and interfaces
 * 5. Composition - Employee has Address, Department, Salary
 *
 * Design Patterns Used:
 * 1. Singleton - EmployeeRepository, DepartmentRepository
 * 2. Factory - EmployeeFactory for creating employees
 * 3. MVC - Model, View, Controller separation
 * 4. DAO - Data Access Object pattern in Repository layer
 *
 * Exception Handling:
 * - Custom exceptions for business logic
 * - Proper error messages and recovery
 */
public class Main {

    /**
     * Main method - Application entry point
     * @param args Command line arguments
     */
    public static void main(String[] args) {
        try {
            // Display welcome message
            displayWelcome();

            // Initialize sample data
            initializeSampleData();

            // Start application
            startApplication();

        } catch (Exception e) {
            System.out.println("Fatal Error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Display welcome message
     */
    private static void displayWelcome() {
        System.out.println("\n" +
            "=====================================================\n" +
            "  EMPLOYEE MANAGEMENT SYSTEM (JAVA 7)\n" +
            "\n" +
            "  A Comprehensive Employee Management Application\n" +
            "  with OOP Concepts and Design Patterns\n" +
            "=====================================================\n");
    }

    /**
     * Initialize sample data for demonstration
     */
    private static void initializeSampleData() {
        try {
            System.out.println("Initializing system with sample data...\n");

            EmployeeRepository empRepo = EmployeeRepository.getInstance();
            DepartmentRepository deptRepo = DepartmentRepository.getInstance();

            // Create sample departments
            Department itDept = deptRepo.getDepartmentByName("Information Technology");
            Department hrDept = deptRepo.getDepartmentByName("Human Resources");
            Department salesDept = deptRepo.getDepartmentByName("Sales");

            // Create sample addresses
            Address addr1 = new Address("123 Main Street", "New York", "10001", "USA");
            Address addr2 = new Address("456 Oak Avenue", "Los Angeles", "90001", "USA");
            Address addr3 = new Address("789 Pine Road", "Chicago", "60601", "USA");

            // Create sample full-time employee
            Employee emp1 = EmployeeFactory.createEmployee(
                "EMP1001", "Rajesh Kumar", "rajesh.kumar@company.com", "9876543210",
                50000, itDept, addr1, "FULLTIME"
            );

            // Create sample part-time employee
            Employee emp2 = EmployeeFactory.createEmployee(
                "EMP1002", "Priya Singh", "priya.singh@company.com", "9876543211",
                300, hrDept, addr2, "PARTTIME"
            );

            // Create sample contractor employee
            Employee emp3 = EmployeeFactory.createEmployee(
                "EMP1003", "Amit Patel", "amit.patel@company.com", "9876543212",
                60000, salesDept, addr3, "CONTRACTOR"
            );

            // Add employees to repository
            empRepo.addEmployee(emp1);
            empRepo.addEmployee(emp2);
            empRepo.addEmployee(emp3);

            System.out.println("✓ Sample data loaded successfully!");
            System.out.println("  - 3 employees created (Full-Time, Part-Time, Contractor)");
            System.out.println("  - 5 departments available (IT, HR, Sales, Finance, Operations)");
            System.out.println("  - System ready for operations\n");

        } catch (Exception e) {
            System.out.println("Warning: Could not load sample data: " + e.getMessage());
        }
    }

    /**
     * Start the application
     */
    private static void startApplication() {
        MenuController menuController = new MenuController();
        menuController.displayMainMenu();
    }

    /**
     * Display project information
     */
    private static void displayProjectInfo() {
        System.out.println("\n========== PROJECT INFORMATION ==========");
        System.out.println("Project Name: Employee Management System");
        System.out.println("Version: 1.0");
        System.out.println("Java Version: Java 7");
        System.out.println("Architecture: MVC (Model-View-Controller)");
        System.out.println("\nOOP Concepts Covered:");
        System.out.println("  • Encapsulation");
        System.out.println("  • Inheritance");
        System.out.println("  • Polymorphism");
        System.out.println("  • Abstraction");
        System.out.println("  • Composition");
        System.out.println("\nDesign Patterns Used:");
        System.out.println("  • Singleton Pattern");
        System.out.println("  • Factory Pattern");
        System.out.println("  • MVC Pattern");
        System.out.println("  • DAO Pattern");
        System.out.println("\nException Handling:");
        System.out.println("  • Custom Exception Classes");
        System.out.println("  • Try-Catch-Finally blocks");
        System.out.println("  • Input Validation");
    }
}


