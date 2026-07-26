package com.example.employeemanagementsystem.repository;

import com.example.employeemanagementsystem.model.Employee;
import com.example.employeemanagementsystem.exception.EmployeeNotFoundException;
import com.example.employeemanagementsystem.exception.DuplicateEmployeeException;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * EmployeeRepository class - Implements Singleton Design Pattern
 * Data Access Layer for employee operations
 * Ensures single instance throughout the application
 */
public class EmployeeRepository {

    // Singleton instance
    private static EmployeeRepository instance = null;

    // In-memory data store
    private Map<String, Employee> employees;

    /**
     * Private constructor - Singleton Pattern
     */
    private EmployeeRepository() {
        this.employees = new HashMap<String, Employee>();
    }

    /**
     * Get singleton instance
     * Thread-safe lazy initialization
     * @return EmployeeRepository instance
     */
    public static synchronized EmployeeRepository getInstance() {
        if (instance == null) {
            instance = new EmployeeRepository();
        }
        return instance;
    }

    /**
     * Add new employee to repository
     * @param employee Employee to add
     * @throws DuplicateEmployeeException if employee already exists
     */
    public void addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        if (employees.containsKey(employee.getEmpId())) {
            throw new DuplicateEmployeeException(employee.getEmpId());
        }

        employees.put(employee.getEmpId(), employee);
    }

    /**
     * Get employee by ID
     * @param empId Employee ID
     * @return Employee object
     * @throws EmployeeNotFoundException if employee not found
     */
    public Employee getEmployeeById(String empId) {
        if (!employees.containsKey(empId)) {
            throw new EmployeeNotFoundException(empId);
        }
        return employees.get(empId);
    }

    /**
     * Update existing employee
     * @param employee Employee to update
     * @throws EmployeeNotFoundException if employee not found
     */
    public void updateEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        if (!employees.containsKey(employee.getEmpId())) {
            throw new EmployeeNotFoundException(employee.getEmpId());
        }

        employees.put(employee.getEmpId(), employee);
    }

    /**
     * Delete employee by ID
     * @param empId Employee ID
     * @throws EmployeeNotFoundException if employee not found
     */
    public void deleteEmployee(String empId) {
        if (!employees.containsKey(empId)) {
            throw new EmployeeNotFoundException(empId);
        }
        employees.remove(empId);
    }

    /**
     * Get all employees
     * @return List of all employees
     */
    public List<Employee> getAllEmployees() {
        return new ArrayList<Employee>(employees.values());
    }

    /**
     * Check if employee exists
     * @param empId Employee ID
     * @return true if exists, false otherwise
     */
    public boolean employeeExists(String empId) {
        return employees.containsKey(empId);
    }

    /**
     * Get total number of employees
     * @return Employee count
     */
    public int getTotalEmployeeCount() {
        return employees.size();
    }

    /**
     * Clear all employees (for testing)
     */
    public void clearAllEmployees() {
        employees.clear();
    }

    /**
     * Search employees by name (case-insensitive)
     * @param name Name to search
     * @return List of matching employees
     */
    public List<Employee> searchByName(String name) {
        List<Employee> results = new ArrayList<Employee>();
        if (name != null && !name.trim().isEmpty()) {
            String searchTerm = name.toLowerCase().trim();
            for (Employee emp : employees.values()) {
                if (emp.getName().toLowerCase().contains(searchTerm)) {
                    results.add(emp);
                }
            }
        }
        return results;
    }

    /**
     * Search employees by email
     * @param email Email to search
     * @return List of matching employees
     */
    public List<Employee> searchByEmail(String email) {
        List<Employee> results = new ArrayList<Employee>();
        if (email != null && !email.trim().isEmpty()) {
            String searchTerm = email.toLowerCase().trim();
            for (Employee emp : employees.values()) {
                if (emp.getEmail().toLowerCase().contains(searchTerm)) {
                    results.add(emp);
                }
            }
        }
        return results;
    }

    /**
     * Search employees by department
     * @param deptName Department name
     * @return List of matching employees
     */
    public List<Employee> searchByDepartment(String deptName) {
        List<Employee> results = new ArrayList<Employee>();
        if (deptName != null && !deptName.trim().isEmpty()) {
            for (Employee emp : employees.values()) {
                if (emp.getDepartment().getDeptName().equalsIgnoreCase(deptName)) {
                    results.add(emp);
                }
            }
        }
        return results;
    }
}

