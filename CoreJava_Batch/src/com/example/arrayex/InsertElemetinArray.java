package com.example.arrayex;

public class InsertElemetinArray {
    public static void main(String[] args) {
        //insert element in array
        int[] arr = {1,2,3,4,5};
        int elementToInsert = 10;
        int positionToInsert = 2; // Insert at index 2 (3rd position)
        for(int i = 0; i < arr.length; i++){
            if(i == positionToInsert){
                System.out.print(elementToInsert + " ");
            }
            System.out.print(arr[i] + " ");
        }
    }
}
