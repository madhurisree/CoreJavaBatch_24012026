package com.example.collectionsexample;

public class LinkedhashMapExample {
    public static void main(String[] args) {
        java.util.LinkedHashMap<Integer, String> linkedHashMap = new java.util.LinkedHashMap<>();
        linkedHashMap.put(1, "Hello");
        linkedHashMap.put(2, "World");
        linkedHashMap.put(3, "Java");
        System.out.println(linkedHashMap);

        java.util.HashMap<Integer, String> hashMapashMap = new java.util.HashMap<>();
        hashMapashMap.put(1, "Hello");
        hashMapashMap.put(2, "World");
        hashMapashMap.put(3, "Java");
        System.out.println(hashMapashMap);
    }
}
