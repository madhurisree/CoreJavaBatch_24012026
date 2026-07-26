package com.example.threadsex;

public class B {
    ////synchronized method for dead lock
    /// if we remove synchronized keyword from methodA and methodB then there will be no dead lock
    public synchronized void methodB(A a) {
        System.out.println("Thread " + Thread.currentThread().getName() + " is executing methodB");
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        a.methodA(this);
    }
}
