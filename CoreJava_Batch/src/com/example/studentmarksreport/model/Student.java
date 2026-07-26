package com.example.studentmarksreport.model;

/**
 * Student Model Class - Represents a student entity with marks data
 * Production-grade model following MVC architecture
 *
 * Key Concepts Demonstrated:
 * - Object-oriented programming (encapsulation)
 * - Instance variables and data types
 * - Getters and setters for data access
 * - String manipulation for display
 */
public class Student {
    private int studentId;
    private String studentName;
    private double[] subjectMarks; // Array to store marks for different subjects
    private static final int NUM_SUBJECTS = 4; // Maths, Science, English, History
    private static final String[] SUBJECT_NAMES = {"Maths", "Science", "English", "History"};

    // Subject indices for clarity
    public static final int MATHS = 0;
    public static final int SCIENCE = 1;
    public static final int ENGLISH = 2;
    public static final int HISTORY = 3;

    private double totalMarks;
    private double percentage;
    private String grade;

    /**
     * Constructor to initialize Student object
     * @param studentId - Unique identifier for student
     * @param studentName - Name of the student
     */
    public Student(int studentId, String studentName) {
        System.out.println("[INFO] Creating Student object - ID: " + studentId + ", Name: " + studentName);
        this.studentId = studentId;
        this.studentName = studentName;
        this.subjectMarks = new double[NUM_SUBJECTS];
        initializeMarks();
        this.totalMarks = 0.0;
        this.percentage = 0.0;
        this.grade = "NA";
    }

    /**
     * Initialize all subject marks to 0
     */
    private void initializeMarks() {
        for (int i = 0; i < NUM_SUBJECTS; i++) {
            this.subjectMarks[i] = 0.0;
        }
    }

    // ============= Getter Methods =============

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public double[] getSubjectMarks() {
        return subjectMarks;
    }

    public double getMarkBySubject(int subjectIndex) {
        if (subjectIndex >= 0 && subjectIndex < NUM_SUBJECTS) {
            return subjectMarks[subjectIndex];
        }
        return 0.0;
    }

    public double getTotalMarks() {
        return totalMarks;
    }

    public double getPercentage() {
        return percentage;
    }

    public String getGrade() {
        return grade;
    }

    public static String getSubjectName(int subjectIndex) {
        if (subjectIndex >= 0 && subjectIndex < NUM_SUBJECTS) {
            return SUBJECT_NAMES[subjectIndex];
        }
        return "Unknown";
    }

    public static int getNumSubjects() {
        return NUM_SUBJECTS;
    }

    // ============= Setter Methods =============

    /**
     * Set marks for a specific subject
     * @param subjectIndex - Index of the subject
     * @param marks - Marks obtained (0-100)
     */
    public void setMarkBySubject(int subjectIndex, double marks) {
        if (subjectIndex >= 0 && subjectIndex < NUM_SUBJECTS) {
            if (marks >= 0 && marks <= 100) {
                this.subjectMarks[subjectIndex] = marks;
                System.out.println("[DEBUG] Set " + SUBJECT_NAMES[subjectIndex] + " marks: " + marks + " for Student ID: " + studentId);
            } else {
                System.out.println("[ERROR] Invalid marks value: " + marks + ". Marks must be between 0-100");
            }
        } else {
            System.out.println("[ERROR] Invalid subject index: " + subjectIndex);
        }
    }

    /**
     * Set all marks at once
     * @param maths - Maths marks
     * @param science - Science marks
     * @param english - English marks
     * @param history - History marks
     */
    public void setAllMarks(double maths, double science, double english, double history) {
        System.out.println("[DEBUG] Setting all marks for Student ID: " + studentId);
        setMarkBySubject(MATHS, maths);
        setMarkBySubject(SCIENCE, science);
        setMarkBySubject(ENGLISH, english);
        setMarkBySubject(HISTORY, history);
    }

    /**
     * Calculate total and percentage marks
     * Uses 1D array iteration to sum all subject marks
     */
    public void calculateTotalAndPercentage() {
        double total = 0.0;

        // Iterate through 1D array of subject marks
        for (int i = 0; i < subjectMarks.length; i++) {
            total += subjectMarks[i];
        }

        this.totalMarks = total;
        this.percentage = (total / (NUM_SUBJECTS * 100)) * 100; // Average percentage

        System.out.println("[DEBUG] Calculated Total: " + totalMarks + ", Percentage: " + percentage + " for Student ID: " + studentId);
        calculateGrade();
    }

    /**
     * Calculate grade based on percentage
     */
    private void calculateGrade() {
        if (percentage >= 90) {
            this.grade = "A+";
        } else if (percentage >= 80) {
            this.grade = "A";
        } else if (percentage >= 70) {
            this.grade = "B+";
        } else if (percentage >= 60) {
            this.grade = "B";
        } else if (percentage >= 50) {
            this.grade = "C";
        } else {
            this.grade = "F";
        }
    }

    /**
     * Get a formatted string representation of the student using StringBuffer
     * Demonstrates Java 7 StringBuffer usage (thread-safe, mutable)
     */
    public String getFormattedStudentInfo() {
        StringBuffer sb = new StringBuffer();
        sb.append("Student ID: ").append(studentId).append(" | ");
        sb.append("Name: ").append(studentName).append(" | ");
        sb.append("Total: ").append(String.format("%.2f", totalMarks)).append(" | ");
        sb.append("Percentage: ").append(String.format("%.2f", percentage)).append("% | ");
        sb.append("Grade: ").append(grade);

        return sb.toString();
    }

    /**
     * Get detailed student report as String
     * Demonstrates StringBuilder usage (non-thread-safe, faster for local use)
     */
    public String getDetailedReport() {
        StringBuilder report = new StringBuilder();
        report.append("\n========== STUDENT REPORT ==========\n");
        report.append("Student ID: ").append(studentId).append("\n");
        report.append("Student Name: ").append(studentName).append("\n");
        report.append("------------- Subject Marks -------\n");

        // Iterate through all subjects using static array
        for (int i = 0; i < NUM_SUBJECTS; i++) {
            report.append(SUBJECT_NAMES[i]).append(": ").append(String.format("%.2f", subjectMarks[i])).append("\n");
        }

        report.append("------------ Summary ---------------\n");
        report.append("Total Marks: ").append(String.format("%.2f", totalMarks)).append("\n");
        report.append("Percentage: ").append(String.format("%.2f", percentage)).append("%\n");
        report.append("Grade: ").append(grade).append("\n");
        report.append("====================================\n");

        return report.toString();
    }

    /**
     * Override toString method for standard object representation
     */
    @Override
    public String toString() {
        return getFormattedStudentInfo();
    }
}

