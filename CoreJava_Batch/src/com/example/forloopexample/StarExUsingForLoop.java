package com.example.forloopexample;

public class StarExUsingForLoop {
    //I want print like this
    //*******
    //
    //*******
    //
    //*******
    public static void main(String[] args) {
        //I want to print this pattern
        //******
        //
        //*****
        //
        //****
        //
        //***
        //
        //**
        //
        //*
        //we have 7 rows and 7 colums but each row lesss 1 star than previous row from right side
        int n=7;
        for (int i = 0; i < n; i++) { // Outer loop for rows
            for (int j = 0; j < n; j++) { // Inner loop for columns
                if (j < n - i) {
                    System.out.print("*"); // Print star without newline
                } else {
                    System.out.print(" "); // Print space without newline
                }
            }
            System.out.println(); // Move to the next line after printing stars
        }
    }



}
