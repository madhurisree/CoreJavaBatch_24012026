package com.example.java8features.streams.intermed;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class FlatMapExample {
    public static void main(String[] args) {
        List<List<String>> students = Arrays.asList(Arrays.asList("A", "B", "C"), Arrays.asList("D", "E"), Arrays.asList("F", "G"));
        //students.stream().flatMap(s -> s.stream()).forEach(System.out::println);
        //students.stream().map(Collection::stream).forEach(System.out::println);

        System.out.println("\n--- 2. Output using map() ---");
        // Converts each inner list into a separate individual Stream object
        students.stream()
                .map(Collection::stream)
                .forEach(System.out::println);


//        System.out.println("--- Method 1: Print grouped by inner list ---");
//        // Maps each inner list to a single joined String
//        students.stream()
//                .map(list -> String.join(", ", list))
//                .forEach(System.out::println);
//
//        System.out.println("\n--- Method 2: Iterate inside forEach ---");
//        // Keeps the list structure, iterates over elements inside the terminal operation
//        students.stream()
//                .map(list -> list) // Returns the list itself
//                .forEach(list -> list.forEach(System.out::println));

    }
}
