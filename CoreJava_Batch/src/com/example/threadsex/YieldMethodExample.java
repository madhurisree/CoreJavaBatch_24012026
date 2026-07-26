package com.example.threadsex;

public class YieldMethodExample {
    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 1 - Count: " + i);
                if (i == 2) {
                    System.out.println("Thread 1 yielding...");
                    Thread.yield(); // Yield to allow other threads to execute
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 2 - Count: " + i);
            }
        });

        thread1.start();
        thread2.start();
    }
}
