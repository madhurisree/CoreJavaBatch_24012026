package com.example.collectionsexample;

import java.util.ArrayList;
import java.util.List;

public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList list = new ArrayList();

        list.add("Laptop");
        list.add("Tablet");
        list.add("Smartphone");
        list.add(10.3f); // This will compile but is not type-safe
        System.out.println(list.size());
        list.ensureCapacity(10);
        list.trimToSize();
        list.set(0, "Lorry");
        list.remove(0);

        System.out.println( list.get(1)); // This will cause a compile-time error because the List interface does not have a capacity() method
        System.out.println(list);
    }
}
