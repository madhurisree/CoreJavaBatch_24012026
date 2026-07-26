package com.example.abstractex.paymentex;

public class CreditCardPayment extends Payment{
    @Override
    void pay(double amount) {
        System.out.println("Payment of $" + amount + " made using Credit Card");

    }

    @Override
    void creditLimit() {
        System.out.println("Checking credit limit for Credit Card");
    }
}
