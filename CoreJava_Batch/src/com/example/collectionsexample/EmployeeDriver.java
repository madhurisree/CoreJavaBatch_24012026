package com.example.collectionsexample;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class EmployeeDriver {
    public static void main(String[] args) {
        Employee emp1 = new Employee(1, "Alice");
        Employee emp2 = new Employee(2, "Bob");
        Employee emp3 = new Employee(3, "Charlie");


        List<Employee> employees = new ArrayList<>();
        employees.add(emp1);
        employees.add(emp2);
        employees.add(emp3);

        EmployeeService employeeService = new EmployeeService();
        List allEmployees = employeeService.getAllEmployees(employees);
        System.out.println(allEmployees);

        //Linked list used for add/insertion and remove operations
        List<Employee> linkedList = new LinkedList<>();
        emp1.setName("Sreeni");
        linkedList.add(0, emp1);
        linkedList.add(1, emp2);
        linkedList.add(2, emp3);
        System.out.println(employeeService.getAllEmployees(linkedList));

        // Remove an employee from the linked list
        employeeService.removeEmployee(linkedList, emp2);
        System.out.println(employeeService.getAllEmployees(linkedList));

        //updating using vector method
        Employee emp4 = new Employee(4, "David");
        employeeService.updateEmployee(linkedList, 0, emp4);
        System.out.println(employeeService.getAllEmployees(linkedList));


    }
}
