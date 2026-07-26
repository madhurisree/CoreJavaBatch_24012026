package com.example.arraymethods;

import java.util.Arrays;

public class BinarysearchEx {
    public static void main(String[] args) {
        int[] numbesr={1,2,3,4,5,6,7,8,9};
        int index = Arrays.binarySearch(numbesr,5);
        System.out.println("Index of 5 is: "+index);

    }
}
