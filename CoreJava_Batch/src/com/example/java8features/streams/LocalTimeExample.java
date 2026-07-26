package com.example.java8features.streams;

import java.time.LocalTime;

public class LocalTimeExample {

    public static void main(String[] args) {
        LocalTime localTime = LocalTime.now();
        System.out.println("Current Local Time: " + localTime);

        //custome time
        LocalTime customTime = LocalTime.of(10, 30, 45);
        System.out.println("Custom Local Time: " + customTime);

        //Adding hours
        LocalTime addedHours = localTime.plusHours(2);
        System.out.println("Local Time after adding 2 hours: " + addedHours);

        //Subtracting minutes
        LocalTime subtractedMinutes = localTime.minusMinutes(15);
        System.out.println("Local Time after subtracting 15 minutes: " + subtractedMinutes);
    }
}
