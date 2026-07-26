package com.example.polymorphism.methodoverriding;

public class B extends A {
    int i=32;
    static int j=30;

    void m1(){
        super.m1();
        System.out.println("m1 method of class B");
    }

    void m2(){
        System.out.println("m2 method of class B");
    }

    static void m3(){
        System.out.println("m3 static method of class B");
    }

}
