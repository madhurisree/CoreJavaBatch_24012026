package com.example.threadsex;

public class Inturruptmethodexample {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    System.out.println("Running in thread: " + Thread.currentThread().getName() + " - Count: " + i);
                    Thread.sleep(1000); // Sleep for 1 second
                }
            } catch (InterruptedException e) {
                System.out.println("Thread was interrupted!");
            }
        });

        t1.start();

        try {
            Thread.sleep(3000); // Main thread sleeps for 3 seconds
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        t1.interrupt(); // Interrupt the thread after 3 seconds what is it doing is it is interrupting the thread t1 and when t1 is sleeping it will throw InterruptedException and catch block will execute and print "Thread was interrupted!"
    }
}
