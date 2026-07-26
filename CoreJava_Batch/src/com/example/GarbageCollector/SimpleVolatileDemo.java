package com.example.GarbageCollector;

/**
 * SIMPLE DEMONSTRATION: Volatile vs Non-Volatile
 */
public class SimpleVolatileDemo {

    // Test 1: WITHOUT volatile
    static class Demo1 {
        boolean flag = true;  // NO volatile
        long count = 0;

        void worker() {
            while (flag) {
                count++;
            }
            System.out.println("Demo1 (NO volatile): Loop count = " + count);
        }
    }

    // Test 2: WITH volatile
    static class Demo2 {
        volatile boolean flag = true;  // WITH volatile
        long count = 0;

        void worker() {
            while (flag) {
                count++;
            }
            System.out.println("Demo2 (WITH volatile): Loop count = " + count);
        }
    }

    public static void main(String[] args) throws Exception {

        System.out.println("===== VOLATILE vs NON-VOLATILE DEMONSTRATION =====\n");

//        // TEST 1: WITHOUT VOLATILE
//        System.out.println("TEST 1: WITHOUT VOLATILE");
//        System.out.println("-".repeat(50));
//        Demo1 demo1 = new Demo1();
//
//        Thread worker1 = new Thread(() -> demo1.worker(), "Worker1");
//        worker1.start();
//
//        Thread.sleep(100);
//        System.out.println("Main: Changing flag to false...");
//        long time1 = System.currentTimeMillis();
//        demo1.flag = false;
//
//        worker1.join(500);  // Wait max 500ms
//        long elapsed1 = System.currentTimeMillis() - time1;
//
//        if (worker1.isAlive()) {
//            System.out.println("❌ ERROR: Thread is STILL RUNNING after flag=false!");
//            System.out.println("   This happens because thread cached the value!");
//            demo1.flag = false;  // Force it
//            worker1.join();
//        }
//        System.out.println("Time to exit: " + elapsed1 + " ms");
//        System.out.println("Expected: Should exit immediately (within few ms)");
//        System.out.println("Actual: Takes longer or hangs\n\n");
//
//        // WAIT A BIT
//        Thread.sleep(500);

        // TEST 2: WITH VOLATILE
        System.out.println("TEST 2: WITH VOLATILE");
        System.out.println("-".repeat(50));
        Demo2 demo2 = new Demo2();

        Thread worker2 = new Thread(() -> demo2.worker(), "Worker2");
        worker2.start();

        Thread.sleep(100);
        System.out.println("Main: Changing flag to false...");
        long time2 = System.currentTimeMillis();
        demo2.flag = false;

        worker2.join(500);  // Wait max 500ms
        long elapsed2 = System.currentTimeMillis() - time2;

        if (worker2.isAlive()) {
            System.out.println("❌ Thread still running (unexpected)");
            demo2.flag = false;
            worker2.join();
        } else {
            System.out.println("✅ SUCCESS: Thread exited immediately!");
        }
        System.out.println("Time to exit: " + elapsed2 + " ms");
        System.out.println("Expected: Should exit IMMEDIATELY\n\n");

        // EXPLANATION
        printExplanation();
    }

    static void printExplanation() {
        System.out.println("\n===== WHY THE DIFFERENCE? =====\n");

        System.out.println("MEMORY MODEL:");
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  Main Memory (Shared)                   │");
        System.out.println("│  flag = false  ← Main thread updates    │");
        System.out.println("└─────────────────────────────────────────┘");
        System.out.println("         ↑                    ↑");
        System.out.println("         │ (WITHOUT volatile) │");
        System.out.println("         │ cached in register │");
        System.out.println("         │ (NOT updated!)     │");
        System.out.println("         └────────────────────┘");
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  CPU Cache / Register (Thread-local)    │");
        System.out.println("│  flag = true  ← Thread sees old value   │");
        System.out.println("└─────────────────────────────────────────┘\n");

        System.out.println("\nWITH VOLATILE:");
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  Main Memory (Shared)                   │");
        System.out.println("│  flag = false  ← Main thread updates    │");
        System.out.println("└─────────────────────────────────────────┘");
        System.out.println("         ↑                    ↑");
        System.out.println("         │ (WITH volatile)    │");
        System.out.println("         │ always reads       │");
        System.out.println("         │ from main mem      │");
        System.out.println("         └────────────────────┘");
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│  CPU Cache / Register (Thread-local)    │");
        System.out.println("│  NO caching → Always checks main memory │");
        System.out.println("└─────────────────────────────────────────┘\n");

        System.out.println("KEY POINTS:");
        System.out.println("1. WITHOUT volatile:");
        System.out.println("   - JVM may optimize by caching boolean in CPU register");
        System.out.println("   - Thread never checks main memory again");
        System.out.println("   - Never sees the flag=false update");
        System.out.println("   - Loop continues infinitely!");
        System.out.println();
        System.out.println("2. WITH volatile:");
        System.out.println("   - JVM must write to main memory when changing");
        System.out.println("   - JVM must read from main memory each iteration");
        System.out.println("   - Thread immediately sees flag=false");
        System.out.println("   - Loop exits on next check!");
        System.out.println();
        System.out.println("3. WHY CONSOLE OUTPUT MIGHT LOOK SAME:");
        System.out.println("   - Modern JVMs are smart and may not actually cache");
        System.out.println("   - Context switching may make it seem like it works");
        System.out.println("   - On single-core, OS may switch threads frequently");
        System.out.println("   - The REAL issue shows on high-frequency loops");
        System.out.println("     or multi-core systems under load");
        System.out.println();
        System.out.println("WHEN TO USE VOLATILE:");
        System.out.println("✓ For status flags shared between threads");
        System.out.println("✓ For simple boolean/int status variables");
        System.out.println("✓ When you need immediate visibility across threads");
        System.out.println("✓ For high-frequency updates that must be seen");
    }
}

