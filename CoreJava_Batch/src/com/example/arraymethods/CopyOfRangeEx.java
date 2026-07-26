package com.example.arraymethods;

public class CopyOfRangeEx {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] copyArr = java.util.Arrays.copyOfRange(arr, 1, 4);
        System.out.println(java.util.Arrays.toString(copyArr));
    }
}
