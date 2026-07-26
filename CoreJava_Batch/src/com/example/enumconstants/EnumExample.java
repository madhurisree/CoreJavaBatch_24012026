package com.example.enumconstants;

public class EnumExample {
    enum Day {
        SUNDAY,
        MONDAY,
        TUESDAY,
        WEDNESDAY,
        THURSDAY,
        FRIDAY,
        SATURDAY
    }

    public static void main(String[] args) {
        Day day = Day.WEDNESDAY;
        System.out.println("Today is: " + day);
    }
}
