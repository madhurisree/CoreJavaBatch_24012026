package com.example.threadsex;

import com.example.abstractex.A;

public class ThreadEx extends Thread {
    @Override
    public void run() {
        System.out.println("Child Thread: " + Thread.currentThread().getName());
        System.out.println("Thread is running...");
    }

    public static void main(String[] args) {
        System.out.println("Main Thread: " + Thread.currentThread().getName());
        ThreadEx threadEx = new ThreadEx();
        threadEx.start(); // Start the child thread
        //diff between start and run method
        //start method creates a new thread and calls the run method in that thread, while run method executes the code in the current thread without creating a new thread.
        //start example
        //run example
        ThreadEx threadEx2 = new ThreadEx();
        threadEx2.run(); // This will execute the run method in the main thread, not creating a new thread



    }
}
