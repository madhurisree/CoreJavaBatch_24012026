package com.example.employeemanagementsystem.model;

import com.example.employeemanagementsystem.util.ValidationUtil;

/**
 * Department model class - Demonstrates Encapsulation
 * Represents a department in the organization
 */
public class Department {

    // Private fields - Encapsulation
    private String deptId;
    private String deptName;
    private String deptCode;
    private String manager;
    private int employeeCount;

    // Constructor
    public Department(String deptId, String deptName, String deptCode, String manager) {
        setDeptId(deptId);
        setDeptName(deptName);
        setDeptCode(deptCode);
        setManager(manager);
        this.employeeCount = 0;
    }

    // Getters and Setters with validation

    public String getDeptId() {
        return deptId;
    }

    public void setDeptId(String deptId) {
        ValidationUtil.validateId(deptId);
        this.deptId = deptId;
    }

    public String getDeptName() {
        return deptName;
    }

    public void setDeptName(String deptName) {
        ValidationUtil.validateDepartmentName(deptName);
        this.deptName = deptName;
    }

    public String getDeptCode() {
        return deptCode;
    }

    public void setDeptCode(String deptCode) {
        ValidationUtil.validateNotEmpty(deptCode, "Department Code");
        this.deptCode = deptCode.toUpperCase();
    }

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        ValidationUtil.validateNotEmpty(manager, "Manager");
        this.manager = manager;
    }

    public int getEmployeeCount() {
        return employeeCount;
    }

    public void setEmployeeCount(int employeeCount) {
        if (employeeCount < 0) {
            throw new IllegalArgumentException("Employee count cannot be negative");
        }
        this.employeeCount = employeeCount;
    }

    public void incrementEmployeeCount() {
        this.employeeCount++;
    }

    public void decrementEmployeeCount() {
        if (this.employeeCount > 0) {
            this.employeeCount--;
        }
    }

    @Override
    public String toString() {
        return "Department{" +
                "deptId='" + deptId + '\'' +
                ", deptName='" + deptName + '\'' +
                ", deptCode='" + deptCode + '\'' +
                ", manager='" + manager + '\'' +
                ", employeeCount=" + employeeCount +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Department dept = (Department) obj;
        return deptId.equals(dept.deptId);
    }

    @Override
    public int hashCode() {
        return deptId.hashCode();
    }
}

