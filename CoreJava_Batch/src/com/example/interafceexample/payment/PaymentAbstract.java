package com.example.interafceexample.payment;

public abstract class PaymentAbstract implements IpaymentService,ITransactionInterface{

    int i; //it will allow instance varaiable
    @Override
    public void pay(double amount) {
        System.out.println("Processing payment of $" + amount);
    }

    @Override
    public void transaction(double amount) {
        System.out.println("Generating payment receipt...");
    }

     abstract void creditLimit();
}
