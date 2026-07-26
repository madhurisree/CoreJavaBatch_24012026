package com.example.filehandling.StudentFileSystemEx;


import java.util.Scanner;

public class StudentFileSystem {
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Student File System");
        while (true) {
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    System.out.println("Exiting Student File System. Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }
    private static void addStudent(Scanner scanner) {
        System.out.print("Enter student Id: ");
        int id = scanner.nextInt();
        System.out.print("Enter student name: ");
        String name = scanner.next();
        System.out.print("Enter student age: ");
        int age = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        Student student = new Student(id,name, age);
        StudentFileHandler.writeStudentToFile(student, FILE_NAME);
        System.out.println("Student added successfully!");
    }

    private static void viewStudents() {
        System.out.println("List of Students:");
        StudentFileHandler.readStudentsFromFile(FILE_NAME);
    }
}
