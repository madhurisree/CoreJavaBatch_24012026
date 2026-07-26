package com.example.filehandling;

import java.io.BufferedWriter;
import java.io.FileWriter;

public class BufferWritter {
    public static void main(String[] args) {
            String data = "This is some sample data to write to the file.";
            try (BufferedWriter writer = new BufferedWriter(new FileWriter("output.txt"))) {
                writer.write(data);
                writer.newLine();
                System.out.println("Data has been written to output.txt");
            } catch (java.io.IOException e) {
                System.out.println("An error occurred while writing to the file: " + e.getMessage());
            }
    }
}
