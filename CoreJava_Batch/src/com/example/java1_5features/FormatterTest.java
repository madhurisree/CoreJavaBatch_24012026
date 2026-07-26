package com.example.java1_5features;

import java.util.Formatter;

public class FormatterTest {

    public static void main(String[] args) {

        // Example 1: String formatting with printf-style
        String name = "Sreeni";
        int age = 25;
        double salary = 50000.50;
        System.out.printf("Name: %s, Age: %d, Salary: %.2f%n", name, age, salary);

        // Example 2: Using Formatter class
        Formatter formatter = new Formatter();
        formatter.format("Welcome %s!%n", name);
        System.out.println(formatter);

        // Example 3: Integer formatting with padding
        int number = 42;
        System.out.printf("Padded: %5d%n", number);
        System.out.printf("Left-aligned: %-5d%n", number);

        // Example 4: Floating-point precision
        double pi = 3.14159265;
        System.out.printf("Pi value: %.2f%n", pi);
        System.out.printf("Pi value: %.4f%n", pi);

        // Example 5: Percentage and special characters
        int percentage = 85;
        System.out.printf("Score: %d%%%n", percentage);

        // Example 6: Hex and Octal formatting
        int value = 255;
        System.out.printf("Decimal: %d, Hex: %x, Octal: %o%n", value, value, value);

        // Example 7: Boolean formatting
        boolean isActive = true;
        System.out.printf("Status: %b%n", isActive);
    }
}
