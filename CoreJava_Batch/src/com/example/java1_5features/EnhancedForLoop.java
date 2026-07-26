package com.example.java1_5features;

import java.util.Arrays;
import java.util.List;

public class EnhancedForLoop {
    public static void main(String[] args) {
        int arr[] ={10,20,30,40};
        for(int number : arr){
            System.out.println("Number : "+number);

        }

        List<String> names = Arrays.asList("A","B","C");
        for(String name : names){
            System.out.println("Name : "+name);
        }
    }
}
