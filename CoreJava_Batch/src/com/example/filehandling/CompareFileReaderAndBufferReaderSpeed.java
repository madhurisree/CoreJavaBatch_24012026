package com.example.filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class CompareFileReaderAndBufferReaderSpeed {
    public static void main(String[] args) {
        //just for testing purpose which one is faster
        long startTime = System.nanoTime();
        // Simulate FileReader reading
        try (BufferedReader reader = new BufferedReader(new FileReader("Student.txt"))) {

            for (int i = 0; i < 1000000; i++) {
                int ch;
                while ((ch = reader.read()) != -1) {
                    System.out.print((char) ch);
                }
            }
            long endTime = System.nanoTime();
            long fileReaderTime = endTime - startTime;
            System.out.println("FileReader time: " + fileReaderTime + " nanoseconds");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
