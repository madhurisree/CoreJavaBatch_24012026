package com.example.threadsex;

public class JoinMethodExample {
    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> { //new state
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 1 - Count: " + i);
                try {
                    Thread.sleep(3000); // Sleep for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 2 - Count: " + i);
                try {
                    Thread.sleep(4500); // Sleep for 1.5 seconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        thread1.start();
        thread2.start();

        try {
            thread1.join(); // Wait for thread1 to finish
            thread2.join(); // Wait for thread2 to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Both threads have finished execution.");
    }
}
