package com.example.arraymethods;

import java.util.Collections;

public class FillEx {
    public static void main(String[] args) {
        int[] arr = new int[5]; //it is called as a container which can hold 5 values
        java.util.Arrays.fill(arr, 10); //we have to fill the element in contailner for  5 places
        for (int i : arr) {
            System.out.print(i + " ");
        }

    }
}
