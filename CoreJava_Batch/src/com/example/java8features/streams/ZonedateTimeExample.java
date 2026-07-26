package com.example.java8features.streams;

public class ZonedateTimeExample {
    public static void main(String[] args) {
        java.time.ZonedDateTime zonedDateTime = java.time.ZonedDateTime.now();
        System.out.println("Current ZonedDateTime: " + zonedDateTime);

        java.time.ZoneId zoneId = java.time.ZoneId.of("America/New_York");
        java.time.ZonedDateTime zonedDateTimeInNY = java.time.ZonedDateTime.now(zoneId);
        System.out.println("Current ZonedDateTime in New York: " + zonedDateTimeInNY);

        java.time.ZonedDateTime zonedDateTimeFromInstant = java.time.ZonedDateTime.ofInstant(java.time.Instant.now(), zoneId);
        System.out.println("ZonedDateTime from Instant in New York: " + zonedDateTimeFromInstant);
    }
}
