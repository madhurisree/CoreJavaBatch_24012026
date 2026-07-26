package com.example.threadsex;

public class SynchronizedStaticExample {

    public static synchronized void display() {
        System.out.println("Synchronized static method is called by " + Thread.currentThread().getName());
        try {
            Thread.sleep(2000); // Simulate some work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Synchronized static method is exiting for " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> display(), "Thread-1");
        Thread thread2 = new Thread(() -> display(), "Thread-2");

        thread1.start();
        thread2.start();
    }

    //it can lock the class level lock, which means that if one thread is executing a synchronized static method, other threads will be blocked from executing any synchronized static method of the same class until the first thread finishes. This is because synchronized static methods lock on the Class object associated with the class, rather than on an instance of the class. So, if one thread is executing a synchronized static method, it holds the lock on the Class object, preventing other threads from acquiring that lock and executing any synchronized static method of the same class until the first thread releases the lock.

    //what happens here is that when thread1 is executing the display method, thread2 will be blocked until thread1 finishes executing the display method. This is because the display method is synchronized, and only one thread can execute a synchronized static method at a time. Once thread1 finishes executing the display method, thread2 will be able to acquire the lock and execute the display method.
}
