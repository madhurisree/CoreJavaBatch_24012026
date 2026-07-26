package com.example.studentgradesystem;

/**
 * StudentGradeSystem class - Main service class
 * Manages the overall operations of the grade system
 * Demonstrates business logic with if-else and loops
 */
public class StudentGradeSystemService {

    private StudentRepository repository;
    private StudentInputManager inputManager;

    // Constructor
    public StudentGradeSystemService() {
        this.repository = new StudentRepository();
        this.inputManager = new StudentInputManager();
    }

    /**
     * Add new student to system
     * Uses if-else for validation
     */
    public void addNewStudent() {
        System.out.println("\n=== ADD NEW STUDENT ===");

        // Get student details
        int studentId = inputManager.getStudentId();
        String studentName = inputManager.getStudentName();

        // Create new student object
        Student student = new Student(studentId, studentName);

        // Add to repository
        if (repository.addStudent(student)) {
            System.out.println("Student ID: " + studentId + ", Name: " + studentName);
        }
    }

    /**
     * Add marks for existing student
     * Uses nested if-else statements
     */
    public void addMarksForStudent() {
        System.out.println("\n=== ADD MARKS FOR STUDENT ===");

        int studentId = inputManager.getStudentId(); // Get valid student ID

        // Find student
        Student student = repository.findStudentById(studentId);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        // Check if marks already entered using if-else
        if (student.getTotalMarks() > 0) {
            if (inputManager.getConfirmation("Marks already exist. Do you want to update?")) {
                // Proceed with update
            } else {
                System.out.println("Operation cancelled.");
                return;
            }
        }

        // Get marks for all subjects
        System.out.println("\nEnter marks for all subjects:");
        double mathsMarks = inputManager.getMarksForSubject("Maths");
        double scienceMarks = inputManager.getMarksForSubject("Science");
        double englishMarks = inputManager.getMarksForSubject("English");

        // Update student marks
        if (repository.updateStudentMarks(studentId, mathsMarks, scienceMarks, englishMarks)) {
            // Calculate and display grade
            student = repository.findStudentById(studentId);
            if (student != null) {
                double percentage = student.getPercentage();
                String grade = GradeCalculator.calculateGrade(percentage);
                String remarks = GradeCalculator.getGradeRemarks(percentage);

                System.out.println("\n--- GRADE INFORMATION ---");
                System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
                System.out.println("Grade: " + grade);
                System.out.println("Remarks: " + remarks);
                System.out.println("------------------------\n");
            }
        }
    }

    /**
     * View specific student information
     * Uses if-else statements
     */
    public void viewStudentInfo() {
        System.out.println("\n=== VIEW STUDENT INFORMATION ===");

        int studentId = inputManager.getStudentId(); // Get valid student ID

        Student student = repository.findStudentById(studentId);

        if (student != null) {
            student.displayStudentInfo();

            // Display additional info using if-else
            double percentage = student.getPercentage();
            if (percentage >= 40) {
                String remarks = GradeCalculator.getGradeRemarks(percentage);
                System.out.println("Remarks: " + remarks);

                // Check scholarship eligibility
                System.out.print("Enter family income for scholarship check (or 0 to skip): ");
                double income = inputManager.getFamilyIncome();

                if (income > 0) {
                    String scholarship = GradeCalculator.checkScholarshipEligibility(percentage, income);
                    System.out.println("Scholarship Status: " + scholarship);
                }
            } else {
                System.out.println("Remarks: Failed! Please consult teachers for improvement plan.");
            }
        }
    }

    /**
     * View all students
     */
    public void viewAllStudents() {
        repository.displayAllStudents();
    }

    /**
     * View passed students only
     */
    public void viewPassedStudents() {
        repository.displayPassedStudents();
    }

    /**
     * View failed students only
     */
    public void viewFailedStudents() {
        repository.displayFailedStudents();
    }

    /**
     * View class statistics
     * Demonstrates complex if-else logic
     */
    public void viewClassStatistics() {
        int totalStudents = repository.getTotalStudents();

        if (totalStudents == 0) {
            System.out.println("\nNo students in the system.");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("CLASS STATISTICS");
        System.out.println("=".repeat(60));

        System.out.println("Total Students: " + totalStudents);
        System.out.println("System Capacity: " + repository.getRemainingCapacity() + " more students can be added");

        double avgPercentage = repository.getAveragePercentage();
        System.out.println("Average Percentage: " + String.format("%.2f", avgPercentage) + "%");

        // Display topper using if-else
        Student topper = repository.getTopperStudent();
        if (topper != null) {
            System.out.println("\nTopper Student:");
            System.out.println("  Name: " + topper.getStudentName());
            System.out.println("  ID: " + topper.getStudentId());
            System.out.println("  Percentage: " + String.format("%.2f", topper.getPercentage()) + "%");
            System.out.println("  Grade: " + topper.getGrade());
        }

        // Performance analysis using if-else
        if (avgPercentage >= 90) {
            System.out.println("\nClass Performance: EXCELLENT - Outstanding achievement!");
        } else if (avgPercentage >= 75) {
            System.out.println("\nClass Performance: VERY GOOD - Keep up the good work!");
        } else if (avgPercentage >= 60) {
            System.out.println("\nClass Performance: SATISFACTORY - Room for improvement!");
        } else if (avgPercentage >= 40) {
            System.out.println("\nClass Performance: AVERAGE - Needs significant improvement!");
        } else {
            System.out.println("\nClass Performance: POOR - Urgent intervention required!");
        }

        System.out.println("=".repeat(60) + "\n");
    }

    /**
     * Display main menu and get user choice
     */
    public void displayMainMenu() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60));
        System.out.println("1. Add New Student");
        System.out.println("2. Add/Update Marks for Student");
        System.out.println("3. View Specific Student Information");
        System.out.println("4. View All Students");
        System.out.println("5. View Class Statistics");
        System.out.println("6. Exit System");
        System.out.println("=".repeat(60));
    }

    /**
     * Run the main application loop
     * Demonstrates while loop with break statement
     */
    public void runApplication() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("WELCOME TO STUDENT GRADE MANAGEMENT SYSTEM");
        System.out.println("=".repeat(60));

        boolean running = true;

        // Main loop with break condition
        while (running) {
            displayMainMenu();
            int choice = inputManager.getMenuChoice();

            // Switch-like behavior using if-else with break
            if (choice == 1) {
                addNewStudent();
            } else if (choice == 2) {
                addMarksForStudent();
            } else if (choice == 3) {
                viewStudentInfo();
            } else if (choice == 4) {
                viewAllStudents();
            } else if (choice == 5) {
                viewClassStatistics();
            } else if (choice == 6) {
                // Break from main loop
                running = false;
                System.out.println("\nThank you for using Student Grade Management System!");
                System.out.println("=".repeat(60));
                break; // Explicit break statement
            } else {
                System.out.println("Invalid choice! Please enter a number between 1 and 6.");
                continue; // Continue to next iteration
            }
        }

        // Close resources
        inputManager.closeScanner();
    }
}

