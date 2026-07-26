package com.example.hasArelationship.paymentSystem2.paymentSystem;

public class Main {
    public static void main(String[] args) {
//        Payment payment = new Payment();
//        payment.setAmount(100.0);
//        payment.setPaymentMethod("Credit Card");
//
//        Order order = new Order();
//        order.setOrderId(1);
//        order.setPayment(payment);
//
//        System.out.println("Order ID: " + order.getOrderId());
//        System.out.println("Payment Amount: " + order.getPayment().getAmount());
//        System.out.println("Payment Method: " + order.getPayment().getPaymentMethod());
        CardDetails creditCardDetails = new CardDetails("6789564321234567", "John Doe", "12/25");

        CardDetails debitCardDetails = new CardDetails("6789564321234567", "John Doe", "12/25");
        PaymentStrategy paymentStrategy = new CreditCardPayment(creditCardDetails);
        PaymentStrategy paymentStrategy2 = new DebitCardPayment(debitCardDetails);
        PaymentService paymentServiceOfCreditCard = new PaymentService(paymentStrategy);
        paymentServiceOfCreditCard.processPayment(150.0);
        PaymentService paymentServiceOfDebitCard = new PaymentService(paymentStrategy2);
        paymentServiceOfDebitCard.processPayment(200.0);
    }
}
