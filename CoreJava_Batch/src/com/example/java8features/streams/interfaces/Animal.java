package com.example.java8features.streams.interfaces;

public interface Animal {
    void eat();
    default void makeSound(){
        System.out.println("Animal is making sound");
    }

    default void sleep() {
        System.out.println("Animal is sleeping");
    }
}
