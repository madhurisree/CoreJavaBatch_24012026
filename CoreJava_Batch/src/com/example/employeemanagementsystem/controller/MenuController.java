package com.example.employeemanagementsystem.controller;

import com.example.employeemanagementsystem.view.*;

/**
 * MenuController class - Handles menu navigation
 * Demonstrates Controller layer in MVC architecture
 */
public class MenuController {

    private InputValidator inputValidator;
    private EmployeeMenuUI employeeMenuUI;
    private ReportMenuUI reportMenuUI;

    /**
     * Constructor
     */
    public MenuController() {
        this.inputValidator = new InputValidator();
        this.employeeMenuUI = new EmployeeMenuUI();
        this.reportMenuUI = new ReportMenuUI();
    }

    /**
     * Display main menu and handle navigation
     */
    public void displayMainMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n========== EMPLOYEE MANAGEMENT SYSTEM ==========");
            System.out.println("1. Employee Management");
            System.out.println("2. Reports");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = inputValidator.getIntInput("");

            switch (choice) {
                case 1:
                    handleEmployeeMenu();
                    break;
                case 2:
                    handleReportMenu();
                    break;
                case 3:
                    running = false;
                    System.out.println("\nThank you for using Employee Management System!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Handle employee menu navigation
     */
    private void handleEmployeeMenu() {
        boolean inEmployeeMenu = true;

        while (inEmployeeMenu) {
            employeeMenuUI.displayMenu();
            int choice = inputValidator.getIntInput("");

            switch (choice) {
                case 1:
                    employeeMenuUI.addEmployee();
                    break;
                case 2:
                    employeeMenuUI.updateEmployee();
                    break;
                case 3:
                    employeeMenuUI.deleteEmployee();
                    break;
                case 4:
                    employeeMenuUI.viewEmployeeDetails();
                    break;
                case 5:
                    employeeMenuUI.listAllEmployees();
                    break;
                case 6:
                    employeeMenuUI.searchEmployee();
                    break;
                case 7:
                    employeeMenuUI.calculateSalary();
                    break;
                case 8:
                    inEmployeeMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    /**
     * Handle report menu navigation
     */
    private void handleReportMenu() {
        boolean inReportMenu = true;

        while (inReportMenu) {
            reportMenuUI.displayMenu();
            int choice = inputValidator.getIntInput("");

            switch (choice) {
                case 1:
                    reportMenuUI.generatePayrollReport();
                    break;
                case 2:
                    reportMenuUI.generateDepartmentReport();
                    break;
                case 3:
                    reportMenuUI.generateEmployeeDetailReport();
                    break;
                case 4:
                    reportMenuUI.generateSummaryReport();
                    break;
                case 5:
                    inReportMenu = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
}

