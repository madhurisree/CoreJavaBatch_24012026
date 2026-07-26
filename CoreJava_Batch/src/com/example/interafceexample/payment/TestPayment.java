package com.example.interafceexample.payment;

public class TestPayment {
    public static void main(String[] args) {
        IpaymentService creditPaymentService = new CreditCardPayment();
        creditPaymentService.pay(100.0); // Calls the implemented method in CreditCardPayment
        ITransactionInterface transactionInterface = new CreditCardPayment();
        transactionInterface.transaction(100.0);
        IpaymentService debitPaymentService = new DebitCardPayment();
        debitPaymentService.pay(100.0);
//        IpaymentService upiPayment =new UPIPayment();
//        upiPayment.pay(100.0);

        PaymentAbstract paymentAbstract = new CreditCardPayment();
        paymentAbstract.pay(100.0);
        paymentAbstract.transaction(100.0);
        paymentAbstract.creditLimit();


    }
}
