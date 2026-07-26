package com.example.studentgradesystem;

/**
 * Student class to store student information and marks
 * Production-grade model class with validation
 */
public class Student {
    private int studentId;
    private String studentName;
    private double mathsMarks;
    private double scienceMarks;
    private double englishMarks;
    private double totalMarks;
    private double percentage;
    private String grade;

    // Constructor
    public Student(int studentId, String studentName) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.mathsMarks = 0;
        this.scienceMarks = 0;
        this.englishMarks = 0;
        this.totalMarks = 0;
        this.percentage = 0;
        this.grade = "NA";
    }

    // Getter methods
    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public double getMathsMarks() {
        return mathsMarks;
    }

    public double getScienceMarks() {
        return scienceMarks;
    }

    public double getEnglishMarks() {
        return englishMarks;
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

    // Setter methods with validation
    public void setMathsMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.mathsMarks = marks;
        } else {
            System.out.println("Invalid marks! Marks should be between 0 and 100");
        }
    }

    public void setScienceMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.scienceMarks = marks;
        } else {
            System.out.println("Invalid marks! Marks should be between 0 and 100");
        }
    }

    public void setEnglishMarks(double marks) {
        if (marks >= 0 && marks <= 100) {
            this.englishMarks = marks;
        } else {
            System.out.println("Invalid marks! Marks should be between 0 and 100");
        }
    }

    // Calculate total marks and percentage
    public void calculateTotalAndPercentage() {
        this.totalMarks = this.mathsMarks + this.scienceMarks + this.englishMarks;
        this.percentage = (this.totalMarks / 300) * 100;
    }

    // Display student information
    public void displayStudentInfo() {
        System.out.println("\n========================================");
        System.out.println("Student ID: " + this.studentId);
        System.out.println("Student Name: " + this.studentName);
        System.out.println("Maths Marks: " + this.mathsMarks);
        System.out.println("Science Marks: " + this.scienceMarks);
        System.out.println("English Marks: " + this.englishMarks);
        System.out.println("Total Marks: " + this.totalMarks);
        System.out.println("Percentage: " + String.format("%.2f", this.percentage) + "%");
        System.out.println("Grade: " + this.grade);
        System.out.println("========================================\n");
    }
}

