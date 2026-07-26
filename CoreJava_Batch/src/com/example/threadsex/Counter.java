package com.example.threadsex;

public class Counter {
    int count = 0;
    public synchronized void increment(){

        count++;
    }

    //what does synchronized method do?
    //synchronized method is a method that can only be accessed by one thread at a time. When a thread is executing a synchronized method, it locks the object that the method belongs to, preventing other threads from accessing any synchronized methods of that object until the lock is released. This ensures that only one thread can modify the shared resource (in this case, the count variable) at a time, preventing

}
