package com.example.accessspecifiers.P;

public class B {
    public static void main(String[] args) {
        A a = new A(); //created an object for class A
        //System.out.println(a.i); //here compile time error because private access specifiers
        System.out.println(a.j);
        System.out.println(a.k);
        System.out.println(a.l);
    }
}
