package com.example.java8features;

import java.util.function.Supplier;

public class DemoSupplier {
    public static void main(String[] args) {
        Supplier<Integer> supplier = () -> 1;
        System.out.println(supplier.get());

        Supplier<String> name = () -> "Standard Chartered";
        System.out.println(name.get());
    }
}
