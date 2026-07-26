package com.example.threadsex;

public class LambdaRunnableEx {
    public static void main(String[] args) {
        Runnable task = () -> {
            for (int i = 0; i < 5; i++) {
                System.out.println("Running in thread: " + Thread.currentThread().getName() + " - Count: " + i);
                try {
                    Thread.sleep(1500); // Sleep for 500 milliseconds
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        };

        Thread thread1 = new Thread(task);
        Thread thread2 = new Thread(task);

        //thread1.start();
        //thread2.start();

        thread1.run();
        thread2.run();
    }
}
