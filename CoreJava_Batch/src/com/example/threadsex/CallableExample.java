package com.example.threadsex;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

public class CallableExample {
        public static void main(String[] args) throws InterruptedException, ExecutionException {
            Callable<Integer> callable = new Callable<Integer>() {
                @Override
                public Integer call() throws Exception {
                    int sum = 0;
                    for (int i = 1; i <= 5; i++) {
                        sum += i;
                    }
                    return sum;
                }
            };

            // Create a thread to execute the callable
            Thread thread = new Thread(() -> {
                try {
                    Integer result = callable.call();
                    System.out.println("Result from callable: " + result);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            });
            thread.start();

        }
}
