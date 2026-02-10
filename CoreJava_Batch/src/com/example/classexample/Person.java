package com.example.classexample;

public class Person {
    static int id =101; //static variable
    String name = "Sreenu"; //String litteral

    int hands; //non static variable

    public void speak(){ //non static methods
        System.out.println("person is speaking ");
    }

    public static void walk(){ //static method
        System.out.println("person is walking");
    }
    public Person(){ //constructor
        System.out.println("Default constructor");
    }



}
