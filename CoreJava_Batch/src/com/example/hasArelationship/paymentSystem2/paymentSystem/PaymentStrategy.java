package com.example.hasArelationship.paymentSystem2.paymentSystem;

public class PaymentStrategy {

    CardDetails cardDetails;

    public PaymentStrategy(CardDetails cardDetails) {
        this.cardDetails = cardDetails;

    }

    void pay(double amount){
            System.out.println("Processing payment of $" + amount);
    };
}
