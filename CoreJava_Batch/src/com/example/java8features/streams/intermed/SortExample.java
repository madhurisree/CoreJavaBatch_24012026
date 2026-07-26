package com.example.java8features.streams.intermed;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SortExample {

    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(30,10,50,20);
        System.out.println("Ascending Order");

        numbers.stream().sorted().forEach(System.out::println);

        System.out.println("Descending Order");

        //reverse order
        numbers.stream().sorted(Collections.reverseOrder()).forEach(System.out::println);

        //peek


    }
}
