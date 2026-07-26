package com.example.java8features.streams.interfaces;

public class Cow implements Animal {

    @Override
    public void eat() {
        System.out.println("Cow is eating grass");
    }

    @Override
    public void sleep() {
       // Animal.super.sleep();
        System.out.println("Cow is sleeping in the barn");
    }

    public static void main(String[] args) {
        Cow cow = new Cow();
        cow.eat();
        cow.sleep();
    }
}
