package com.example.serializationex.serialversionuid;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SerializationDemo {
    public static void main(String[] args)  {
        // ceate an object of the class and serialize it
        Employ emp = new Employ(101,"Sreenu","Hyderabad");
        File file = new File("emp.ser");
        try(FileOutputStream fos= new FileOutputStream(file)){
            // serialize the object
           ObjectOutputStream oos= new ObjectOutputStream(fos);
           oos.writeObject(emp);
            System.out.println("Object serialized successfully.");

        }catch (Exception exception){
            exception.printStackTrace();
        }
    }
}
