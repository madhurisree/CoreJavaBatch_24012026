package com.example.java8features.streams.interfaces;

public interface A {
    default void show() {
        System.out.println("Default method in interface A");
    }
}
