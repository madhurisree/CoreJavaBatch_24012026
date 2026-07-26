package com.example.abstractex.paymentex;

public class DebitCardPayment extends  Payment {
    @Override
    void pay(double paymentAmount) {
        System.out.println("Processing debit card payment of $" + paymentAmount);
    }

    @Override
    void creditLimit() {
        System.out.println("Checking debit card credit limit...");
    }
}
