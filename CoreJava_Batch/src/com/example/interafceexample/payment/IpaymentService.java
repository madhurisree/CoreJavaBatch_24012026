package com.example.interafceexample.payment;

public interface IpaymentService extends ITransactionInterface, IRefundInterface {
    void pay(double amount);
}
