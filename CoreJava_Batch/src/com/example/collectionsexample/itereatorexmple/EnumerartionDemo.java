package com.example.collectionsexample.itereatorexmple;

import java.util.Enumeration;
import java.util.Vector;

public class EnumerartionDemo {
    public static void main(String[] args) {
        Vector<String> vector = new Vector<>();
        vector.add("Hello");
        vector.add("World");
        vector.add("Java");

        Enumeration<String> enumeration = vector.elements();
        while (enumeration.hasMoreElements()) {
            System.out.println(enumeration.nextElement());
        }
    }
}
