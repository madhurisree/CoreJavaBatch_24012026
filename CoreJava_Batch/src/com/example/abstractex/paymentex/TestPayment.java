package com.example.abstractex.paymentex;

public class TestPayment {
    public static void main(String[] args) {
        Payment creditCard = new CreditCardPayment();
        creditCard.pay(100.0); // Calls the implemented method in CreditCardPayment
        creditCard.creditLimit();

        Payment debitCard = new DebitCardPayment();
        debitCard.pay(200.0); // Calls the implemented method in DebitCardPayment
        debitCard.creditLimit();

        Payment upipayment = new UPIpayment();
        upipayment.pay(300.0);
        upipayment.creditLimit();

    }
}
