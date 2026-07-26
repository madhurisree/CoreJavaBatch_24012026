package com.example.forloopexample;

public class PrimeNumebrUsingForLoop {
    public static void main(String[] args) {
        int num = 29;
        boolean isPrime = true;

        if (num <= 1) {
            isPrime = false; // 0 and 1 are not prime numbers
        } else {
            // Traditional way: check divisibility up to num/2
            for (int i = 2; i <= num / 2; i++) {
                if (num % i == 0) {
                    isPrime = false; // If num is divisible by any number other than 1 and itself, it's not prime
                    break; // No need to check further
                }
            }
        }

        if (isPrime) {
            System.out.println(num + " is a prime number.");
        } else {
            System.out.println(num + " is not a prime number.");
        }
    }
}
