package com.example.externalizableex;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;

public class Employee implements Externalizable {
   private  static final long serialVersionUID = 1L;
    private int id;
    private String name;
    private double salary;

    public Employee() {
        // No-arg constructor is required for Externalizable
    }
    public Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }


    @Override
    public void writeExternal(ObjectOutput out) throws IOException {
        System.out.println("Write External method called by JVM...");
        System.out.println("Writing Employee object to external output...");
        out.writeInt(id);
        out.writeUTF(name);
        //out.writeDouble(salary);
    }

    @Override
    public void readExternal(ObjectInput in) throws IOException, ClassNotFoundException {
        System.out.println("Read External method called by JVM...");
        System.out.println("Reading Employee object from external input...");
        this.id = in.readInt();
        this.name = in.readUTF();
        //this.salary = in.readDouble();
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                '}';
    }
}
