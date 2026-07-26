package com.example.collectionsexample;

import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;

public class HashmapConcurrentModificationExcSceEx {
    public static void main(String[] args) {
//            HashMap<Integer, String> map = new HashMap<>();
//            map.put(1, "Hello");
//            map.put(2, "World");
//            map.put(3, "Java");

        ConcurrentHashMap<Integer, String> map = new ConcurrentHashMap<>();
        map.put(1, "Hello");
        map.put(2, "World");
        map.put(3, "Java");

            for (Integer key : map.keySet()) {
                System.out.println(key + ": " + map.get(key));
                // This will cause ConcurrentModificationException
                map.put(4, "New Value");
            }
    }
}
