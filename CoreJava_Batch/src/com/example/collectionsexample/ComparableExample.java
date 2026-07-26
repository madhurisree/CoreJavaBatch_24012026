package com.example.collectionsexample;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class ComparableExample {
    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "John");
        Employee emp2 = new Employee(2, "Doe");
        Employee emp3 = new Employee(3, "Smith");
        Employee emp4 = new Employee(4, "John");

        List<Employee> employees = Arrays.asList(emp1, emp2, emp3, emp4);

        Collections.sort(employees);
        System.out.println(employees);


    }
}
