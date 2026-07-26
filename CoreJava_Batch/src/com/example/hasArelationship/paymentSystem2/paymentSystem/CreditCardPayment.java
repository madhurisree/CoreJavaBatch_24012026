package com.example.hasArelationship.paymentSystem2.paymentSystem;

public class CreditCardPayment extends PaymentStrategy {


    public CreditCardPayment(CardDetails cardDetails) {
        super(cardDetails);
    }

    @Override
    public void pay(double amount) {
        System.out.println("###################################################");
        System.out.println("Processing credit card payment of $" + amount);
        System.out.println("Card Number: " + cardDetails.getCardNumber());
        System.out.println("Card Holder Name: " + cardDetails.getCardHolderName());
        System.out.println("Expiry Date: " + cardDetails.getExpiryDate());
        // Here you would add logic to process the payment through a payment gateway
    }
}
