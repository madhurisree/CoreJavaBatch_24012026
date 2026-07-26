package com.example.java8features.streams.interfaces;

public class CreditCardPayment implements Payment {
    public static final String CREDIT_CARD_NUMBER = "1234-5678-9012-3456";

    public static final double INITIAL_AMOUNT = -100.0;

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using UPI with ID: " + CREDIT_CARD_NUMBER);
    }

    public static void main(String[] args) {
        CreditCardPayment creditCardPayment = new CreditCardPayment();
        boolean isFalg = Payment.validateAmount(INITIAL_AMOUNT);
        if(isFalg){
            System.out.println("Amount is valid");
            creditCardPayment.pay(100.0);
            creditCardPayment.paymentStatus();
        }else{
            System.out.println("Amount is invalid");
        }

    }
}
