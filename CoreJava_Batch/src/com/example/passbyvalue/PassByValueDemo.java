package com.example.passbyvalue;

public class PassByValueDemo {

    public static void main(String[] args) {
        int a =20;
        System.out.println(a);
        int b;
        b =a;
        System.out.println(b);
        b=30;
        System.out.println(b);
        System.out.println(a);
    }
}
