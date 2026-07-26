package com.example.studentmarksreport.model;

/**
 * MarksRepository - Data storage layer using 2D array for marks data
 * Production-grade repository demonstrating array-based data persistence
 *
 * Key Concepts Demonstrated:
 * - 2D array for storing marks (rows=students, columns=subjects+metadata)
 * - 1D array management (array of Student objects)
 * - Data access patterns and retrieval methods
 * - Logging and error handling
 */
public class MarksRepository {
    private Student[] studentDatabase; // 1D array of Student objects
    private double[][] marksData; // 2D array: [student][subject] for raw marks export
    private int studentCount;
    private static final int MAX_STUDENTS = 50;
    private static final int MARKS_COLUMNS = 5; // 4 subjects + 1 for status flag

    /**
     * Constructor to initialize repository with sample data
     */
    public MarksRepository() {
        System.out.println("[INFO] Initializing MarksRepository with capacity for " + MAX_STUDENTS + " students");
        this.studentDatabase = new Student[MAX_STUDENTS];
        this.marksData = new double[MAX_STUDENTS][MARKS_COLUMNS];
        this.studentCount = 0;
        initializeSampleData();
    }

    /**
     * Initialize repository with sample student data
     * Demonstrates array population and object creation
     */
    private void initializeSampleData() {
        System.out.println("[INFO] Loading sample student data...");

        // Define sample data
        String[][] sampleData = {
            {"101", "Raj Kumar", "88.5", "92.0", "85.5", "90.0"},
            {"102", "Priya Sharma", "95.0", "94.5", "96.0", "93.5"},
            {"103", "Amit Patel", "72.0", "68.5", "75.0", "70.5"},
            {"104", "Anjali Singh", "82.5", "80.0", "84.5", "79.0"},
            {"105", "Vikram Desai", "91.0", "89.5", "88.0", "92.5"},
            {"106", "Neha Gupta", "65.5", "70.0", "68.5", "72.0"},
            {"107", "Karan Verma", "78.0", "76.5", "80.0", "77.5"},
            {"108", "Divya Nair", "86.5", "88.0", "87.5", "85.5"},
            {"109", "Sanjay Rao", "71.0", "73.5", "69.5", "72.0"},
            {"110", "Meera Chopra", "93.5", "91.0", "94.5", "92.0"}
        };

        // Load sample data into repository
        for (int i = 0; i < sampleData.length; i++) {
            int id = Integer.parseInt(sampleData[i][0]);
            String name = sampleData[i][1];

            Student student = new Student(id, name);

            // Set marks for each subject
            student.setMarkBySubject(Student.MATHS, Double.parseDouble(sampleData[i][2]));
            student.setMarkBySubject(Student.SCIENCE, Double.parseDouble(sampleData[i][3]));
            student.setMarkBySubject(Student.ENGLISH, Double.parseDouble(sampleData[i][4]));
            student.setMarkBySubject(Student.HISTORY, Double.parseDouble(sampleData[i][5]));

            // Calculate totals and percentages
            student.calculateTotalAndPercentage();

            // Add to repository
            addStudent(student);
        }

        System.out.println("[INFO] Sample data loaded successfully. Total students: " + studentCount);
    }

    /**
     * Add a student to the repository
     * @param student - Student object to add
     * @return true if added successfully, false otherwise
     */
    public boolean addStudent(Student student) {
        if (studentCount < MAX_STUDENTS) {
            studentDatabase[studentCount] = student;
            updateMarksDataArray(studentCount, student);
            studentCount++;
            System.out.println("[INFO] Student added successfully. Total students now: " + studentCount);
            return true;
        } else {
            System.out.println("[ERROR] Cannot add student. Repository is full (max: " + MAX_STUDENTS + ")");
            return false;
        }
    }

    /**
     * Update the 2D marks data array when a student is added or updated
     */
    private void updateMarksDataArray(int index, Student student) {
        double[] marks = student.getSubjectMarks();
        for (int j = 0; j < marks.length; j++) {
            marksData[index][j] = marks[j];
        }
        // Last column can store a flag (e.g., 1 for active, 0 for inactive)
        marksData[index][MARKS_COLUMNS - 1] = 1.0;
    }

    /**
     * Get all students in the repository
     * @return Array of Student objects
     */
    public Student[] getAllStudents() {
        System.out.println("[DEBUG] Retrieving all students from repository");
        Student[] result = new Student[studentCount];
        for (int i = 0; i < studentCount; i++) {
            result[i] = studentDatabase[i];
        }
        return result;
    }

    /**
     * Get student by ID
     * @param studentId - ID of the student to retrieve
     * @return Student object if found, null otherwise
     */
    public Student getStudentById(int studentId) {
        System.out.println("[DEBUG] Searching for student with ID: " + studentId);
        for (int i = 0; i < studentCount; i++) {
            if (studentDatabase[i] != null && studentDatabase[i].getStudentId() == studentId) {
                System.out.println("[DEBUG] Student found at index: " + i);
                return studentDatabase[i];
            }
        }
        System.out.println("[DEBUG] Student with ID " + studentId + " not found");
        return null;
    }

    /**
     * Get 2D marks array for analysis
     * Demonstrates 2D array usage for data export
     * @return 2D array of marks data
     */
    public double[][] getMarksDataArray() {
        System.out.println("[DEBUG] Exporting marks data as 2D array");
        double[][] exportData = new double[studentCount][MARKS_COLUMNS];
        for (int i = 0; i < studentCount; i++) {
            for (int j = 0; j < MARKS_COLUMNS; j++) {
                exportData[i][j] = marksData[i][j];
            }
        }
        return exportData;
    }

    /**
     * Get student count
     * @return Number of students in repository
     */
    public int getStudentCount() {
        return studentCount;
    }

    /**
     * Update student marks
     * @param studentId - ID of student to update
     * @param subjectIndex - Index of subject
     * @param marks - New marks value
     * @return true if updated successfully, false otherwise
     */
    public boolean updateStudentMarks(int studentId, int subjectIndex, double marks) {
        Student student = getStudentById(studentId);
        if (student != null) {
            student.setMarkBySubject(subjectIndex, marks);
            student.calculateTotalAndPercentage();

            // Find index in array and update 2D marks array
            for (int i = 0; i < studentCount; i++) {
                if (studentDatabase[i].getStudentId() == studentId) {
                    updateMarksDataArray(i, student);
                    System.out.println("[INFO] Student marks updated successfully");
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Delete student from repository
     * @param studentId - ID of student to delete
     * @return true if deleted successfully, false otherwise
     */
    public boolean deleteStudent(int studentId) {
        System.out.println("[INFO] Attempting to delete student with ID: " + studentId);
        for (int i = 0; i < studentCount; i++) {
            if (studentDatabase[i] != null && studentDatabase[i].getStudentId() == studentId) {
                // Shift remaining elements
                for (int j = i; j < studentCount - 1; j++) {
                    studentDatabase[j] = studentDatabase[j + 1];
                    // Also shift marks data
                    for (int k = 0; k < MARKS_COLUMNS; k++) {
                        marksData[j][k] = marksData[j + 1][k];
                    }
                }
                studentCount--;
                System.out.println("[INFO] Student deleted successfully. Total students now: " + studentCount);
                return true;
            }
        }
        System.out.println("[ERROR] Student with ID " + studentId + " not found for deletion");
        return false;
    }

    /**
     * Check if repository is full
     * @return true if repository is at maximum capacity
     */
    public boolean isFull() {
        return studentCount >= MAX_STUDENTS;
    }

    /**
     * Get available capacity
     * @return Number of students that can still be added
     */
    public int getAvailableCapacity() {
        return MAX_STUDENTS - studentCount;
    }
}

