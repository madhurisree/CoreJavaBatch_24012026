package com.example.collectionsexample;

import java.util.HashSet;
import java.util.Set;

public class SetExample {
    public static void main(String[] args) {
        Set set = new HashSet();
            set.add("Hello");
            set.add("World");
            set.add("Java");
            set.add("Hello"); // This will not be added to the set because it is a duplicate
            set.add(null);
            set.add(null);
            System.out.println(set);
    }
}
