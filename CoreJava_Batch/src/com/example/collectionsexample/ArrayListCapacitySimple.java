package com.example.collectionsexample;

import java.util.ArrayList;

public class ArrayListCapacitySimple {
    public static void main(String[] args) {
        System.out.println("===== ArrayList Default Capacity =====\n");

        // Key Information:
        System.out.println("✓ Default Initial Capacity of ArrayList: 10");
        System.out.println("\nWhen you create an ArrayList without specifying capacity:");
        System.out.println("  ArrayList<String> list = new ArrayList<>();");
        System.out.println("\nThe ArrayList is initialized with a capacity of 10 elements.\n");

        System.out.println("===== How Capacity Works =====\n");
        System.out.println("1. When you add elements (0-10), no reallocation happens");
        System.out.println("2. When you add the 11th element, capacity grows");
        System.out.println("3. New capacity = (oldCapacity * 3) / 2 + 1");
        System.out.println("   → From 10 to 15 elements\n");

        System.out.println("===== Example Growth Pattern =====");
        System.out.println("Initial capacity     : 10");
        System.out.println("After 11th element   : 15  (10 * 1.5 + 1)");
        System.out.println("After 16th element   : 22  (15 * 1.5 + 1)");
        System.out.println("After 23rd element   : 33  (22 * 1.5 + 1)\n");

        System.out.println("===== Custom Capacity =====\n");
        System.out.println("You can also create ArrayList with custom capacity:");
        System.out.println("  ArrayList<String> list = new ArrayList<>(50);");
        System.out.println("  → Initial capacity will be 50 instead of 10\n");
    }
}

