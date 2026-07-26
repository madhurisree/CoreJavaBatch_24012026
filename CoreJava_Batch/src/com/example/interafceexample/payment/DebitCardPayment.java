package com.example.interafceexample.payment;

public class DebitCardPayment extends PaymentAbstract implements IpaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Processing debit card payment of $" + amount);
    }

    @Override
    void creditLimit() {
        System.out.println("Checking debit card credit limit...");
    }
}
