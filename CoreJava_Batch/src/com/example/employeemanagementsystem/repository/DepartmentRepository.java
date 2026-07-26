package com.example.employeemanagementsystem.repository;

import com.example.employeemanagementsystem.model.Department;
import com.example.employeemanagementsystem.exception.DepartmentException;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * DepartmentRepository class - Implements Singleton Design Pattern
 * Data Access Layer for department operations
 */
public class DepartmentRepository {

    // Singleton instance
    private static DepartmentRepository instance = null;

    // In-memory data store
    private Map<String, Department> departments;

    /**
     * Private constructor - Singleton Pattern
     */
    private DepartmentRepository() {
        this.departments = new HashMap<String, Department>();
        initializeDefaultDepartments();
    }

    /**
     * Get singleton instance
     * @return DepartmentRepository instance
     */
    public static synchronized DepartmentRepository getInstance() {
        if (instance == null) {
            instance = new DepartmentRepository();
        }
        return instance;
    }

    /**
     * Initialize with default departments
     */
    private void initializeDefaultDepartments() {
        addDepartment(new Department("DEPT001", "Information Technology", "IT", "John Smith"));
        addDepartment(new Department("DEPT002", "Human Resources", "HR", "Sarah Johnson"));
        addDepartment(new Department("DEPT003", "Sales", "SALES", "Mike Wilson"));
        addDepartment(new Department("DEPT004", "Finance", "FIN", "Emma Davis"));
        addDepartment(new Department("DEPT005", "Operations", "OPS", "David Brown"));
    }

    /**
     * Add new department
     * @param department Department to add
     */
    public void addDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }

        if (departments.containsKey(department.getDeptId())) {
            throw new DepartmentException(department.getDeptName(), "Already exists");
        }

        departments.put(department.getDeptId(), department);
    }

    /**
     * Get department by ID
     * @param deptId Department ID
     * @return Department object
     */
    public Department getDepartmentById(String deptId) {
        if (!departments.containsKey(deptId)) {
            throw new DepartmentException("Department ID: " + deptId, "Not found");
        }
        return departments.get(deptId);
    }

    /**
     * Get department by name
     * @param deptName Department name
     * @return Department object
     */
    public Department getDepartmentByName(String deptName) {
        for (Department dept : departments.values()) {
            if (dept.getDeptName().equalsIgnoreCase(deptName)) {
                return dept;
            }
        }
        throw new DepartmentException(deptName, "Not found");
    }

    /**
     * Update existing department
     * @param department Department to update
     */
    public void updateDepartment(Department department) {
        if (department == null) {
            throw new IllegalArgumentException("Department cannot be null");
        }

        if (!departments.containsKey(department.getDeptId())) {
            throw new DepartmentException(department.getDeptName(), "Not found");
        }

        departments.put(department.getDeptId(), department);
    }

    /**
     * Delete department
     * @param deptId Department ID
     */
    public void deleteDepartment(String deptId) {
        if (!departments.containsKey(deptId)) {
            throw new DepartmentException("Department ID: " + deptId, "Not found");
        }
        departments.remove(deptId);
    }

    /**
     * Get all departments
     * @return List of all departments
     */
    public List<Department> getAllDepartments() {
        return new ArrayList<Department>(departments.values());
    }

    /**
     * Check if department exists
     * @param deptId Department ID
     * @return true if exists, false otherwise
     */
    public boolean departmentExists(String deptId) {
        return departments.containsKey(deptId);
    }

    /**
     * Get total department count
     * @return Department count
     */
    public int getTotalDepartmentCount() {
        return departments.size();
    }
}

