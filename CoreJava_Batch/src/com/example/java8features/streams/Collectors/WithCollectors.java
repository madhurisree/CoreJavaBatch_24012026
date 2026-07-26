package com.example.java8features.streams.Collectors;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

public class WithCollectors {
    public static void main(String[] args) {
        List<String> result = new CopyOnWriteArrayList<>();
        result.add("Hello");
        result.add("World");
        result.add("Hello");

        List<String> greet = result.stream().filter(s -> s.equals("Hello")).collect(Collectors.toList());

        greet.forEach(System.out::println);

        Set<String> dupl = result.stream().filter(s -> s.equals("Hello")).collect(Collectors.toSet());
        dupl.forEach(System.out::println);

        //joining

        String joining = result.stream().collect(Collectors.joining());
        System.out.println(joining);

        //counting

        Long collect = result.stream().collect(Collectors.counting());
        System.out.println(collect);

        //groupingby


    }
}
