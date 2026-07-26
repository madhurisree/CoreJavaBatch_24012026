package com.example.java8features.streams.interfaces;

public class UPIPayment implements Payment {

    public static final String UPI_ID = "user@upi";

    public static final double INITIAL_AMOUNT = 2000.0;

    @Override
    public void pay(double amount) {
        System.out.println("Paying " + amount + " using UPI with ID: " + UPI_ID);
    }

    public static void main(String[] args) {
        UPIPayment upiPayment = new UPIPayment();
        boolean isFalg = Payment.validateAmount(INITIAL_AMOUNT);
        if(isFalg){
            System.out.println("Amount is valid");
            upiPayment.pay(100.0);
            upiPayment.paymentStatus();
        }else{
            System.out.println("Amount is invalid");
        }

    }
}
