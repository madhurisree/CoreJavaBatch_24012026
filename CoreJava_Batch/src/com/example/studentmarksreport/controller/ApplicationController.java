package com.example.studentmarksreport.controller;

import com.example.studentmarksreport.model.MarksRepository;
import com.example.studentmarksreport.service.MarksManager;
import com.example.studentmarksreport.service.ReportGenerator;
import com.example.studentmarksreport.view.ConsoleUI;

/**
 * ApplicationController - Controller layer for orchestrating MVC components
 * Production-grade controller implementing the MVC pattern
 *
 * Key Concepts Demonstrated:
 * - MVC architecture pattern
 * - Component initialization and coordination
 * - Application lifecycle management
 * - Logging and monitoring
 */
public class ApplicationController {
    private MarksRepository repository;
    private MarksManager marksManager;
    private ReportGenerator reportGenerator;
    private ConsoleUI consoleUI;

    /**
     * Constructor - Initialize the application controller
     */
    public ApplicationController() {
        System.out.println("[INFO] ========== APPLICATION STARTUP ==========");
        System.out.println("[INFO] Initializing ApplicationController");
        initializeComponents();
    }

    /**
     * Initialize all MVC components
     */
    private void initializeComponents() {
        System.out.println("[INFO] Initializing application components...");

        try {
            // Initialize Model layer
            System.out.println("[INFO] Initializing Model layer (Repository)");
            this.repository = new MarksRepository();

            // Initialize Service layer
            System.out.println("[INFO] Initializing Service layer (Manager and Generator)");
            this.marksManager = new MarksManager(repository);
            this.reportGenerator = new ReportGenerator(repository);

            // Initialize View layer
            System.out.println("[INFO] Initializing View layer (ConsoleUI)");
            this.consoleUI = new ConsoleUI(marksManager, reportGenerator);

            System.out.println("[INFO] All components initialized successfully");
            System.out.println("[INFO] ==========================================");

        } catch (Exception e) {
            System.out.println("[ERROR] Failed to initialize application components");
            System.out.println("[ERROR] Exception: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }

    /**
     * Start the application
     */
    public void startApplication() {
        System.out.println("[INFO] Starting application execution");

        try {
            consoleUI.start();
            System.out.println("[INFO] Application execution completed successfully");
        } catch (Exception e) {
            System.out.println("[ERROR] Application encountered an error during execution");
            System.out.println("[ERROR] Exception: " + e.getMessage());
            e.printStackTrace();
        }

        System.out.println("[INFO] ========== APPLICATION SHUTDOWN ==========");
        System.out.println("[INFO] Thank you for using Student Marks Report System");
        System.out.println("[INFO] ==========================================");
    }

    /**
     * Get the repository instance
     * @return MarksRepository instance
     */
    public MarksRepository getRepository() {
        return repository;
    }

    /**
     * Get the marks manager instance
     * @return MarksManager instance
     */
    public MarksManager getMarksManager() {
        return marksManager;
    }

    /**
     * Get the report generator instance
     * @return ReportGenerator instance
     */
    public ReportGenerator getReportGenerator() {
        return reportGenerator;
    }

    /**
     * Get the console UI instance
     * @return ConsoleUI instance
     */
    public ConsoleUI getConsoleUI() {
        return consoleUI;
    }
}

