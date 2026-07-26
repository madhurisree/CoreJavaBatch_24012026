package com.example.classexample.com.example.classexample;

public class TestF {
    public static void main(String[] args) throws Exception {
        ClassLoader loader = F.class.getClassLoader();
        System.out.println("Befor Class Loader");
        loader.loadClass("com.example.classexample.com.example.classexample.F");
        System.out.println("After Class Loader");
    }
}
