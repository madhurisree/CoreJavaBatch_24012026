package com.example.forloopexample;

public class StarUsingFor {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) { // Outer loop for rows
            for (int j = 1; j <= 10; j++) { // Inner loop for columns
                System.out.print("*"); // Print star without newline
            }
            System.out.println(); // Move to the next line after printing stars
        }
    }

}
