package com.example.exceptionex;

public class AfterJav7MultipleCatchBlockEx {
    public static void main(String[] args) {
        try {
            int[] arr = new int[5];
            arr[10] = 50; // This will throw ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException | NullPointerException  e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }
}
