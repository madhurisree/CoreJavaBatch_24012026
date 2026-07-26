package com.example.arrayex;

public class ScannerInsertArrayElements {

    public static void main(String[] args) {
        //using scanner we have to insert element in single array
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = scanner.nextInt();
        int[] arr = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            arr[i] = scanner.nextInt();
            System.out.println("Element " + (i + 1) + ": " + arr[i]);
        }
    }
}
