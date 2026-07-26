package com.example.studentgradesystem;

/**
 * Main class - Entry point for Student Grade Management System
 * Demonstrates production-grade application initialization
 */
public class Main {

    public static void main(String[] args) {
        // Initialize the service
        StudentGradeSystemService service = new StudentGradeSystemService();

        // Run the application
        service.runApplication();
    }
}

