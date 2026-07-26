package com.example.classexample.com.example.classexample;

public class TestG {
    public static void main(String[] args) throws ClassNotFoundException {
        System.out.println("Before class. forName");
        //Class.forName("com.example.classexample.com.example.classexample.G");
        Class.forName("com.example.classexample.com.example.classexample.G",true,com.example.classexample.com.example.classexample.G.class.getClassLoader());
        //Class.forName("com.example.classexample.com.example.classexample.G",false,com.example.classexample.com.example.classexample.G.class.getClassLoader());
       // Class.forName("com.example.classexample.com.example.classexample.G");
        System.out.println("After Class Name");
    }
}
