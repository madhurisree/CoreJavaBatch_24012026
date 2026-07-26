package com.example.jafeaturesva1_7_;

public class MultipleCatchdemo {
    public static void main(String[] args) {
        try{
            int[] arr= new int[10];
            arr[11]= 1;

        }catch (ArrayIndexOutOfBoundsException | ArithmeticException e){
            System.out.println(e);

        }
    }
}
