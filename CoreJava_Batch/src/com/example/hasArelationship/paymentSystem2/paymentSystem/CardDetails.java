package com.example.hasArelationship.paymentSystem2.paymentSystem;

public class CardDetails {

    private String cardNumber;
    private String cardHolderName;
    private String expiryDate;

    public CardDetails(String cardNumber, String cardHolderName, String expiryDate) {
        this.cardNumber = cardNumber;
        this.cardHolderName = cardHolderName;
        this.expiryDate = expiryDate;
    }
    //getter methods

    public String getCardNumber() {
        return cardNumber;
    }

    public String getCardHolderName() {
        return cardHolderName;
    }

    public String getExpiryDate() {
        return expiryDate;
    }
}
