package com.example.java8features.streams.intermed;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamPeekExample {
    public static void main(String[] args) {
        List<List<String>> students = Arrays.asList(
            Arrays.asList("a", "b"), 
            Arrays.asList("c", "d")
        );

        System.out.println("--- Starting Stream Pipeline ---");

        List<String> upperCaseLetters = students.stream()
            .flatMap(List::stream)
            // 1. First peek: See the original lowercase letters
            .peek(letter -> System.out.println("Before map: " + letter)) 
            
            .map(String::toUpperCase)
            // 2. Second peek: See the transformed uppercase letters
            .peek(letter -> System.out.println("After map: " + letter))
            
            .collect(Collectors.toList());

        System.out.println("\nFinal Result List: " + upperCaseLetters);
    }
}