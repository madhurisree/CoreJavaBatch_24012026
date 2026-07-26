package com.example.operators;

public class TernaryOperatorDemo {
    public static void main(String[] args) {
        int age = 17;
        String access = (age >= 18) ? "Full access granted" : "Access denied: minor";
        System.out.println(access);

        double orderTotal = 950.0;
        double discount = (orderTotal >= 1000) ? orderTotal * 0.1 : 0;
        System.out.println("Discount applied: " + discount);
    }
}
