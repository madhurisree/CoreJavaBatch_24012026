package com.example.customclassloader;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Driver {
    public static void main(String[] args) throws ClassNotFoundException, NoSuchMethodException, InvocationTargetException, InstantiationException, IllegalAccessException {
        CustomClassLoader customClassLoader = new CustomClassLoader("E:\\Varshini_learning_Videos\\CoreJava_Programmes_24012026\\CoreJava_Batch\\src");
        System.out.println("custom class loader : " + customClassLoader);

        Class<?> clazz = customClassLoader.loadClass("com.example.customclassloader.Hello");
        Object object = clazz.getDeclaredConstructor().newInstance();

        clazz.getMethod("sayhello").invoke(object);

        Method mainmethod = clazz.getMethod("main", String[].class);//it is loaded main method of hello lass
        System.out.println("Invoking main method hello.main()");

        mainmethod.invoke(null, (Object) new String[]{});


        System.out.println("loaded by : " + clazz.getClassLoader());

    }
}
