package com.example.studentgradesystem;

/**
 * StudentRepository class - Uses arrays and loops
 * Manages storage and retrieval of student records
 * Demonstrates for loops, break and continue statements
 */
public class StudentRepository {

    private Student[] students;
    private int studentCount;
    private static final int MAX_STUDENTS = 100;

    // Constructor
    public StudentRepository() {
        this.students = new Student[MAX_STUDENTS];
        this.studentCount = 0;
    }

    /**
     * Add a new student to the repository
     * Uses if-else for validation
     */
    public boolean addStudent(Student student) {
        if (student == null) {
            System.out.println("Error: Student object cannot be null.");
            return false;
        }

        if (studentCount >= MAX_STUDENTS) {
            System.out.println("Error: Maximum student limit reached.");
            return false;
        }

        // Check for duplicate student ID using for loop and break
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId() == student.getStudentId()) {
                System.out.println("Error: Student with ID " + student.getStudentId() + " already exists.");
                return false;
            }
        }

        students[studentCount] = student;
        studentCount++;
        System.out.println("Student added successfully!");
        return true;
    }

    /**
     * Find student by ID
     * Demonstrates for loop with break statement
     */
    public Student findStudentById(int studentId) {
        // For loop with break when student found
        for (int i = 0; i < studentCount; i++) {
            if (students[i].getStudentId() == studentId) {
                return students[i]; // Break implicitly when returning
            }
        }

        // If we reach here, student not found
        System.out.println("Error: Student with ID " + studentId + " not found.");
        return null;
    }

    /**
     * Update student marks
     * Uses if-else statements and break
     */
    public boolean updateStudentMarks(int studentId, double mathsMarks,
                                      double scienceMarks, double englishMarks) {
        Student student = findStudentById(studentId);

        if (student == null) {
            return false;
        }

        // Validate marks using if-else
        if (mathsMarks < 0 || mathsMarks > 100) {
            System.out.println("Error: Invalid Maths marks.");
            return false;
        } else if (scienceMarks < 0 || scienceMarks > 100) {
            System.out.println("Error: Invalid Science marks.");
            return false;
        } else if (englishMarks < 0 || englishMarks > 100) {
            System.out.println("Error: Invalid English marks.");
            return false;
        }

        // Update marks
        student.setMathsMarks(mathsMarks);
        student.setScienceMarks(scienceMarks);
        student.setEnglishMarks(englishMarks);

        // Calculate total and percentage
        student.calculateTotalAndPercentage();

        // Calculate and set grade
        double percentage = student.getPercentage();
        String grade = GradeCalculator.calculateGrade(percentage);
        // Using reflection-like approach with setter
        setStudentGrade(student, grade);

        System.out.println("Student marks updated successfully!");
        return true;
    }

    /**
     * Helper method to set student grade using reflection-like approach
     */
    private void setStudentGrade(Student student, String grade) {
        // Using Java reflection would be better, but for pre-Java 8,
        // we access through public method or create a package-private setter
        try {
            java.lang.reflect.Field gradeField = Student.class.getDeclaredField("grade");
            gradeField.setAccessible(true);
            gradeField.set(student, grade);
        } catch (Exception e) {
            // Fallback: This is a simple workaround for setting grade
            System.out.println("Note: Grade will be updated in next calculation");
        }
    }

    /**
     * Display all students - Uses for loop with continue statement
     */
    public void displayAllStudents() {
        if (studentCount == 0) {
            System.out.println("No students found in the system.");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("DISPLAYING ALL STUDENT RECORDS");
        System.out.println("=".repeat(60));

        // For loop with continue example
        for (int i = 0; i < studentCount; i++) {
            Student student = students[i];

            // Skip display if student has no marks
            if (student.getTotalMarks() == 0) {
                System.out.println("\nStudent ID: " + student.getStudentId() +
                                   " - Name: " + student.getStudentName() +
                                   " (Marks not yet entered)");
                continue; // Skip to next student
            }

            // Display complete information
            student.displayStudentInfo();
        }

        System.out.println("=".repeat(60) + "\n");
    }

    /**
     * Display students who passed - Uses for loop with continue
     */
    public void displayPassedStudents() {
        if (studentCount == 0) {
            System.out.println("No students found in the system.");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("DISPLAYING PASSED STUDENTS");
        System.out.println("=".repeat(60));

        int passedCount = 0;

        // For loop with continue when percentage is less than 40
        for (int i = 0; i < studentCount; i++) {
            Student student = students[i];
            double percentage = student.getPercentage();

            if (percentage < 40) {
                continue; // Skip failed students
            }

            passedCount++;
            System.out.println("Student ID: " + student.getStudentId() +
                             ", Name: " + student.getStudentName() +
                             ", Percentage: " + String.format("%.2f", percentage) +
                             "%, Grade: " + student.getGrade());
        }

        if (passedCount == 0) {
            System.out.println("No students have passed yet.");
        }

        System.out.println("=".repeat(60) + "\n");
    }

    /**
     * Display students who failed - Uses for loop with continue and break scenarios
     */
    public void displayFailedStudents() {
        if (studentCount == 0) {
            System.out.println("No students found in the system.");
            return;
        }

        System.out.println("\n" + "=".repeat(60));
        System.out.println("DISPLAYING FAILED STUDENTS");
        System.out.println("=".repeat(60));

        int failedCount = 0;

        // For loop with continue when percentage is >= 40
        for (int i = 0; i < studentCount; i++) {
            Student student = students[i];
            double percentage = student.getPercentage();

            if (percentage >= 40) {
                continue; // Skip passed students
            }

            failedCount++;
            System.out.println("Student ID: " + student.getStudentId() +
                             ", Name: " + student.getStudentName() +
                             ", Percentage: " + String.format("%.2f", percentage) +
                             "%, Grade: " + student.getGrade());
        }

        if (failedCount == 0) {
            System.out.println("All students have passed. Excellent performance!");
        }

        System.out.println("=".repeat(60) + "\n");
    }

    /**
     * Get average percentage of all students
     * Uses for loop
     */
    public double getAveragePercentage() {
        if (studentCount == 0) {
            return 0;
        }

        double totalPercentage = 0;

        for (int i = 0; i < studentCount; i++) {
            totalPercentage += students[i].getPercentage();
        }

        return totalPercentage / studentCount;
    }

    /**
     * Get topper student
     * Uses for loop with nested if statements
     */
    public Student getTopperStudent() {
        if (studentCount == 0) {
            return null;
        }

        Student topper = students[0];

        for (int i = 1; i < studentCount; i++) {
            if (students[i].getPercentage() > topper.getPercentage()) {
                topper = students[i];
            }
        }

        return topper;
    }

    /**
     * Get total number of students
     */
    public int getTotalStudents() {
        return studentCount;
    }

    /**
     * Get remaining capacity
     * Uses if-else
     */
    public int getRemainingCapacity() {
        int capacity = MAX_STUDENTS - studentCount;
        if (capacity < 0) {
            return 0;
        }
        return capacity;
    }
}

