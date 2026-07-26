package com.example.serializationex.serialversionuid;

import com.example.classexample.com.example.classexample.F;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;

public class DeseializationDemo {
    public static void main(String[] args) throws FileNotFoundException {
       try(FileInputStream fis = new FileInputStream("emp.ser")) {
              ObjectInputStream ois = new ObjectInputStream(fis);
                Employ emp = (Employ) ois.readObject();
           System.out.println("Employee ID: " + emp.getId());
           System.out.println("Employee Name: " + emp.getName());
           System.out.println("Employee Name: " + emp.getDepartment());
       } catch (IOException | ClassNotFoundException e) {
           throw new RuntimeException(e);
       }
    }
}
