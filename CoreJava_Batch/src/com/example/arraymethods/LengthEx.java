package com.example.arraymethods;

public class LengthEx {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        System.out.println("Length of the array: " + arr.length);

        int[] emptyArr = {};
        System.out.println("Length of the empty array: " + emptyArr.length);

        int[] singleElementArr = new int[5];

        for(int i = 0; i <= arr.length-1; i++){
            System.out.println("Element at index " + i + ": " + arr[i]);
        }
        for(int num: arr){
            System.out.println("Element: " + num);
        }
    }
}
