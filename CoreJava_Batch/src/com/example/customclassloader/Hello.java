package com.example.customclassloader;

public class Hello {
    static {
        System.out.println("com.example.customclassloader.Hello class intialized");
    }
    public static void sayhello(){
        System.out.println("Say hello to custom class loader");
    }

    public static void main(String[] args) {
        System.out.println("hello from main method");
    }

}
