package com.example.java8features.streams.interfaces;

public interface Payment {
    void pay(double amount); //abstract method

    default void paymentStatus() { //default method
        System.out.println("Payment is successful");
    }
    static boolean  validateAmount(double amount) { //static method
        System.out.println("Validating amount");
        return amount>0;
    }
}
