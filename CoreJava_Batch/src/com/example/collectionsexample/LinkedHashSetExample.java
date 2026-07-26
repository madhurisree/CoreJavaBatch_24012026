package com.example.collectionsexample;

import java.util.LinkedHashSet;
import java.util.Set;

public class LinkedHashSetExample {
    public static void main(String[] args) {
          Set set = new LinkedHashSet();
            set.add(null);
            set.add("Hello");
            set.add("World");
            set.add("Java");
            set.add("Hello"); // This will not be added to the set because it is a duplicate
            set.add(null); // This will not be added to the set because it is a duplicate
            System.out.println(set);
    }
}
