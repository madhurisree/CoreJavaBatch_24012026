package com.example.interafceexample.payment;

public class CreditCardPayment extends PaymentAbstract implements IpaymentService,ITransactionInterface  {

    @Override
    public void pay(double amount) {
        System.out.println("Payment of $" + amount + " made using Credit Card");
    }

    @Override
    public void transaction(double amount) {
        System.out.println("Processing credit card transaction of $" + amount);

    }

    @Override
    void creditLimit() {
        System.out.println("Checking credit limit for Credit Card");
    }
}
