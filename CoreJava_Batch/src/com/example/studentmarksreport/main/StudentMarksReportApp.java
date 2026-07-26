package com.example.studentmarksreport.main;

import com.example.studentmarksreport.controller.ApplicationController;

/**
 * StudentMarksReportApp - Main entry point for the application
 * Production-grade application bootstrap
 *
 * This is the entry point of the Student Marks Report System.
 * The application follows the MVC (Model-View-Controller) architecture pattern.
 *
 * Architecture:
 * 1. Model Layer: Student, MarksRepository
 * 2. Service Layer: MarksManager, ReportGenerator
 * 3. View Layer: ConsoleUI, InputUtil
 * 4. Controller Layer: ApplicationController
 *
 * Key Concepts Used:
 * - Object-Oriented Programming (Encapsulation, Inheritance, Polymorphism)
 * - 1D Arrays: Array of Student objects
 * - 2D Arrays: Marks data storage (students x subjects)
 * - String & StringBuffer: Text processing and report generation
 * - MVC Architecture Pattern
 * - Production-grade Logging with System.out
 * - Exception Handling and Error Management
 * - Input Validation and Error Handling
 */
public class StudentMarksReportApp {

    /**
     * Main method - Application entry point
     * @param args - Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        System.out.println("\n");
        System.out.println("=".repeat(70));
        System.out.println("  STUDENT MARKS REPORT SYSTEM - Production Grade Application");
        System.out.println("  Developed using Core Java (Java 7 Compatible)");
        System.out.println("=".repeat(70));
        System.out.println("[INFO] Java Version: " + System.getProperty("java.version"));
        System.out.println("[INFO] OS: " + System.getProperty("os.name"));
        System.out.println();

        try {
            // Create and initialize the application controller
            ApplicationController controller = new ApplicationController();

            // Start the application
            controller.startApplication();

            System.exit(0);

        } catch (Exception e) {
            System.out.println("[FATAL ERROR] Failed to start application");
            System.out.println("[FATAL ERROR] Exception: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}

