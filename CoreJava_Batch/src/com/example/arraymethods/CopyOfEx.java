package com.example.arraymethods;

public class CopyOfEx {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] copyArr = java.util.Arrays.copyOf(arr, arr.length);
        System.out.println("Original array: " + java.util.Arrays.toString(arr));
        System.out.println("Copied array: " + java.util.Arrays.toString(copyArr));
    }
}
