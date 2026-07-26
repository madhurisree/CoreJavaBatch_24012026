package com.example.java8features.streams;

import java.time.LocalDateTime;

public class LocalDateAndTimeExample {
    public static void main(String[] args) {
        LocalDateTime now = LocalDateTime.now();
        System.out.println("Current Date and Time: " + now);

        //custom date and time
        LocalDateTime customDateTime = LocalDateTime.of(2024, 6, 15, 10, 30);
        System.out.println("Custom Date and Time: " + customDateTime);

        //add days and hours
        LocalDateTime futureDateTime = now.plusDays(5).plusHours(3);
        System.out.println("Future Date and Time: " + futureDateTime);
    }
}
