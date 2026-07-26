package com.example.java8features;

public class LambdaWithThread {
    public static void main(String[] args) {
        //Before java 8

        Thread t1 = new Thread(new Runnable(){
            @Override
            public void run() {
                System.out.println("Thread is running");
            }
        });

        t1.run();

        //After java 8
        Thread t2 = new Thread(()->{
            System.out.println("Thread running");
        });
        t2.start();
    }
}
