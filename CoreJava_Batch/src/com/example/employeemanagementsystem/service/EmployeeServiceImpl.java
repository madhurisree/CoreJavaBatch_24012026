package com.example.employeemanagementsystem.service;

import com.example.employeemanagementsystem.model.Employee;
import com.example.employeemanagementsystem.repository.EmployeeRepository;
import java.util.List;

/**
 * EmployeeServiceImpl class - Implements EmployeeService interface
 * Contains business logic for employee operations
 */
public class EmployeeServiceImpl implements EmployeeService {

    // Dependency injection - Repository
    private EmployeeRepository employeeRepository;

    /**
     * Constructor - Demonstrates Dependency Injection
     */
    public EmployeeServiceImpl() {
        this.employeeRepository = EmployeeRepository.getInstance();
    }

    /**
     * Add new employee with validation
     * @param employee Employee to add
     * @return Added employee
     */
    @Override
    public Employee addEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        // Validate employee data
        validateEmployee(employee);

        // Add to repository
        employeeRepository.addEmployee(employee);

        // Increment department employee count
        employee.getDepartment().incrementEmployeeCount();

        return employee;
    }

    /**
     * Update existing employee
     * @param employee Employee to update
     * @return Updated employee
     */
    @Override
    public Employee updateEmployee(Employee employee) {
        if (employee == null) {
            throw new IllegalArgumentException("Employee cannot be null");
        }

        validateEmployee(employee);

        // Check if employee exists
        Employee existingEmployee = employeeRepository.getEmployeeById(employee.getEmpId());

        // Update in repository
        employeeRepository.updateEmployee(employee);

        return employee;
    }

    /**
     * Delete employee
     * @param empId Employee ID
     */
    @Override
    public void deleteEmployee(String empId) {
        if (empId == null || empId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be empty");
        }

        // Get employee before deletion
        Employee employee = employeeRepository.getEmployeeById(empId);

        // Decrement department employee count
        employee.getDepartment().decrementEmployeeCount();

        // Delete from repository
        employeeRepository.deleteEmployee(empId);
    }

    /**
     * Get employee by ID
     * @param empId Employee ID
     * @return Employee object
     */
    @Override
    public Employee getEmployeeById(String empId) {
        if (empId == null || empId.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee ID cannot be empty");
        }
        return employeeRepository.getEmployeeById(empId);
    }

    /**
     * Get all employees
     * @return List of all employees
     */
    @Override
    public List<Employee> getAllEmployees() {
        return employeeRepository.getAllEmployees();
    }

    /**
     * Search employees by name
     * @param name Name to search
     * @return List of matching employees
     */
    @Override
    public List<Employee> searchByName(String name) {
        return employeeRepository.searchByName(name);
    }

    /**
     * Search employees by email
     * @param email Email to search
     * @return List of matching employees
     */
    @Override
    public List<Employee> searchByEmail(String email) {
        return employeeRepository.searchByEmail(email);
    }

    /**
     * Search employees by department
     * @param deptName Department name
     * @return List of employees in department
     */
    @Override
    public List<Employee> searchByDepartment(String deptName) {
        return employeeRepository.searchByDepartment(deptName);
    }

    /**
     * Get total employee count
     * @return Employee count
     */
    public int getTotalEmployeeCount() {
        return employeeRepository.getTotalEmployeeCount();
    }

    /**
     * Validate employee data
     * @param employee Employee to validate
     */
    private void validateEmployee(Employee employee) {
        if (employee.getName() == null || employee.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty");
        }
        if (employee.getEmail() == null || employee.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee email cannot be empty");
        }
        if (employee.getPhone() == null || employee.getPhone().trim().isEmpty()) {
            throw new IllegalArgumentException("Employee phone cannot be empty");
        }
        if (employee.getBaseSalary() <= 0) {
            throw new IllegalArgumentException("Employee salary must be positive");
        }
    }
}

