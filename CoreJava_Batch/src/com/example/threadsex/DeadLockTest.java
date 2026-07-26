package com.example.threadsex;

public class DeadLockTest {
    A a = new A();
    B b = new B();

    Thread t1 = new Thread(() -> {
        a.methodA(b);
    });

    Thread t2 = new Thread(() -> {
        b.methodB(a);
    });

    public static void main(String[] args) {
        DeadLockTest deadLockTest = new DeadLockTest();
        deadLockTest.t1.start();
        deadLockTest.t2.start();

    }
}
