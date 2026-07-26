package com.example.collectionsexample;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class CollectionsExample {

    public static void main(String[] args) {
        List<String> collection = new ArrayList<>();
        collection.add("Hello");
        collection.add("World");
        collection.add("Java");
        //collection.add(10.3f); // This will cause a compile-time error because the collection is of type String
        Collections.sort(collection);
        System.out.println(collection);
        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(3);
        list.add(2);
        Collections.sort(list);
        System.out.println(list);

    }
}
