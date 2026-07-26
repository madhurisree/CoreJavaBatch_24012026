package com.example.threadsex;

public class SleepExample {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Thread is going to sleep for 3 seconds...");
        Thread.sleep(3000); // Sleep for 3 seconds (3000 milliseconds)
        System.out.println("Thread woke up after sleeping.");


        // Example of using sleep in a loop
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration " + i);
            Thread.sleep(1000); // Sleep for 1 second between iterations
            System.out.println("Thread woke up after sleeping for 1 second.");
        }

    }
}
