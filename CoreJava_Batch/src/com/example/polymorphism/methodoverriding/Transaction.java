package com.example.polymorphism.methodoverriding;

public class Transaction {

    public static void main(String[] args) {
        Payment creditCard = new CreditCard();
        creditCard.pay(100.0); // Calls the overridden method in CreditCard
        creditCard.pay();

        Payment upi = new UPI();
        upi.pay(200.0); // Calls the overridden method in UPI
        upi.pay();
    }
}
