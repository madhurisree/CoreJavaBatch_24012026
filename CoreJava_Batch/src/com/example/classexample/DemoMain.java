package com.example.classexample;

public class DemoMain {
    public static void main(String[] args) throws ClassNotFoundException {

        //new Demo();
        //static method
        //static variable
        //System.out.println(Demo.staticvariable);
        Class.forName("Demo", true,Demo.class.getClassLoader());

    }
}
