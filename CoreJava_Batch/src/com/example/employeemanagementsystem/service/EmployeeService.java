package com.example.employeemanagementsystem.service;

import com.example.employeemanagementsystem.model.Employee;
import java.util.List;

/**
 * EmployeeService interface - Demonstrates Interface implementation
 * Defines contract for employee business logic operations
 */
public interface EmployeeService {

    /**
     * Add new employee
     * @param employee Employee to add
     * @return Added employee
     */
    Employee addEmployee(Employee employee);

    /**
     * Update existing employee
     * @param employee Employee to update
     * @return Updated employee
     */
    Employee updateEmployee(Employee employee);

    /**
     * Delete employee
     * @param empId Employee ID
     */
    void deleteEmployee(String empId);

    /**
     * Get employee by ID
     * @param empId Employee ID
     * @return Employee object
     */
    Employee getEmployeeById(String empId);

    /**
     * Get all employees
     * @return List of all employees
     */
    List<Employee> getAllEmployees();

    /**
     * Search employees by name
     * @param name Name to search
     * @return List of matching employees
     */
    List<Employee> searchByName(String name);

    /**
     * Search employees by email
     * @param email Email to search
     * @return List of matching employees
     */
    List<Employee> searchByEmail(String email);

    /**
     * Search employees by department
     * @param deptName Department name
     * @return List of employees in department
     */
    List<Employee> searchByDepartment(String deptName);
}

