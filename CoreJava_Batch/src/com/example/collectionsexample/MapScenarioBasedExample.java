package com.example.collectionsexample;

import java.util.HashMap;

public class MapScenarioBasedExample {
    public static void main(String[] args) {
        // Create a HashMap to store employee details
     HashMap<Integer, String> employeeMap = new HashMap<>();

        // Adding employee details to the HashMap
        employeeMap.put(1, "John Doe");
        employeeMap.put(2, "Jane Smith");
        employeeMap.put(3, "Emily Davis");
        employeeMap.put(4, "Emily Davis");



        // Retrieve and print employee details using their ID
        System.out.println("Employee with ID 1: " + employeeMap.get(1));
        System.out.println("Employee with ID 2: " + employeeMap.get(2));
        System.out.println("Employee with ID 3: " + employeeMap.get(3));
        System.out.println("Employee with ID 4: " + employeeMap.get(4));

        // Check if a specific key exists in the HashMap
        int searchId = 2;
        if (employeeMap.containsKey(searchId)) {
            System.out.println("Employee with ID " + searchId + " exists: " + employeeMap.get(searchId));
        } else {
            System.out.println("Employee with ID " + searchId + " does not exist.");
        }

        // Remove an employee from the HashMap
        employeeMap.remove(3);
        System.out.println("After removing employee with ID 3: " + employeeMap);
    }
}
