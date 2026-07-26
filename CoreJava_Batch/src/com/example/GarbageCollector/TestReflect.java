package com.example.GarbageCollector;

import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class TestReflect {

    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException,
            InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchFieldException {
        //method 1 reflection concept
        Class<?> c = EmployeeReflection.class;
        System.out.println(c.getName());

        //Method2
        EmployeeReflection e = new EmployeeReflection();
        Class c1 = e.getClass();
        System.out.println(c1.getName());

        //method3
        Class c2 = Class.forName("com.example.GarbageCollector.EmployeeReflection");
        System.out.println(c2.getName());

        //Getting methods
        Method[] methods=c.getDeclaredMethods();
        for (Method m:methods){
            System.out.println(m.getName());
        }

        //getting fileds
        Field[] fileds = c.getDeclaredFields();
        for (Field f:fileds){
            System.out.println(f.getName());
        }

        //creating objects dynamically
        Class<?> objectCreation = Class.forName("com.example.GarbageCollector.EmployeeReflection");
        Object obj=c.getDeclaredConstructor().newInstance();
        System.out.println(obj.getClass().getName());
        System.out.println(obj);

        //Invoking method dynamically
        Method m=c.getMethod("display");
        m.invoke(obj);


        //Accessing private fileds
        Field f= c.getDeclaredField("id");
        f.setAccessible(true);
        f.set(obj,101);
        System.out.println(f.get(obj));







    }
}
