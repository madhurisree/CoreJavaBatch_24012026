package com.example.threadsex;

public class Shared {

    boolean available = false;
    synchronized  void produce() throws Exception{
       while(available){
           wait();
       }
       System.out.println("Produced...");
       available = true;
       notify();
    }

    synchronized void consume() throws Exception{
        while(!available){
            wait();
        }
        System.out.println("Consumed...");
        available = false;
        notify();
    }

    public static void main(String[] args) {
        Shared shared = new Shared();
        Thread producerThread = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    shared.produce();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        Thread consumerThread = new Thread(() -> {
            try {
                for (int i = 0; i < 5; i++) {
                    shared.consume();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        producerThread.start();
        consumerThread.start();
    }

    //what does wait and notify do?
    //wait() is a method that causes the current thread to wait until another thread invokes the notify() method on the same object. It releases the lock on the object and allows other threads to acquire the lock and execute their code. The thread that called wait() will remain in a waiting state until it is notified by another thread that the condition it is waiting for has been met.
}
