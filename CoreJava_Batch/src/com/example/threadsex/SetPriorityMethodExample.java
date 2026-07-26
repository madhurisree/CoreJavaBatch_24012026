package com.example.threadsex;

public class SetPriorityMethodExample {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 1 - Count: " + i);
                try {
                    Thread.sleep(1000); // Sleep for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Thread 2 - Count: " + i);
                try {
                    Thread.sleep(1000); // Sleep for 1 second
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        t1.setPriority(Thread.MAX_PRIORITY); // Set low priority
        // what is the range of priority

        System.out.println("Thread 1 Priority: " + t1.getPriority());

        t2.setPriority(Thread.MIN_PRIORITY); // Set high priority
        System.out.println("Thread 2 Priority: " + t2.getPriority());



        t1.start();
        t2.start();
    }
}
