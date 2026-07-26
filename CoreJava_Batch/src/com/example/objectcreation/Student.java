package com.example.objectcreation;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public class Student extends Object{
    static int y =20;
    int id; //state
    String name; //state
    void study(){ //behaviour
        System.out.println(name + "is studing ");
    }
    public Student(){
        System.out.println("It is a constructor");
    }

    public static void main(String[] args) throws InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException, CloneNotSupportedException, IOException, ClassNotFoundException {
//        Student student = new Student(); //each object has its own state and behaviour
//        Student student1 = new Student();
//        student1.id = 20;
//        student1.name = "Tulasi";
//        student1.study();
//
//        Object obeject = new Object();
//         Student s1 = new Student();
//        Student student = Student.class.newInstance();
//        Constructor<Student> constructor = Student.class.getConstructor();
//        constructor.newInstance();
//
//        Student student123 = new Student();
//        Student s2 = (Student) s1.clone();
//
//        ObjectInputStream in = new ObjectInputStream(new FileInputStream("data.ser"));
//        Student s3 = (Student) in.readObject();
//
//        Class<?> cls = Class.forName("Car");
//        Student c1 = (Student)cls.getDeclaredConstructor().newInstance();

        Student s1; // refrence creation //it is storing in stack memory // and it is not allocation the meory in heam

        s1 = new Student(); //object creation

        Student s2= new Student();
        Student s3 =s2;

       // s2 and s3 memory stack address are same and poniting to same object



    }
}
