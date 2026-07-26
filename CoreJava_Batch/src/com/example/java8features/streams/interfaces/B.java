package com.example.java8features.streams.interfaces;

public interface B {
    default void show() {
        System.out.println("Default method in interface B");
    }
}
