package com.example.threadsex;

public class Test {

    public static void main(String[] args) {
        ThreadLifeCycleExample t1 = new ThreadLifeCycleExample();
        System.out.println("Thread state after creation: " + t1.getState());
        t1.start();
         System.out.println("Thread state after start: " + t1.getState());
    }
}
