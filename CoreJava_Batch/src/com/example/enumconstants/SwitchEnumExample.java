package com.example.enumconstants;

public class SwitchEnumExample {
    public enum Day {
        MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
    }

    public static String getDayType(Day day) {
        switch (day) {
            case SATURDAY:
            case SUNDAY:
                return "Weekend";
            default:
                return "Weekday";
        }
    }

    public static void main(String[] args) {
        System.out.println(getDayType(Day.SATURDAY)); // Output: Weekday
       // System.out.println(getDayType(Day.SATURDAY)); // Output: Weekend
    }
}
