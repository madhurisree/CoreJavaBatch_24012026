package com.example.hasArelationship.paymentSystem;

public class DebitCardPayment implements PaymentStrategy {
    CardDetails cardDetails;

    public DebitCardPayment(CardDetails cardDetails) {
        this.cardDetails = cardDetails;

    }

    @Override
    public void pay(double amount) {
        System.out.println("####################################################");
        System.out.println("Processing debit card payment of $" + amount);
        System.out.println("Card Number: " + cardDetails.getCardNumber());
        System.out.println("Card Holder Name: " + cardDetails.getCardHolderName());
        System.out.println("Expiry Date: " + cardDetails.getExpiryDate());
        // Here you would add logic to process the payment through a payment gateway
    }
}
