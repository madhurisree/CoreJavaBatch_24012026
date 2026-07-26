package com.example.collectionsexample;

import java.util.ArrayList;
import java.util.Collection;

public class CollectionExample {
    public static void main(String[] args) {
        Collection<String> collection = new ArrayList<>();
        collection.add("Hello");
        collection.add("World");
        collection.add("Java");
        //collection.add(10.3f); // This will cause a compile-time error because the collection is of type String
        System.out.println(collection);
    }
}
