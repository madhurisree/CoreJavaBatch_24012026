package com.example.java8features.streams.Collectors;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class SummaryExample {
    public static void main(String[] args) {
        List<Integer> marks = Arrays.asList(70,80,90,100);

        IntSummaryStatistics stats = marks.stream().collect(Collectors.summarizingInt(Integer::intValue));

        System.out.println("Count : "+stats.getCount());

        System.out.println("Sum : "+stats.getSum());

        System.out.println("Min : "+stats.getMin());

        System.out.println("Max : "+stats.getMax());

        System.out.println("Avg : "+stats.getAverage());

    }
}
