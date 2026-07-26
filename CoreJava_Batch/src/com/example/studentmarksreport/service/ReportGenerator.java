package com.example.studentmarksreport.service;

import com.example.studentmarksreport.model.Student;
import com.example.studentmarksreport.model.MarksRepository;

/**
 * ReportGenerator - Service layer for generating reports and statistics
 * Production-grade service demonstrating business logic
 *
 * Key Concepts Demonstrated:
 * - Array iteration and analysis
 * - Mathematical calculations
 * - StringBuilder for report generation
 * - Comparison logic for finding max/min values
 */
public class ReportGenerator {
    private MarksRepository repository;

    /**
     * Constructor to initialize ReportGenerator
     * @param repository - MarksRepository instance
     */
    public ReportGenerator(MarksRepository repository) {
        System.out.println("[INFO] Initializing ReportGenerator");
        this.repository = repository;
    }

    /**
     * Generate overall report for all students
     * Demonstrates StringBuilder usage for large text generation
     * @return Complete report as String
     */
    public String generateOverallReport() {
        System.out.println("[INFO] Generating overall report for all students");

        StringBuilder report = new StringBuilder();
        report.append("\n");
        report.append("=".repeat(100)).append("\n");
        report.append(String.format("%-10s %-20s %-10s %-12s %-10s %-10s %-10s %-10s %-8s%n",
                "ID", "Name", "Maths", "Science", "English", "History", "Total", "Avg%", "Grade"));
        report.append("=".repeat(100)).append("\n");

        Student[] students = repository.getAllStudents();

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                report.append(String.format("%-10d %-20s %-10.2f %-12.2f %-10.2f %-10.2f %-10.2f %-10.2f %-8s%n",
                        students[i].getStudentId(),
                        students[i].getStudentName(),
                        students[i].getMarkBySubject(Student.MATHS),
                        students[i].getMarkBySubject(Student.SCIENCE),
                        students[i].getMarkBySubject(Student.ENGLISH),
                        students[i].getMarkBySubject(Student.HISTORY),
                        students[i].getTotalMarks(),
                        students[i].getPercentage(),
                        students[i].getGrade()));
            }
        }

        report.append("=".repeat(100)).append("\n");

        return report.toString();
    }

    /**
     * Generate statistics report
     * @return Statistics as String
     */
    public String generateStatisticsReport() {
        System.out.println("[INFO] Generating statistics report");

        Student[] students = repository.getAllStudents();

        if (students.length == 0) {
            System.out.println("[WARN] No students found in repository");
            return "No students available for statistics.";
        }

        // Initialize variables for calculations
        double[] subjectHighest = new double[Student.getNumSubjects()];
        double[] subjectLowest = new double[Student.getNumSubjects()];
        double[] subjectAverage = new double[Student.getNumSubjects()];
        double[] subjectTotal = new double[Student.getNumSubjects()];

        // Initialize highest with 0 and lowest with 100
        for (int i = 0; i < Student.getNumSubjects(); i++) {
            subjectHighest[i] = 0;
            subjectLowest[i] = 100;
            subjectTotal[i] = 0;
        }

        // Calculate statistics for each subject
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                for (int j = 0; j < Student.getNumSubjects(); j++) {
                    double marks = students[i].getMarkBySubject(j);

                    // Update highest
                    if (marks > subjectHighest[j]) {
                        subjectHighest[j] = marks;
                    }

                    // Update lowest
                    if (marks < subjectLowest[j]) {
                        subjectLowest[j] = marks;
                    }

                    // Add to total
                    subjectTotal[j] += marks;
                }
            }
        }

        // Calculate averages
        for (int i = 0; i < Student.getNumSubjects(); i++) {
            subjectAverage[i] = subjectTotal[i] / students.length;
        }

        // Build report using StringBuilder
        StringBuilder report = new StringBuilder();
        report.append("\n");
        report.append("*".repeat(80)).append("\n");
        report.append(String.format("%60s%n", "STATISTICS REPORT"));
        report.append("*".repeat(80)).append("\n");

        for (int i = 0; i < Student.getNumSubjects(); i++) {
            report.append("\n").append(Student.getSubjectName(i).toUpperCase()).append(" STATISTICS:\n");
            report.append("-".repeat(50)).append("\n");
            report.append(String.format("  Highest Score  : %.2f%n", subjectHighest[i]));
            report.append(String.format("  Lowest Score   : %.2f%n", subjectLowest[i]));
            report.append(String.format("  Average Score  : %.2f%n", subjectAverage[i]));
        }

        report.append("\n").append("*".repeat(80)).append("\n");

        return report.toString();
    }

    /**
     * Get top performers
     * @param count - Number of top performers to retrieve
     * @return Report of top performers
     */
    public String getTopPerformers(int count) {
        System.out.println("[INFO] Generating top performers report (top " + count + ")");

        Student[] students = repository.getAllStudents();

        if (students.length == 0) {
            return "No students available.";
        }

        // Create array of students with their percentages for sorting
        StudentPerformance[] performances = new StudentPerformance[students.length];

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                performances[i] = new StudentPerformance(
                    students[i].getStudentId(),
                    students[i].getStudentName(),
                    students[i].getPercentage(),
                    students[i].getGrade()
                );
            }
        }

        // Bubble sort - Sort by percentage in descending order
        for (int i = 0; i < performances.length - 1; i++) {
            for (int j = 0; j < performances.length - i - 1; j++) {
                if (performances[j].getPercentage() < performances[j + 1].getPercentage()) {
                    // Swap
                    StudentPerformance temp = performances[j];
                    performances[j] = performances[j + 1];
                    performances[j + 1] = temp;
                }
            }
        }

        // Build report
        StringBuilder report = new StringBuilder();
        report.append("\n");
        report.append("+".repeat(60)).append("\n");
        report.append(String.format("%45s%n", "TOP PERFORMERS"));
        report.append("+".repeat(60)).append("\n");
        report.append(String.format("%-5s %-20s %-15s %-10s%n", "Rank", "Name", "Percentage", "Grade"));
        report.append("-".repeat(60)).append("\n");

        int limit = Math.min(count, performances.length);
        for (int i = 0; i < limit; i++) {
            report.append(String.format("%-5d %-20s %-15.2f%% %-10s%n",
                    (i + 1),
                    performances[i].getStudentName(),
                    performances[i].getPercentage(),
                    performances[i].getGrade()));
        }

        report.append("+".repeat(60)).append("\n");

        return report.toString();
    }

    /**
     * Get students by grade
     * @param grade - Grade to filter by
     * @return Report of students with specified grade
     */
    public String getStudentsByGrade(String grade) {
        System.out.println("[INFO] Generating students by grade: " + grade);

        Student[] students = repository.getAllStudents();
        StringBuilder report = new StringBuilder();

        report.append("\n");
        report.append("~".repeat(70)).append("\n");
        report.append(String.format("%-50s | Grade: %s%n", "STUDENTS BY GRADE REPORT", grade));
        report.append("~".repeat(70)).append("\n");
        report.append(String.format("%-10s %-25s %-15s %-10s%n", "ID", "Name", "Percentage", "Grade"));
        report.append("-".repeat(70)).append("\n");

        int count = 0;
        for (int i = 0; i < students.length; i++) {
            if (students[i] != null && students[i].getGrade().equalsIgnoreCase(grade)) {
                report.append(String.format("%-10d %-25s %-15.2f%% %-10s%n",
                        students[i].getStudentId(),
                        students[i].getStudentName(),
                        students[i].getPercentage(),
                        students[i].getGrade()));
                count++;
            }
        }

        report.append("-".repeat(70)).append("\n");
        report.append("Total students with grade ").append(grade).append(": ").append(count).append("\n");
        report.append("~".repeat(70)).append("\n");

        return report.toString();
    }

    /**
     * Get subject-wise analysis
     * @param subjectIndex - Index of subject to analyze
     * @return Analysis report for the subject
     */
    public String getSubjectWiseAnalysis(int subjectIndex) {
        System.out.println("[INFO] Generating subject-wise analysis for: " + Student.getSubjectName(subjectIndex));

        Student[] students = repository.getAllStudents();
        String subjectName = Student.getSubjectName(subjectIndex);

        StringBuilder report = new StringBuilder();
        report.append("\n");
        report.append("#".repeat(70)).append("\n");
        report.append(String.format("%50s%n", "SUBJECT ANALYSIS: " + subjectName.toUpperCase()));
        report.append("#".repeat(70)).append("\n");
        report.append(String.format("%-10s %-25s %-15s%n", "ID", "Name", "Marks"));
        report.append("-".repeat(70)).append("\n");

        for (int i = 0; i < students.length; i++) {
            if (students[i] != null) {
                report.append(String.format("%-10d %-25s %-15.2f%n",
                        students[i].getStudentId(),
                        students[i].getStudentName(),
                        students[i].getMarkBySubject(subjectIndex)));
            }
        }

        report.append("#".repeat(70)).append("\n");

        return report.toString();
    }

    /**
     * Inner class to store student performance data
     */
    private static class StudentPerformance {
        private int studentId;
        private String studentName;
        private double percentage;
        private String grade;

        public StudentPerformance(int studentId, String studentName, double percentage, String grade) {
            this.studentId = studentId;
            this.studentName = studentName;
            this.percentage = percentage;
            this.grade = grade;
        }

        public int getStudentId() {
            return studentId;
        }

        public String getStudentName() {
            return studentName;
        }

        public double getPercentage() {
            return percentage;
        }

        public String getGrade() {
            return grade;
        }
    }
}

