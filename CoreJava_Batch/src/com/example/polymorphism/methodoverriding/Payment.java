package com.example.polymorphism.methodoverriding;

public  class Payment {
    void pay(double amount) {
        System.out.println("Processing payment of $" + amount);
    }

     void pay(){
         System.out.println("Processing payment with default amount");
    }
}
