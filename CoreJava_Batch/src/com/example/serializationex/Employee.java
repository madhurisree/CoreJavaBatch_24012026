package com.example.serializationex;

import java.io.FileOutputStream;
import java.io.Serializable;

public class Employee implements Serializable {
    int id;
    String name;
    transient Address address;
    static String companyName ;
    Employee(int id, String name, Address address, String companyName) {
        this.id = id;
        this.name = name;
        this.address = address;
        Employee.companyName = companyName;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + ", company="+ companyName +", Address " +address + '\'' +
                '}';
    }

}
