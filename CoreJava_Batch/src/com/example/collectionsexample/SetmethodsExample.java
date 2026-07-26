package com.example.collectionsexample;

import java.util.HashSet;
import java.util.Set;

public class SetmethodsExample {
    public static void main(String[] args) {
        Set set = new HashSet();
        set.add("Hello");
        set.add("World");
        set.add("Java");
        System.out.println("Initial set: " + set);
        //remove method
        set.remove("World");
        System.out.println("After removing 'World': " + set);

        //contains method
        boolean containsJava = set.contains("Java");
        System.out.println("Does the set contain 'Java'? " + containsJava);

        //size method
        int size = set.size();
        System.out.println("Size of the set: " + size);

        //isempty method
        boolean isEmpty = set.isEmpty();
        System.out.println("Is the set empty? " + isEmpty);

        //clear method
        set.clear();
        System.out.println("After clearing the set: " + set);

        //iterator method
        set.add("Hello");
        set.add("World");
        set.add("Java");
        System.out.println("Set before iteration: " + set);
        System.out.println("Iterating through the set:");
        for (Object element : set) {
            System.out.println(element);
        }
        set.clear();
        //forEach method
        System.out.println("Using forEach method:");
        set.add(10);
        set.add(20);
        set.add(30);
        for(Object element : set) {
            System.out.println(element);
        }

    }
}
