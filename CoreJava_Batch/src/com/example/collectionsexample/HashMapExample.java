package com.example.collectionsexample;

import java.util.HashMap;

public class HashMapExample {
    public static void main(String[] args) {
           Customer customer1 = new Customer(1, "John");
           Customer customer2 = new Customer(1, "John");
           Customer customer3 = new Customer(2, "John");

              System.out.println(customer1.equals(customer2)); // true

        HashMap<Integer, Employee> map1 = new HashMap<Integer, Employee>();
//        map1.put(1, new Employee(1, "John"));
//        map1.put(2, new Employee(2, "Doe"));
//        map1.put(3, new Employee(3, "Smith"));

        // using for each loop to iterate the map
        for (Integer key : map1.keySet()) {
            System.out.println("Key: " + key + ", Value: " + map1.get(key));
        }
    }
}
