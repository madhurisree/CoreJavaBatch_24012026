package com.example.threadsex;

public class ExecutorServiceExample {
    // This example demonstrates the use of ExecutorService to manage a pool of threads
    //what is ExecutorService?
    //ExecutorService is a high-level API in Java that provides a framework for managing and controlling a pool of threads. It allows you to submit tasks for execution and provides various methods for managing the lifecycle of threads, such as shutting down the executor service and waiting for tasks to complete. It is part of the java.util.concurrent package and is commonly used for handling concurrent tasks in a more efficient and organized manner compared to manually creating and managing threads.
        public static void main(String[] args) {
            // Create a fixed thread pool with 3 threads
            java.util.concurrent.ExecutorService executorService = java.util.concurrent.Executors.newFixedThreadPool(3);

            // Submit tasks to the executor service
            for (int i = 0; i < 5; i++) {
                final int taskId = i;
                executorService.submit(() -> {
                    System.out.println("Task " + taskId + " is running on thread " + Thread.currentThread().getName());
                });
            }

            // Shutdown the executor service
            executorService.shutdown();
        }
}
