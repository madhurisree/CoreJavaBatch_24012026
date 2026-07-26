package com.example.arrayex;

public class RetriveElementsFromArray {
    public static void main(String[] args) {
        //retrive element from array
        int[] arr = {1,2,3,4,5};
        System.out.println(arr[0]);
        System.out.println(arr[1]);
        System.out.println(arr[2]);
        System.out.println(arr[3]);
        System.out.println(arr[4]);
        //retrive element from array using loop
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        //retrive element from array using for each loop
        System.out.println();
        for(int element : arr) {
            System.out.print(element + " ");
        }

        // array can suuport boolean, char, byte, short, long, float, double and object
         boolean[] boolArr = {true, false, true};
            char[] charArr = {'a', 'b', 'c'};
            byte[] byteArr = {1, 2, 3};
            short[] shortArr = {10, 20, 30};
            long[] longArr = {100L, 200L, 300L};
            float[] floatArr = {1.5f, 2.5f, 3.5f};
            double[] doubleArr = {1.5, 2.5, 3.5};
            String[] stringArr = {"Hello", "World"};
             System.out.println();
            for(boolean element : boolArr) {
                System.out.print(element + " ");
            }
    }
}
