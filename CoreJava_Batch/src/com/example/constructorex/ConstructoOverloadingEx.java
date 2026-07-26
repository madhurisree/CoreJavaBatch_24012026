package com.example.constructorex;

public class ConstructoOverloadingEx {
    public ConstructoOverloadingEx() {
        System.out.println("Default constructor called");
    }
    public ConstructoOverloadingEx(String name) {
        System.out.println("Constructor with String parameter called: " + name);
    }
    public ConstructoOverloadingEx(String collegeName, String city) {
        System.out.println("Constructor with two String parameters called: " + collegeName + ", "
                + city);
    }
    public static void main(String[] args) {

    }
}
