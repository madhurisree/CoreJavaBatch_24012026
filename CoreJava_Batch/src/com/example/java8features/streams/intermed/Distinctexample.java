package com.example.java8features.streams.intermed;

import java.util.Arrays;
import java.util.List;

public class Distinctexample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 5, 5, 5, 6, 7, 8, 9);
        numbers.stream().distinct().forEach(System.out::println);
    }
}
