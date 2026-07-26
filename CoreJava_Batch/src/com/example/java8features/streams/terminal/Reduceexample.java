package com.example.java8features.streams.terminal;

import java.util.Arrays;
import java.util.List;

public class Reduceexample {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);

        int sum = numbers.stream().reduce(5, Integer::sum);
        //0+1 =1
        //1+1 =2

        System.out.println(sum);
    }
}
