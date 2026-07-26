package com.example.studentgradesystem;

/**
 * GradeCalculator class - Uses if-else and nested if statements
 * to calculate and assign grades based on percentage
 * Demonstrates production-grade grade calculation logic
 */
public class GradeCalculator {

    /**
     * Calculate grade based on percentage using nested if-else
     * Demonstrates multiple nested conditions
     */
    public static String calculateGrade(double percentage) {
        String grade = "NA";

        // Main if-else structure for grade calculation
        if (percentage >= 90) {
            grade = "A+";
            if (percentage >= 95) {
                grade = "A+ (Excellent)";
            } else if (percentage >= 92) {
                grade = "A+ (Very Good)";
            } else {
                grade = "A+ (Good)";
            }
        } else if (percentage >= 80) {
            grade = "A";
            if (percentage >= 85) {
                grade = "A (Good)";
            } else {
                grade = "A (Average Good)";
            }
        } else if (percentage >= 70) {
            grade = "B+";
            if (percentage >= 75) {
                grade = "B+ (Satisfactory)";
            } else {
                grade = "B+ (Below Average)";
            }
        } else if (percentage >= 60) {
            grade = "B";
            if (percentage >= 65) {
                grade = "B (Passing)";
            } else {
                grade = "B (Minimum Pass)";
            }
        } else if (percentage >= 50) {
            grade = "C";
            if (percentage >= 55) {
                grade = "C (Just Passing)";
            } else {
                grade = "C (Barely Passing)";
            }
        } else if (percentage >= 40) {
            grade = "D";
            if (percentage >= 45) {
                grade = "D (Poor)";
            } else {
                grade = "D (Very Poor)";
            }
        } else {
            grade = "F (Fail)";
            if (percentage < 10) {
                grade = "F (Critical Fail)";
            }
        }

        return grade;
    }

    /**
     * Check if student has passed
     * Demonstrates simple if-else with logical operators
     */
    public static boolean hasPassedExamination(double percentage) {
        if (percentage >= 40) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Get grade remarks using nested if-else
     */
    public static String getGradeRemarks(double percentage) {
        String remarks = "";

        if (percentage >= 90) {
            if (percentage >= 95) {
                remarks = "Outstanding performance! You are a top achiever.";
            } else {
                remarks = "Excellent performance! Keep up the good work.";
            }
        } else if (percentage >= 75) {
            if (percentage >= 85) {
                remarks = "Very good! You are doing well in your studies.";
            } else {
                remarks = "Good! You need some improvement in few areas.";
            }
        } else if (percentage >= 60) {
            if (percentage >= 70) {
                remarks = "Satisfactory! Focus on weak areas.";
            } else {
                remarks = "Average! You need to study harder.";
            }
        } else if (percentage >= 40) {
            if (percentage >= 50) {
                remarks = "Just passed! Serious effort needed for better grades.";
            } else {
                remarks = "Barely passed! Urgent improvement required.";
            }
        } else {
            remarks = "Failed! Please consult your teachers and work on improvement plan.";
        }

        return remarks;
    }

    /**
     * Calculate scholarship eligibility using nested if
     */
    public static String checkScholarshipEligibility(double percentage, double familyIncome) {
        String eligibility = "";

        if (percentage >= 90) {
            if (familyIncome <= 500000) {
                eligibility = "ELIGIBLE: Merit + Income based scholarship";
            } else {
                eligibility = "ELIGIBLE: Merit based scholarship";
            }
        } else if (percentage >= 75) {
            if (familyIncome <= 300000) {
                eligibility = "ELIGIBLE: Income based scholarship";
            } else {
                eligibility = "NOT ELIGIBLE: Better grades and lower income needed";
            }
        } else {
            eligibility = "NOT ELIGIBLE: Grade criteria not met";
        }

        return eligibility;
    }
}

