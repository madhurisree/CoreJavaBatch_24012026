package com.example.java8features;

import java.util.function.Function;

public class DemoFunction {

    public static void main(String[] args) {
        Function<String, String> upper = str -> str.toUpperCase();

        System.out.println(upper.apply("Hello"));

        Function<Integer, Integer> add = x -> x + 1;
        System.out.println(add.apply(1));


    }
}
