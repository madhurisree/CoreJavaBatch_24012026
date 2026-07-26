package com.example.constructorex;

public class ZeroParametrizedConstructorEx {

    static {
        System.out.println("This is a static block");
    }

    ZeroParametrizedConstructorEx() {
        System.out.println("This is a zero parameterized constructor");
    }

    public static void main(String[] args) {
        ZeroParametrizedConstructorEx obj = new ZeroParametrizedConstructorEx();

    }
}
