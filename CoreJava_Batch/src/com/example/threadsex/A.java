package com.example.threadsex;

public class A {
    //synchronized method for dead lock
    //avoid dead lock by using lock ordering
    public synchronized void methodA(B b) {
        System.out.println("Thread " + Thread.currentThread().getName() + " is executing methodA");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        b.methodB(this);
    }


}
