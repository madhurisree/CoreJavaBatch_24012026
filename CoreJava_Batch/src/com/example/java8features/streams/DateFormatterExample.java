package com.example.java8features.streams;

public class DateFormatterExample {
    public static void main(String[] args) {
        // Create a LocalDate object
        java.time.LocalDate date = java.time.LocalDate.of(2024, 6, 15);

        // Format the date using DateTimeFormatter
        java.time.format.DateTimeFormatter formatter = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String formattedDate = date.format(formatter);

        //format the date using DateTimeFormatter with a different pattern
        java.time.format.DateTimeFormatter formatter2 = java.time.format.DateTimeFormatter.ofPattern("MMMM dd, yyyy");
        String formattedDate2 = date.format(formatter2);
        System.out.println("Formatted Date with different pattern: " + formattedDate2);

        // Print the formatted date
        System.out.println("Formatted Date: " + formattedDate);

        //formatted LocalDateTime
        java.time.LocalDateTime dateTime = java.time.LocalDateTime.of(2024, 6, 15, 10, 30);
        java.time.format.DateTimeFormatter formatter3 = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String formattedDateTime = dateTime.format(formatter3);
        System.out.println("Formatted DateTime: " + formattedDateTime);

        //Parsing String into LocalDate
        String dateString = "15/06/2024";
        java.time.format.DateTimeFormatter formatter4 = java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
        java.time.LocalDate parsedDate = java.time.LocalDate.parse(dateString, formatter4);
        System.out.println("Parsed Date: " + parsedDate);
    }
}
