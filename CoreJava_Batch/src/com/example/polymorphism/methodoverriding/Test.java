package com.example.polymorphism.methodoverriding;

public class Test {

    public static void main(String[] args) {
        A a1= new B();
        a1.m1();
        a1.m2();
        a1.m3();

        System.out.println(a1.i); //instance variable of class A
        
        B b=new B();
        System.out.println(b.i);

        System.out.println(A.j);

        System.out.println(B.j);
        
    }
}
