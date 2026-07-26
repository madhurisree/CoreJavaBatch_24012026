package com.example.interafceexample.payment;

    public interface IRefundInterface {

       //private methods in interface are not allowed
       private void m1(){
          System.out.println("This is a private method in interface");
        }
    }
