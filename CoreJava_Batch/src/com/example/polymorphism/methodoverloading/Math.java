package com.example.polymorphism.methodoverloading;

public class Math {

    public int add(int a, int b) {
        return a + b;
    }

    public double add(double a, double b) {
        return a + b;
    }

    public int add(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {
        Math math = new Math(); //math class object created

        System.out.println("Sum of 2 integers: " + math.add(5, 10)); // Calls add(int, int)
        System.out.println("Sum of 2 doubles: " + math.add(5.5, 10.5)); // Calls add(double, double)
        System.out.println("Sum of 3 integers: " + math.add(5, 10, 15)); // Calls add(int, int, int)

    }
}
