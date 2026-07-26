package com.example.java8features;

import static com.example.java8features.MyInterface.companyName;

public class TestDemo {

    public static void main(String[] args) {
        MyInterface obj = () -> System.out.println("Hello");

        obj.greet();

        double caluculateSalary = obj.caluculateSalary(1200);
        System.out.println("Salary : "+caluculateSalary);

        companyName();
    }
}
