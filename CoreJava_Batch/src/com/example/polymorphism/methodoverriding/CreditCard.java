package com.example.polymorphism.methodoverriding;

public class CreditCard extends Payment {
    void pay() {
        System.out.println("Payment made using Credit Card");
    }
    void pay(double amount) {
        System.out.println("Payment of $" + amount + " made using Credit Card");
    }
}
