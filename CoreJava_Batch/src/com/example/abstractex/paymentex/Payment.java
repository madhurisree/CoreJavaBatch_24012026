package com.example.abstractex.paymentex;

public  abstract class Payment {
    abstract void pay(double paymentAmount);
    void printRecipt() {
        System.out.println("Payment receipt generated.");
    }
    abstract void creditLimit();
}
