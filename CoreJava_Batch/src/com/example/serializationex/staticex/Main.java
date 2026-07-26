package com.example.serializationex.staticex;

import java.io.*;

public class Main {
    public static void main(String[] args) {
        Student.setSchoolName("ABC High School");
        System.out.println("Value of static variable: " + Student.getSchoolName());
        Student student = new Student(1, "John");
        File file = new File("student.ser");
        try(FileOutputStream fos= new FileOutputStream(file)){
            System.out.println("Student object created: " + student);
            System.out.println("Value of static variable after creating student: " + Student.getSchoolName());
            ObjectOutputStream oos= new ObjectOutputStream(fos);
            oos.writeObject(student);
            System.out.println("Student object serialized successfully.");
            Student.setSchoolName("DEF High School");
            student.id=102;

            System.out.println("Value of static variable after serialization: " + Student.getSchoolName());
            System.out.println("Note: Static variables are not serialized, so their value remains unchanged after serialization.");
            System.out.println("Value of static variable after serialization: " + Student.getSchoolName());
            System.out.println("Static variable value is not affected by serialization, it retains its value across all instances of the class.");
            System.out.println("=================================Starting Deserialization=================================");
            try(FileInputStream fis= new FileInputStream(file)){
                ObjectInputStream ois= new ObjectInputStream(fis);
                Student deserializedStudent = (Student) ois.readObject();
                System.out.println("Deserialized Student object: " + deserializedStudent);
                System.out.println("Value of static variable after deserialization: " + Student.getSchoolName());
            }
        }catch(Exception e) {
            System.out.println("An error occurred: " + e.getMessage());
        }

    }
}
