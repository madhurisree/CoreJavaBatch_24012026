package com.example.threadsex;

public class AvoidDeadLockTest {
    A a = new A();
    B b = new B();

    Thread t1 = new Thread(() -> {
        a.methodA(b);
    });

    Thread t2 = new Thread(() -> {
        b.methodB(a);
    });

    public static void main(String[] args) {
        AvoidDeadLockTest deadLockTest = new AvoidDeadLockTest();
        deadLockTest.t1.start();
        deadLockTest.t2.start();

    }
}
