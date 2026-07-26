package com.example.serializationex.serialversionuid;

import java.io.Serializable;

public class Employ implements Serializable {
    private static final long serialVersionUID = 7727463704296412787L;
    int id;
    String name;
    String department;

    public Employ(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return "Employ{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                '}';
    }

}
