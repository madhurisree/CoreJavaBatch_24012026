package com.example.studentmarksreport.view;

import com.example.studentmarksreport.model.Student;
import com.example.studentmarksreport.service.MarksManager;
import com.example.studentmarksreport.service.ReportGenerator;
import com.example.studentmarksreport.util.InputUtil;
import com.example.studentmarksreport.util.ValidationUtil;

/**
 * ConsoleUI - View layer for menu-driven console interface
 * Production-grade user interface implementation
 *
 * Key Concepts Demonstrated:
 * - Menu-driven console application
 * - Do-while loop for menu navigation
 * - User interaction and input collection
 * - Output formatting and display
 * - Integration of Model, Service, and View layers
 */
public class ConsoleUI {
    private MarksManager marksManager;
    private ReportGenerator reportGenerator;

    // Menu options
    private static final String[] MAIN_MENU_ITEMS = {
        "View Overall Report",
        "View Statistics Report",
        "View Top Performers",
        "View Students by Grade",
        "View Subject-wise Analysis",
        "Add New Student",
        "Update Student Marks",
        "Delete Student",
        "Search Student by Name",
        "View Student Details",
        "View Repository Info",
        "Exit"
    };

    /**
     * Constructor to initialize ConsoleUI
     * @param marksManager - MarksManager instance
     * @param reportGenerator - ReportGenerator instance
     */
    public ConsoleUI(MarksManager marksManager, ReportGenerator reportGenerator) {
        System.out.println("[INFO] Initializing ConsoleUI");
        this.marksManager = marksManager;
        this.reportGenerator = reportGenerator;
    }

    /**
     * Start the application
     * Main menu loop using do-while structure
     */
    public void start() {
        System.out.println("[INFO] Starting Student Marks Report Application");

        int choice;

        // Display welcome banner
        displayWelcomeBanner();

        // Main menu loop
        do {
            choice = InputUtil.displayMenuAndGetChoice(
                "STUDENT MARKS REPORT SYSTEM - MAIN MENU",
                MAIN_MENU_ITEMS
            );

            System.out.println("[DEBUG] Processing menu choice: " + choice);

            // Process menu choice
            if (!processMenuChoice(choice)) {
                break; // Exit if choice is 12 (Exit option)
            }

            InputUtil.pressEnterToContinue("\nPress Enter to continue...");

        } while (true);

        System.out.println("[INFO] Exiting Student Marks Report Application");
        InputUtil.closeScanner();
    }

    /**
     * Display welcome banner
     */
    private void displayWelcomeBanner() {
        System.out.println("\n");
        System.out.println("*".repeat(70));
        System.out.println(String.format("%25s%n", "WELCOME TO"));
        System.out.println(String.format("%20s%n", "Student Marks Report System"));
        System.out.println(String.format("%25s%n", "(Production Grade Application)"));
        System.out.println("*".repeat(70));
        System.out.println();
        System.out.println("This application demonstrates Core Java concepts:");
        System.out.println("  • Object-Oriented Programming (OOP)");
        System.out.println("  • 1D and 2D Array Usage");
        System.out.println("  • String, StringBuffer, and StringBuilder");
        System.out.println("  • MVC Architecture Pattern");
        System.out.println("  • Production-grade Logging");
        System.out.println("  • Input Validation and Error Handling");
        System.out.println("*".repeat(70));
    }

    /**
     * Process menu choice
     * @param choice - Menu choice selected by user
     * @return false if exit option selected, true otherwise
     */
    private boolean processMenuChoice(int choice) {
        System.out.println("[DEBUG] Processing choice: " + choice);

        // Validate menu choice
        if (!ValidationUtil.isValidMenuChoice(choice, 1, MAIN_MENU_ITEMS.length)) {
            InputUtil.displayError("Invalid choice selected!");
            return true;
        }

        switch (choice) {
            case 1:
                showOverallReport();
                break;
            case 2:
                showStatisticsReport();
                break;
            case 3:
                showTopPerformers();
                break;
            case 4:
                showStudentsByGrade();
                break;
            case 5:
                showSubjectWiseAnalysis();
                break;
            case 6:
                addNewStudent();
                break;
            case 7:
                updateStudentMarks();
                break;
            case 8:
                deleteStudent();
                break;
            case 9:
                searchStudentByName();
                break;
            case 10:
                viewStudentDetails();
                break;
            case 11:
                viewRepositoryInfo();
                break;
            case 12:
                return false; // Exit
            default:
                InputUtil.displayError("Unknown option!");
        }

        return true;
    }

    /**
     * Show overall report of all students
     */
    private void showOverallReport() {
        System.out.println("[INFO] User selected: View Overall Report");
        String report = reportGenerator.generateOverallReport();
        System.out.println(report);
    }

    /**
     * Show statistics report
     */
    private void showStatisticsReport() {
        System.out.println("[INFO] User selected: View Statistics Report");
        String report = reportGenerator.generateStatisticsReport();
        System.out.println(report);
    }

    /**
     * Show top performers
     */
    private void showTopPerformers() {
        System.out.println("[INFO] User selected: View Top Performers");

        int count = InputUtil.readInteger("Enter number of top performers to display: ");

        if (ValidationUtil.isValidCount(count, marksManager.getAllStudents().length)) {
            String report = reportGenerator.getTopPerformers(count);
            System.out.println(report);
        } else {
            InputUtil.displayError("Invalid count entered!");
        }
    }

    /**
     * Show students by grade
     */
    private void showStudentsByGrade() {
        System.out.println("[INFO] User selected: View Students by Grade");

        System.out.println("Available grades: A+, A, B+, B, C, F");
        String grade = InputUtil.readString("Enter grade to filter: ");

        if (ValidationUtil.isValidGrade(grade)) {
            String report = reportGenerator.getStudentsByGrade(grade);
            System.out.println(report);
        } else {
            InputUtil.displayError("Invalid grade entered!");
        }
    }

    /**
     * Show subject-wise analysis
     */
    private void showSubjectWiseAnalysis() {
        System.out.println("[INFO] User selected: View Subject-wise Analysis");

        System.out.println("\nAvailable Subjects:");
        for (int i = 0; i < Student.getNumSubjects(); i++) {
            System.out.println((i + 1) + ". " + Student.getSubjectName(i));
        }

        int subjectChoice = InputUtil.readInteger("Select subject (1-" + Student.getNumSubjects() + "): ");

        if (ValidationUtil.isValidMenuChoice(subjectChoice, 1, Student.getNumSubjects())) {
            int subjectIndex = subjectChoice - 1;
            String report = reportGenerator.getSubjectWiseAnalysis(subjectIndex);
            System.out.println(report);
        } else {
            InputUtil.displayError("Invalid subject selection!");
        }
    }

    /**
     * Add new student to the system
     */
    private void addNewStudent() {
        System.out.println("[INFO] User selected: Add New Student");
        InputUtil.displayHeader("ADD NEW STUDENT");

        int studentId = InputUtil.readInteger("Enter Student ID: ");

        if (!ValidationUtil.isValidStudentId(studentId)) {
            InputUtil.displayError("Invalid Student ID!");
            return;
        }

        String studentName = InputUtil.readString("Enter Student Name: ");

        if (!ValidationUtil.isValidStudentName(studentName)) {
            InputUtil.displayError("Invalid Student Name!");
            return;
        }

        // Get marks for each subject
        double maths = InputUtil.readDouble("Enter Maths Marks (0-100): ");
        if (!ValidationUtil.isValidMarks(maths)) {
            InputUtil.displayError("Invalid Maths marks!");
            return;
        }

        double science = InputUtil.readDouble("Enter Science Marks (0-100): ");
        if (!ValidationUtil.isValidMarks(science)) {
            InputUtil.displayError("Invalid Science marks!");
            return;
        }

        double english = InputUtil.readDouble("Enter English Marks (0-100): ");
        if (!ValidationUtil.isValidMarks(english)) {
            InputUtil.displayError("Invalid English marks!");
            return;
        }

        double history = InputUtil.readDouble("Enter History Marks (0-100): ");
        if (!ValidationUtil.isValidMarks(history)) {
            InputUtil.displayError("Invalid History marks!");
            return;
        }

        // Add student
        if (marksManager.addNewStudent(studentId, studentName, maths, science, english, history)) {
            InputUtil.displaySuccess("Student added successfully!");
        } else {
            InputUtil.displayError("Failed to add student!");
        }
    }

    /**
     * Update student marks
     */
    private void updateStudentMarks() {
        System.out.println("[INFO] User selected: Update Student Marks");
        InputUtil.displayHeader("UPDATE STUDENT MARKS");

        int studentId = InputUtil.readInteger("Enter Student ID to update: ");

        Student student = marksManager.getStudentDetails(studentId);
        if (student == null) {
            InputUtil.displayError("Student not found!");
            return;
        }

        InputUtil.displayMessage("Current marks for " + student.getStudentName() + ":", "INFO");
        for (int i = 0; i < Student.getNumSubjects(); i++) {
            System.out.println((i + 1) + ". " + Student.getSubjectName(i) + ": " +
                            String.format("%.2f", student.getMarkBySubject(i)));
        }

        int subjectChoice = InputUtil.readInteger("Select subject to update (1-" + Student.getNumSubjects() + "): ");

        if (!ValidationUtil.isValidMenuChoice(subjectChoice, 1, Student.getNumSubjects())) {
            InputUtil.displayError("Invalid subject selection!");
            return;
        }

        int subjectIndex = subjectChoice - 1;
        double newMarks = InputUtil.readDouble("Enter new marks (0-100): ");

        if (!ValidationUtil.isValidMarks(newMarks)) {
            InputUtil.displayError("Invalid marks!");
            return;
        }

        if (marksManager.updateStudentMarks(studentId, subjectIndex, newMarks)) {
            InputUtil.displaySuccess("Marks updated successfully!");
        } else {
            InputUtil.displayError("Failed to update marks!");
        }
    }

    /**
     * Delete student from the system
     */
    private void deleteStudent() {
        System.out.println("[INFO] User selected: Delete Student");
        InputUtil.displayHeader("DELETE STUDENT");

        int studentId = InputUtil.readInteger("Enter Student ID to delete: ");

        Student student = marksManager.getStudentDetails(studentId);
        if (student == null) {
            InputUtil.displayError("Student not found!");
            return;
        }

        String confirm = InputUtil.readString("Are you sure you want to delete " +
                                            student.getStudentName() + "? (yes/no): ");

        if (confirm.equalsIgnoreCase("yes")) {
            if (marksManager.deleteStudent(studentId)) {
                InputUtil.displaySuccess("Student deleted successfully!");
            } else {
                InputUtil.displayError("Failed to delete student!");
            }
        } else {
            InputUtil.displayMessage("Deletion cancelled.", "INFO");
        }
    }

    /**
     * Search student by name
     */
    private void searchStudentByName() {
        System.out.println("[INFO] User selected: Search Student by Name");
        InputUtil.displayHeader("SEARCH STUDENT BY NAME");

        String name = InputUtil.readString("Enter student name (or partial name): ");

        Student[] results = marksManager.searchStudentsByName(name);

        if (results.length == 0) {
            InputUtil.displayWarning("No students found with name containing: " + name);
            return;
        }

        System.out.println("\nSearch Results (" + results.length + " found):");
        System.out.println("-".repeat(70));

        for (int i = 0; i < results.length; i++) {
            System.out.println(results[i].getFormattedStudentInfo());
        }
    }

    /**
     * View student details
     */
    private void viewStudentDetails() {
        System.out.println("[INFO] User selected: View Student Details");
        InputUtil.displayHeader("STUDENT DETAILS");

        int studentId = InputUtil.readInteger("Enter Student ID: ");

        Student student = marksManager.getStudentDetails(studentId);

        if (student == null) {
            InputUtil.displayError("Student not found!");
            return;
        }

        System.out.println(student.getDetailedReport());
    }

    /**
     * View repository information
     */
    private void viewRepositoryInfo() {
        System.out.println("[INFO] User selected: View Repository Info");
        InputUtil.displayHeader("REPOSITORY INFORMATION");

        String info = marksManager.getRepositoryInfo();
        System.out.println(info);
    }
}

