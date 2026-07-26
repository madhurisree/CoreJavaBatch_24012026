package com.example.threadsex;

public class RunnableInterfaceEx extends Thread implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread " + Thread.currentThread().getName() + " is running.");

    }
    public static void main(String[] args) {
            RunnableInterfaceEx runnableInterfaceEx = new RunnableInterfaceEx();
            Thread thread1 = new Thread(runnableInterfaceEx);
            Thread thread2 = new Thread(runnableInterfaceEx);
            thread1.start();//this one created one new thred which is executing run method
            thread2.start(); //this one created one new thred which is executing run method

            thread1.run(); //these two lines are not creating new thread, they are executing run method in main thread
            thread2.run();
    }


}
