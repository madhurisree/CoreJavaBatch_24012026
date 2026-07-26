package com.example.java8features.streams;

import java.time.LocalDate;

public class LocalDateExample {
    public static void main(String[] args) {
        LocalDate date = LocalDate.now();
        System.out.println("Current date: " + date);
        LocalDate tomorrow = date.plusDays(1);
        System.out.println("Tomorrow's date: " + tomorrow);
        LocalDate yesterday = date.minusDays(1);
        System.out.println("Yesterday's date: " + yesterday);

        LocalDate today = LocalDate.of(2024, 6, 1);
        System.out.println("Specific date: " + today);
        today.getDayOfMonth();
        today.getMonthValue();
        today.getYear();
    }
}
