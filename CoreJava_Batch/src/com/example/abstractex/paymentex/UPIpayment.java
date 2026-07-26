package com.example.abstractex.paymentex;

public class UPIpayment extends Payment {
    @Override
    void pay(double paymentAmount) {
        System.out.println("Processing UPI payment of $" + paymentAmount);
    }

    @Override
    void creditLimit() {
        System.out.println("UPI payments do not have a credit limit");
    }
}
