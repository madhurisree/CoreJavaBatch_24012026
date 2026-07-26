package com.example.java8features;

@FunctionalInterface
public interface MyInterface {
    void greet();

   // void test();

    default double caluculateSalary(double salary) {
        return salary;
    }

    static void companyName(){
        System.out.println("Varshini Learning platform");
    }
}
