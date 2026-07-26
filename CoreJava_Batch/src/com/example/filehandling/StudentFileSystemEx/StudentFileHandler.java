package com.example.filehandling.StudentFileSystemEx;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StudentFileHandler {
    public static void writeStudentToFile(Student student, String fileName) {
        try(FileWriter writer = new FileWriter(fileName, true)) {
            writer.write(student.toString() + System.lineSeparator());
            System.out.println("Student information written to file successfully." +student.toString());
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }

    public static void readStudentsFromFile(String fileName) {
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("An error occurred while reading from the file: " + e.getMessage());
        }
    }

}
