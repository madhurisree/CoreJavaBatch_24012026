package com.example.employeemanagementsystem.service;

import com.example.employeemanagementsystem.model.Employee;
import java.util.List;

/**
 * SalaryService class - Business logic for salary calculations
 * Calculates and manages employee salaries
 */
public class SalaryService {

    /**
     * Calculate total salary for an employee
     * @param employee Employee whose salary is to be calculated
     * @return Calculated salary
     */
    public double calculateSalary(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        // Uses polymorphism - calls employee-specific implementation
        return employee.calculateSalary();
    }

    /**
     * Calculate salary with bonus
     * @param employee Employee
     * @param bonusPercentage Bonus percentage
     * @return Total salary with bonus
     */
    public double calculateSalaryWithBonus(Employee employee, double bonusPercentage) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        double baseSalary = calculateSalary(employee);
        double bonus = employee.applyBonus(bonusPercentage);

        return baseSalary + bonus;
    }

    /**
     * Calculate total payroll for all employees
     * @param employees List of employees
     * @return Total payroll amount
     */
    public double calculateTotalPayroll(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return 0.0;
        }

        double totalPayroll = 0.0;
        for (Employee emp : employees) {
            totalPayroll += calculateSalary(emp);
        }
        return totalPayroll;
    }

    /**
     * Calculate average salary
     * @param employees List of employees
     * @return Average salary
     */
    public double calculateAverageSalary(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return 0.0;
        }

        double totalPayroll = calculateTotalPayroll(employees);
        return totalPayroll / employees.size();
    }

    /**
     * Get highest salary among employees
     * @param employees List of employees
     * @return Highest salary
     */
    public double getHighestSalary(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return 0.0;
        }

        double highest = 0.0;
        for (Employee emp : employees) {
            double salary = calculateSalary(emp);
            if (salary > highest) {
                highest = salary;
            }
        }
        return highest;
    }

    /**
     * Get lowest salary among employees
     * @param employees List of employees
     * @return Lowest salary
     */
    public double getLowestSalary(List<Employee> employees) {
        if (employees == null || employees.isEmpty()) {
            return 0.0;
        }

        double lowest = Double.MAX_VALUE;
        for (Employee emp : employees) {
            double salary = calculateSalary(emp);
            if (salary < lowest) {
                lowest = salary;
            }
        }
        return lowest == Double.MAX_VALUE ? 0.0 : lowest;
    }
}

