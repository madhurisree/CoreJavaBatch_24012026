package com.example.constructorex;

public class ConstructorChaining {
    public ConstructorChaining() {
        this(10);
        System.out.println("ConstructorChaining()");
    }
    public ConstructorChaining(int a) {
        this(a,20);
        System.out.println("ConstructorChaining(int a)"+a);
    }

    public ConstructorChaining(int b, int c) {

        System.out.println("ConstructorChaining(int b, int c)"+b+" "+c);

    }

    public static void main(String[] args) {
        ConstructorChaining obj = new ConstructorChaining();
    }
}
