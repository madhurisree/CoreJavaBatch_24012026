package com.example.finalkeywordex;

public class FinalEx {
    public static void main(String[] args) {
        final int a = 10;
        System.out.println("Value of a: " + a);
        // Uncommenting the below line will cause a compilation error
         //a = 20; // Error: cannot assign a value to final variable a
    }
}
