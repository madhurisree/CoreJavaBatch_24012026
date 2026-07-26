package com.example.java8features.streams.interfaces;

public interface C {
    default void show() {
        System.out.println("Default method in interface C");
    }
}
