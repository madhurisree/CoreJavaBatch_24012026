package com.example.arrayex;

public class ArrayExample {
    public static void main(String[] args) {
        //write array code here
        int[] arr = new int[10];
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        arr[3] = 4;
        System.out.println(java.util.Arrays.toString(arr));
        arr[1] = 5;
        System.out.println(java.util.Arrays.toString(arr));

    }
}
