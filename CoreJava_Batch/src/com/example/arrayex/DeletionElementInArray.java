package com.example.arrayex;

public class DeletionElementInArray {
    public static void main(String[] args) {
        //delete element in array
        int[] arr = {1,2,3,4,5};
        int elementToDelete = 3;
        System.out.println(arr[2]);
        for(int i = 0; i < arr.length; i++){
            if(arr[i] == elementToDelete){
                continue;
            }
            System.out.print(arr[i] + " ");
        }
    }
}
