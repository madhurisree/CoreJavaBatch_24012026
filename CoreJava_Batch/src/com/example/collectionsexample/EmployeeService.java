package com.example.collectionsexample;

import java.util.List;

public class EmployeeService {

    public List getAllEmployees(List<Employee> employees) {
        return employees;
    }

    public void addEmployee(List<Employee> employees, Employee employee) {
         employees.add(employee);
    }

    public void removeEmployee(List<Employee> employees, Employee employee) {
            employees.remove(employee);
    }

    //using vector method
    public void updateEmployee(List<Employee> employees, int index, Employee employee) {
        employees.set(index, employee);
    }


}
