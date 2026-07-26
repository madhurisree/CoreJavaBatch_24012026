package com.example.abstractex.paymentex;



public class PaymentService {
    public void pay(String type) {
//        Payment payment;
//        switch (type.toLowerCase()) {
//            case "creditcard":
//                payment = new CreditCardPayment();
//                break;
//            case "paypal":
//                payment = new DebitCardPayment();
//                break;
//            case "upi":
//                payment = new UPIpayment();
//                break;
//            default:
//                throw new IllegalArgumentException("Invalid payment type: " + type);
//        }
//        payment.pay(amount);

        if(type.equals("CreditCard")){
            Payment payment = new CreditCardPayment();
            payment.pay(100.0);
        } else if(type.equals("PayPal")){
            Payment payment = new CreditCardPayment();
            payment.pay(200.0);
        } else if(type.equals("UPI")){
            Payment payment = new UPIpayment();
            payment.pay(300.0);
        } else {
            throw new IllegalArgumentException("Invalid payment type: " + type);
        }


    }

}
