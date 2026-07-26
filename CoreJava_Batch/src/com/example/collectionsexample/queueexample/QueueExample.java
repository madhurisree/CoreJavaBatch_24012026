package com.example.collectionsexample.queueexample;

import java.util.LinkedList;
import java.util.Queue;

public class QueueExample {
    public static void main(String[] args) {
        Queue<String> queue = new LinkedList<>();
        queue.offer("Apple");
        queue.offer("Banana");
        queue.offer("Cherry");

        System.out.println(queue.peek());

        System.out.println(queue);

        //poll method
        System.out.println(queue.poll());

        System.out.println(queue);
    }
}
