package com.example.collectionsexample.itereatorexmple;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ListiteratorExample {

    public static void main(String[] args) {

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");

        System.out.println("Fruits: " + fruits);
        Iterator<String> iterator = fruits.iterator();
        while(iterator.hasNext()){
            String fruit = iterator.next();
            System.out.println("Fruit: " + fruit);
        }


    }
}
