package com.example.polymorphism.methodoverriding;

public class UPI extends Payment {
    @Override
    void pay() {
        System.out.println("Payment made using UPI");
    }
    void pay(double amount) {
        System.out.println("Payment of $" + amount + " made using UPI");
    }
}
