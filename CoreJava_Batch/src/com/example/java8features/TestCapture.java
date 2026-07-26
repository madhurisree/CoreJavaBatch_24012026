package com.example.java8features;

public class TestCapture {

    public static void main(String[] args) {
        int number = 100;
        //number = number*10;
        Runnable r= () -> {
            System.out.println(number);
        };
        r.run();
    }
}
