package com.example.filehandling;

import java.io.FileWriter;
import java.io.IOException;

public class FileWritterEx {
    public static void main(String[] args) {
        try(FileWriter writer = new FileWriter("Student.txt",true)) {
            writer.write("Hello, this is a test file.");
            writer.write("Hello, My name is Supriya.");
            System.out.println("File written successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file: " + e.getMessage());
        }
    }
}
