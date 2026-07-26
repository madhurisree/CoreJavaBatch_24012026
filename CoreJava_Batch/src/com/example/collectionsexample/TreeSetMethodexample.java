package com.example.collectionsexample;

import java.util.TreeSet;

public class TreeSetMethodexample {
    public static void main(String[] args) {
        TreeSet<String> set = new TreeSet<>();
        set.add("Hello");
        set.add("World");
        set.add("Java");
        System.out.println("Intial TreeSet: " + set);
        System.out.println("First element: " + set.first());
        System.out.println("Last element: " + set.last());
        System.out.println("HeadSet: " + set.headSet("World"));
        System.out.println("TailSet: " + set.tailSet("World"));

        TreeSet<Integer> set1 = new TreeSet<>();
        set1.add(1);
        set1.add(10);
        set1.add(20);
        set1.add(30);
        System.out.println("Intial TreeSet: " + set1);
        System.out.println("First element: " + set1.first());
        System.out.println("Last element: " + set1.last());
        System.out.println("HeadSet: " + set1.headSet(20)); // This will return a view of the portion of this set whose elements are strictly less than 20
        System.out.println("TailSet: " + set1.tailSet(20)); // This will return a view of the portion of this set whose elements are greater than or equal to 20

        //I want descending ode
        System.out.println("Descending Set: " + set.descendingSet());
        System.out.println("Descending Set: " + set1.descendingSet());

    }
}
