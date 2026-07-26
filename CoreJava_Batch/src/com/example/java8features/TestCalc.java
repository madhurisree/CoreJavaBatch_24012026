package com.example.java8features;

interface Caluculator {
    int multiply(int a, int b);
}

public class TestCalc{
    public static void main(String[] args) {
        Caluculator caluculator = (a,b)-> {
            System.out.println("Multiplication started ");

            int result = a* b;
            return result;
        };
        System.out.println(caluculator.multiply(10, 20));
    }
}