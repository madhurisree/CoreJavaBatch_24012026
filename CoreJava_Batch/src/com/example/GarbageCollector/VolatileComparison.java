package com.example.GarbageCollector;

/**
 * Demonstrates the difference between volatile and non-volatile variables
 * in a multi-threading scenario
 */
public class VolatileComparison {

    /**
     * Example 1: WITHOUT volatile keyword
     * Problem: Threads may NOT see the updated value from main thread
     */
    static class WithoutVolatile implements Runnable {
        boolean running = true;  // WITHOUT volatile
        int counter = 0;

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + " started");

            // This loop may never exit because the thread might cache the value
            // and never check the main memory for updates
            while (running) {
                counter++;
            }

            System.out.println(Thread.currentThread().getName() + " - Final counter: "
                    + counter + " (Loop exited)");
        }
    }

    /**
     * Example 2: WITH volatile keyword
     * Solution: Threads always see the latest value from main memory
     */
    static class WithVolatile implements Runnable {
        volatile boolean running = true;  // WITH volatile
        int counter = 0;

        @Override
        public void run() {
            System.out.println(Thread.currentThread().getName() + " started");

            // This loop will exit immediately when running is set to false
            // because volatile ensures the thread reads the updated value
            while (running) {
                counter++;
            }

            System.out.println(Thread.currentThread().getName() + " - Final counter: "
                    + counter + " (Loop exited)");
        }
    }

    public static void main(String[] args) throws InterruptedException {

//        System.out.println("========================================");
//        System.out.println("DEMONSTRATION 1: WITHOUT VOLATILE");
//        System.out.println("========================================\n");
//
//        WithoutVolatile task1 = new WithoutVolatile();
//        Thread thread1 = new Thread(task1, "Thread-Without-Volatile");
//
//        long startTime1 = System.currentTimeMillis();
//        thread1.start();
//
//        // Give the thread time to start
//        Thread.sleep(500);
//
//        System.out.println("Main thread: Setting running to false...");
//        task1.running = false;
//
//        // Wait for thread to complete (with timeout)
//        System.out.println("Main thread: Waiting for thread to exit...");
//        thread1.join(2000); // Wait max 2 seconds
//
//        if (thread1.isAlive()) {
//            System.out.println("❌ PROBLEM: Thread is STILL RUNNING after 2 seconds!");
//            System.out.println("   Reason: Without volatile, the thread might not see the");
//            System.out.println("           updated value in main memory and continues looping.");
//            System.out.println("   The JVM may optimize and cache the value in CPU registers.\n");
//        } else {
//            System.out.println("✅ Thread exited normally.\n");
//        }
//
//        long endTime1 = System.currentTimeMillis();
//        System.out.println("Time taken: " + (endTime1 - startTime1) + " ms\n\n");
//
//        // Give some time before next test
//        Thread.sleep(1000);

        System.out.println("========================================");
        System.out.println("DEMONSTRATION 2: WITH VOLATILE");
        System.out.println("========================================\n");

        WithVolatile task2 = new WithVolatile();
        Thread thread2 = new Thread(task2, "Thread-With-Volatile");

        long startTime2 = System.currentTimeMillis();
        thread2.start();

        // Give the thread time to start
        Thread.sleep(500);

        System.out.println("Main thread: Setting running to false...");
        task2.running = false;

        // Wait for thread to complete
        System.out.println("Main thread: Waiting for thread to exit...");
        thread2.join(2000); // Wait max 2 seconds

        if (thread2.isAlive()) {
            System.out.println("❌ Thread is still running.");
        } else {
            System.out.println("✅ SUCCESS: Thread exited immediately!");
            System.out.println("   Reason: With volatile, the thread reads the updated value");
            System.out.println("           from main memory on every iteration.\n");
        }

        long endTime2 = System.currentTimeMillis();
        System.out.println("Time taken: " + (endTime2 - startTime2) + " ms\n\n");

        // Summary
        printSummary();
    }

    static void printSummary() {
        System.out.println("========================================");
        System.out.println("SUMMARY: KEY DIFFERENCES");
        System.out.println("========================================\n");

        System.out.println("WITHOUT VOLATILE:");
        System.out.println("  • Variable: boolean running = true;");
        System.out.println("  • Behavior: Thread may cache the value in CPU register");
        System.out.println("  • Problem: Changes made by other threads might NOT be seen");
        System.out.println("  • Result: Thread may continue looping even after running=false");
        System.out.println("  • Memory: Uses CPU cache (faster but unsafe)\n");

        System.out.println("WITH VOLATILE:");
        System.out.println("  • Variable: volatile boolean running = true;");
        System.out.println("  • Behavior: JVM guarantees reading from main memory");
        System.out.println("  • Benefit: Changes by other threads are ALWAYS seen");
        System.out.println("  • Result: Thread exits immediately when running=false");
        System.out.println("  • Memory: Always reads from main memory (safer)\n");

        System.out.println("WHY CONSOLE OUTPUT LOOKS THE SAME:");
        System.out.println("  • In most cases, the JVM may optimize away infinite loops");
        System.out.println("  • Or the OS scheduler may give CPU time differently");
        System.out.println("  • Or on single-core systems, context switches happen frequently");
        System.out.println("  • The REAL difference appears on multi-core systems with");
        System.out.println("    high-speed loops that JVM can't optimize away");
        System.out.println("  • Without volatile: Thread stays in busy loop using CPU cache");
        System.out.println("  • With volatile: Thread always checks main memory\n");

        System.out.println("PRACTICAL RULE:");
        System.out.println("  ✓ Use volatile for flags shared between threads");
        System.out.println("  ✓ Use volatile for status variables");
        System.out.println("  ✓ Use synchronized or locks for complex operations");
        System.out.println("  ✗ Don't assume non-volatile code will work correctly\n");
    }
}

