package com.example.java8features.streams.interfaces;

public class D implements A,B,C {
    @Override
    public void show() {
        //solution to the diamond problem is to provide our own implementation of the method in the class which implements the interfaces
        System.out.println("Our own implementation of show method");
        //solution call a specific interface default method
        A.super.show();
        B.super.show();
        C.super.show();


    }
    //java forces the programmer to implement the method of all the interfaces if they have same method signature

    public static void main(String[] args) {
        D d = new D();
        d.show();
    }

}
