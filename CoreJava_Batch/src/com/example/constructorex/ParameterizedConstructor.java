package com.example.constructorex;

public class ParameterizedConstructor {
    int id;
    String name;
    ParameterizedConstructor(int id, String name) {
        this.id = id;
        this.name=name;
    }

    public static void main(String[] args) {
        ParameterizedConstructor obj = new ParameterizedConstructor(1, "John");
        System.out.println("ID: " + obj.id);
        System.out.println("Name: " + obj.name);
    }
}
