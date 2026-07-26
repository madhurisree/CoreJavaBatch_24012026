package com.example.java8features.streams;

import java.time.Duration;
import java.time.LocalTime;

public class DurationTimeExample {
    public static void main(String[] args) {
        long startTime = System.nanoTime();

        // Code block to measure
        for (int i = 0; i < 1000000; i++) {
            Math.sqrt(i);
        }

        long endTime = System.nanoTime();
        long duration = endTime - startTime;

        System.out.println("Execution time in nanoseconds: " + duration);

        LocalTime strt = LocalTime.now();
        // Code block to measure
        LocalTime end = LocalTime.of(23, 59, 59);
        Duration duration1 = Duration.between(strt, end);
        System.out.println("Execution time in milliseconds: " + duration1.toMillis());

        //I want to convert millseconds to time
        //long millis = duration1.toMillis();
        long millis = 14953152;
        long hours = millis / (1000 * 60 * 60);
        long minutes = (millis / (1000 * 60)) % 60;
        long seconds = (millis / 1000) % 60;
        System.out.println("Execution time in hours: " + hours);
        System.out.println("Execution time in minutes: " + minutes);
        System.out.println("Execution time in seconds: " + seconds);
    }
}
