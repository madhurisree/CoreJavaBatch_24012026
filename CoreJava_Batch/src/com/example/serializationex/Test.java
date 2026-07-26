package com.example.serializationex;

import java.io.*;

public class Test {
    public static void main(String[] args) throws FileNotFoundException {
        Address address = new Address(123, "Shivalayam");
        //satic variable will not be serialized, so it will not be part of the serialized object

        Employee emp = new Employee(101, "Sreeni",address,"HCL");
        System.out.println(emp);

        File file = new File("employee.ser");
        try(FileOutputStream fos = new FileOutputStream(file) ) {
            ObjectOutputStream oos = new ObjectOutputStream(fos);
            oos.writeObject(emp);
            System.out.println("Employee object serialized successfully.");


            Employee.companyName = "TCS"; // Changing the static variable after serialization
            emp.id=102; // Changing the instance variable after serialization
            System.out.println("Deserializing the Employee object...");
            try(FileInputStream fis = new FileInputStream(file)) {
                ObjectInputStream ois = new ObjectInputStream(fis);
                Employee deserializedEmp = (Employee) ois.readObject();
                System.out.println("Deserialized Employee: " + deserializedEmp);
            } catch (IOException | ClassNotFoundException e) {
                throw new RuntimeException(e);
            }

        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }
}
