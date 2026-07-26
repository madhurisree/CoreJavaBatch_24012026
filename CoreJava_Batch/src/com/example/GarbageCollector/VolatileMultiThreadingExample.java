package com.example.GarbageCollector;

public class VolatileMultiThreadingExample implements Runnable {

      boolean running = true;

    @Override
    public void run() {
        int count = 0;
        while (running && count < 5) {
            System.out.println(Thread.currentThread().getName() + " - Iteration: " + count);
            SngletonEnums.INSTANCE.display();
            count++;
            try {
                Thread.sleep(500); // Simulate some work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(Thread.currentThread().getName() + " - Stopped");
    }

    public static void main(String[] args) {
        System.out.println("=== Volatile Multi Threading Example ===\n");

        VolatileMultiThreadingExample task = new VolatileMultiThreadingExample();

        // Create and start three threads
        Thread t1 = new Thread(task, "Thread-1");
        t1.start();

        Thread t2 = new Thread(task, "Thread-2");
        t2.start();

        Thread t3 = new Thread(task, "Thread-3");
        t3.start();

        // Let threads run for a bit
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Stop all threads
        System.out.println("\nMain thread: Setting running to false\n");
        task.running = false;

        // Wait for all threads to complete
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\nAll threads completed. Program ended.");
    }

}
