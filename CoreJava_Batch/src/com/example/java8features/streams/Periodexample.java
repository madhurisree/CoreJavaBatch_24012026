package com.example.java8features.streams;

public class Periodexample {
    public static void main(String[] args) {
        java.time.LocalDate startDate = java.time.LocalDate.of(2020, 1, 1);
        java.time.LocalDate endDate = java.time.LocalDate.of(2023, 6, 15);

        java.time.Period period = java.time.Period.between(startDate, endDate);

        System.out.println("Period between " + startDate + " and " + endDate + ":");
        System.out.println("Years: " + period.getYears());
        System.out.println("Months: " + period.getMonths());
        System.out.println("Days: " + period.getDays());
    }
}
