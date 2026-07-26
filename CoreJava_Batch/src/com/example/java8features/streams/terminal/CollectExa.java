package com.example.java8features.streams.terminal;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectExa {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Madhu","Sreenu");
        List<String> result = names.stream().map(String::toUpperCase).collect(Collectors.toList());
        System.out.println(result);


    }
}
