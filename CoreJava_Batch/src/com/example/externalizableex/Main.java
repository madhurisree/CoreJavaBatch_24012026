package com.example.externalizableex;

import java.io.File;

public class Main {

    public static void main(String[] args) {
        Employee employee = new Employee(101,"Sreeni", 50000.0);
        File file = new File("employee.ser");
        // Serialize the employee object
        try (java.io.FileOutputStream fos = new java.io.FileOutputStream(file);
             java.io.ObjectOutputStream oos = new java.io.ObjectOutputStream(fos)) {
            oos.writeObject(employee);
            System.out.println("Employee object serialized successfully.");
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }

        // Deserialize the employee object
        try (java.io.FileInputStream fis = new java.io.FileInputStream(file);
             java.io.ObjectInputStream ois = new java.io.ObjectInputStream(fis)) {
            Employee deserializedEmployee = (Employee) ois.readObject();
            System.out.println("Deserialized Employee: " + deserializedEmployee);
        } catch (java.io.IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
