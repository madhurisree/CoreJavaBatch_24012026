package com.example.java8features;

public class Test {
    public static void main(String[] args) {
        Greeting g = new Greeting() {
            @Override
            public void sayHello() {
                System.out.println("Hello ....");
            }
        };
        g.sayHello();

    }
}
