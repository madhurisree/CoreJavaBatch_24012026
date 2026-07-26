package com.example.java8features.streams.interfaces;

import com.example.java8features.Calculator;

public class Test implements caluculator {
    static void message() {
        System.out.println("This is a static calculator method in the interface");
    }
    public static void main(String[] args) {
        caluculator.message();
        Test.message();

    }

}
