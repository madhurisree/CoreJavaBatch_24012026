package com.example.innerclasses;

public class StaticOuter {
    static String name = "Varshini Learning Platform";

    static class InnerClass {
        void displayMessage() {
            System.out.println("Company name: "+name);
        }
    }
}
