package com.example.threadsex;

public class SynchronizedBlockExample {
    private int count = 0;

    public void increment() {

        synchronized (this) { //block level synchronization
            count++; //critical section thread 1 and thread 2 will access this code at a time and thre is a possibilty to occur race codnditon
        }
    }

    public int getCount() {
        return count;
    }

    public static void main(String[] args) {
        SynchronizedBlockExample example = new SynchronizedBlockExample();

        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                example.increment();
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Final count: " + example.getCount());
    }

    //what does synchronized block do?
    //synchronized block is used to synchronize a specific section of code rather than the entire method which allows for better performance and more fine-grained control over synchronization. It ensures that only one thread can execute the synchronized block at a time, preventing
}
