package com.example.whileloopex;

public class ReverseNumber {
    public static void main(String[] args) {
        int number = 12345; // Example number to reverse
        int reversedNumber = 0;

        while (number != 0) {
            int digit = number % 10; // Get the last digit
            reversedNumber = reversedNumber * 10 + digit; // Append the digit to the reversed number
            number /= 10; // Remove the last digit from the original number
        }

        System.out.println("Reversed Number: " + reversedNumber);
    }
    //12345
    // 54321
    // 12345 % 10 = 5
    // 0 * 10 + 5 = 5
    // 12345/10  = 1234
}
