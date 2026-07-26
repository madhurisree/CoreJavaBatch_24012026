package com.example.studentmarksreport.service;

import com.example.studentmarksreport.model.Student;
import com.example.studentmarksreport.model.MarksRepository;

/**
 * MarksManager - Service layer for managing student marks operations
 * Production-grade service demonstrating CRUD operations
 *
 * Key Concepts Demonstrated:
 * - Object manipulation and state management
 * - Business logic layer separation
 * - Error handling and validation
 * - Logging for production-grade applications
 */
public class MarksManager {
    private MarksRepository repository;

    /**
     * Constructor to initialize MarksManager
     * @param repository - MarksRepository instance
     */
    public MarksManager(MarksRepository repository) {
        System.out.println("[INFO] Initializing MarksManager");
        this.repository = repository;
    }

    /**
     * Add a new student with marks
     * @param studentId - Student ID
     * @param studentName - Student name
     * @param maths - Maths marks
     * @param science - Science marks
     * @param english - English marks
     * @param history - History marks
     * @return true if added successfully, false otherwise
     */
    public boolean addNewStudent(int studentId, String studentName, double maths,
                                 double science, double english, double history) {
        System.out.println("[INFO] Adding new student: ID=" + studentId + ", Name=" + studentName);

        // Check if student already exists
        if (repository.getStudentById(studentId) != null) {
            System.out.println("[ERROR] Student with ID " + studentId + " already exists");
            return false;
        }

        // Check repository capacity
        if (repository.isFull()) {
            System.out.println("[ERROR] Cannot add student. Repository is full");
            return false;
        }

        // Create and add student
        Student student = new Student(studentId, studentName);
        student.setAllMarks(maths, science, english, history);
        student.calculateTotalAndPercentage();

        boolean result = repository.addStudent(student);
        if (result) {
            System.out.println("[INFO] Student added successfully");
        }
        return result;
    }

    /**
     * Update marks for a student's subject
     * @param studentId - Student ID
     * @param subjectIndex - Subject index
     * @param marks - New marks
     * @return true if updated successfully, false otherwise
     */
    public boolean updateStudentMarks(int studentId, int subjectIndex, double marks) {
        System.out.println("[INFO] Updating marks - StudentID: " + studentId + ", Subject: " +
                          Student.getSubjectName(subjectIndex) + ", Marks: " + marks);

        return repository.updateStudentMarks(studentId, subjectIndex, marks);
    }

    /**
     * Delete a student from the system
     * @param studentId - Student ID to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteStudent(int studentId) {
        System.out.println("[INFO] Deleting student - StudentID: " + studentId);
        return repository.deleteStudent(studentId);
    }

    /**
     * Get details of a specific student
     * @param studentId - Student ID
     * @return Student object if found, null otherwise
     */
    public Student getStudentDetails(int studentId) {
        System.out.println("[INFO] Retrieving student details - StudentID: " + studentId);
        return repository.getStudentById(studentId);
    }

    /**
     * Get all students
     * @return Array of all students
     */
    public Student[] getAllStudents() {
        System.out.println("[INFO] Retrieving all students");
        return repository.getAllStudents();
    }

    /**
     * Search students by name (partial match)
     * @param name - Name to search for
     * @return Array of matching students
     */
    public Student[] searchStudentsByName(String name) {
        System.out.println("[INFO] Searching students by name: " + name);

        Student[] allStudents = repository.getAllStudents();
        Student[] results = new Student[allStudents.length];
        int count = 0;

        String searchName = name.toLowerCase();

        for (int i = 0; i < allStudents.length; i++) {
            if (allStudents[i] != null &&
                allStudents[i].getStudentName().toLowerCase().contains(searchName)) {
                results[count] = allStudents[i];
                count++;
            }
        }

        // Create result array with exact size
        Student[] finalResults = new Student[count];
        for (int i = 0; i < count; i++) {
            finalResults[i] = results[i];
        }

        System.out.println("[DEBUG] Found " + count + " students matching name: " + name);
        return finalResults;
    }

    /**
     * Get students with marks above a threshold
     * @param percentage - Percentage threshold
     * @return Array of students with percentage >= threshold
     */
    public Student[] getStudentsAboveThreshold(double percentage) {
        System.out.println("[INFO] Retrieving students with percentage >= " + percentage);

        Student[] allStudents = repository.getAllStudents();
        Student[] results = new Student[allStudents.length];
        int count = 0;

        for (int i = 0; i < allStudents.length; i++) {
            if (allStudents[i] != null && allStudents[i].getPercentage() >= percentage) {
                results[count] = allStudents[i];
                count++;
            }
        }

        // Create result array with exact size
        Student[] finalResults = new Student[count];
        for (int i = 0; i < count; i++) {
            finalResults[i] = results[i];
        }

        System.out.println("[DEBUG] Found " + count + " students with percentage >= " + percentage);
        return finalResults;
    }

    /**
     * Get students with marks below a threshold
     * @param percentage - Percentage threshold
     * @return Array of students with percentage < threshold
     */
    public Student[] getStudentsBelowThreshold(double percentage) {
        System.out.println("[INFO] Retrieving students with percentage < " + percentage);

        Student[] allStudents = repository.getAllStudents();
        Student[] results = new Student[allStudents.length];
        int count = 0;

        for (int i = 0; i < allStudents.length; i++) {
            if (allStudents[i] != null && allStudents[i].getPercentage() < percentage) {
                results[count] = allStudents[i];
                count++;
            }
        }

        // Create result array with exact size
        Student[] finalResults = new Student[count];
        for (int i = 0; i < count; i++) {
            finalResults[i] = results[i];
        }

        System.out.println("[DEBUG] Found " + count + " students with percentage < " + percentage);
        return finalResults;
    }

    /**
     * Get subject-wise highest scorer
     * @param subjectIndex - Index of subject
     * @return Student object with highest marks in that subject
     */
    public Student getHighestScorerInSubject(int subjectIndex) {
        System.out.println("[INFO] Finding highest scorer in " + Student.getSubjectName(subjectIndex));

        Student[] allStudents = repository.getAllStudents();
        Student highestScorer = null;
        double maxMarks = -1;

        for (int i = 0; i < allStudents.length; i++) {
            if (allStudents[i] != null) {
                double marks = allStudents[i].getMarkBySubject(subjectIndex);
                if (marks > maxMarks) {
                    maxMarks = marks;
                    highestScorer = allStudents[i];
                }
            }
        }

        if (highestScorer != null) {
            System.out.println("[DEBUG] Highest scorer: " + highestScorer.getStudentName() +
                             " with marks: " + maxMarks);
        }
        return highestScorer;
    }

    /**
     * Get subject-wise lowest scorer
     * @param subjectIndex - Index of subject
     * @return Student object with lowest marks in that subject
     */
    public Student getLowestScorerInSubject(int subjectIndex) {
        System.out.println("[INFO] Finding lowest scorer in " + Student.getSubjectName(subjectIndex));

        Student[] allStudents = repository.getAllStudents();
        Student lowestScorer = null;
        double minMarks = 101; // Start with value greater than 100

        for (int i = 0; i < allStudents.length; i++) {
            if (allStudents[i] != null) {
                double marks = allStudents[i].getMarkBySubject(subjectIndex);
                if (marks < minMarks) {
                    minMarks = marks;
                    lowestScorer = allStudents[i];
                }
            }
        }

        if (lowestScorer != null) {
            System.out.println("[DEBUG] Lowest scorer: " + lowestScorer.getStudentName() +
                             " with marks: " + minMarks);
        }
        return lowestScorer;
    }

    /**
     * Get repository information
     * @return String with repository capacity information
     */
    public String getRepositoryInfo() {
        System.out.println("[INFO] Retrieving repository information");
        StringBuilder info = new StringBuilder();
        info.append("Total Students: ").append(repository.getStudentCount()).append("\n");
        info.append("Available Capacity: ").append(repository.getAvailableCapacity()).append("\n");
        info.append("Repository Status: ").append(repository.isFull() ? "FULL" : "AVAILABLE");
        return info.toString();
    }
}

