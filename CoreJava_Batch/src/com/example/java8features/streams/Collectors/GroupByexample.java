package com.example.java8features.streams.Collectors;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupByexample {

    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(new Employee("RAM","ADMIN"), new Employee("Sreeni","IT"), new Employee("Lohitha","HR"));

        Map<String, List<Employee>> result = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));

        System.out.println(result);
    }
}
