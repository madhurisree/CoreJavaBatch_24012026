package com.example.exceptionex;

public class FinallyBlockEx {
    public static void main(String[] args) {
        try {
           // int result = 10 / 0; // This will throw ArithmeticException
            //System.out.println("Result: " + result);
            System.out.println("Thee is no exception in this block, but the finally block will still execute.");
        } catch (ArithmeticException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        } finally {
            System.exit(0);
            System.out.println("This block will always execute, regardless of exceptions.");
        }
    }
}
