package com.example.arraymethods;

import java.util.Arrays;


public class ReverseAnnArrayEx {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Original array:" + Arrays.toString(arr));


        reverseArray(arr);
        System.out.println("Reversed array:");
        System.out.println("Original array:" + Arrays.toString(arr));

    }

    private static void reverseArray(int[] arr) {
      for(int i=0; i<arr.length/2;i++){
          int temp = arr[i];
          arr[i] = arr[arr.length-1-i];
          arr[arr.length-1-i] = temp;
          System.out.println("Reversing array:" + arr[arr.length-1-i]);
      }
    }
}
