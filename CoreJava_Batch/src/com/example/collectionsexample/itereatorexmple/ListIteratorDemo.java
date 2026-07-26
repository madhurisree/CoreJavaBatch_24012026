package com.example.collectionsexample.itereatorexmple;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {
        public static void main(String[] args) {
            List<String> fruits = new ArrayList<>();
            fruits.add("Apple");
            fruits.add("Banana");
            fruits.add("Cherry");

            System.out.println("Fruits: " + fruits);
            ListIterator<String> listIterator = fruits.listIterator();
            while(listIterator.hasNext()){ // hasNext() checks if there is a next element in the list
                String fruit = listIterator.next(); // next() returns the next element in the list and moves the cursor forward
                if(fruit.equals("Apple")){
                    listIterator.set("Guva");
                    listIterator.add("water apple");
                }
                System.out.println("Fruit: " + fruit); //it is a forward direction to travers the elements by using ListIterator

            }

            System.out.println("Backward Direction");

            //backword iteration
            while(listIterator.hasPrevious()){ // hasNext() checks if there is a next element in the list
                String fruit = listIterator.previous(); // next() returns the next element in the list and moves the cursor forward
                System.out.println("Fruit: " + fruit); //it is a forward direction to travers the elements by using ListIterator

            }
        }
}
