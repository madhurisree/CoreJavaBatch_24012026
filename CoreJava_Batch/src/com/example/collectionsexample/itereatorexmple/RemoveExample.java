package com.example.collectionsexample.itereatorexmple;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RemoveExample {
    public static void main(String[] args) {
        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");
        fruits.add("Elderberry");
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            String fruit = iterator.next();
            if (fruit.equals("Cherry")) {
                iterator.remove(); // This will remove "Cherry" from the list
            }
        }
        System.out.println(fruits); // Output will be [Apple, Banana, Date, Elder
    }
}
