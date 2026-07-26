package com.example.java8features;

import java.util.Arrays;
import java.util.List;

public class ArbitaryObjectDemo {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("java","python","Oracle");
        names.sort(String::compareToIgnoreCase);
        System.out.println(names);

        names.stream().forEach(System.out::println);

        names.stream().map(String::length).forEach(System.out::println);
    }
}
