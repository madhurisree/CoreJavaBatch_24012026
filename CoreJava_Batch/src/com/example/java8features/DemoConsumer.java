package com.example.java8features;

import java.util.function.Consumer;

public class DemoConsumer {
    public static void main(String[] args) {
        Consumer<Integer> consumer = x -> System.out.println(x);
        consumer.accept(1);
    }
}
