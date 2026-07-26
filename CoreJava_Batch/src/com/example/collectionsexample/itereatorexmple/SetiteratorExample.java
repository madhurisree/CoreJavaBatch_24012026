package com.example.collectionsexample.itereatorexmple;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class SetiteratorExample {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<Integer>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);

        Iterator<Integer> iterator = set.iterator();
        while (iterator.hasNext()) {
            Integer number = iterator.next();
            System.out.println(number);
        }
    }
}
