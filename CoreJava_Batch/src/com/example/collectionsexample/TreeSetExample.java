package com.example.collectionsexample;

import java.util.TreeSet;

public class TreeSetExample {
    public static void main(String[] args) {
            TreeSet<String> treeSet = new TreeSet<>();
            treeSet.add("zello");
            treeSet.add("World");
            treeSet.add("Java");
            //treeSet.add("Hello"); // This will not be added to the set because it is a duplicate
            //treeSet.add(null); // This will throw NullPointerException because TreeSet does not allow null values
            System.out.println(treeSet);

            TreeSet<Integer> treeSet2 = new TreeSet<>();
            treeSet2.add(100);
            treeSet2.add(200);
            treeSet2.add(50);
            System.out.println(treeSet2);
    }
}
