package com.example.java1_5features;

import com.example.inheritenceex.multipleinheritence.C;

import java.lang.annotation.Annotation;

@CustomAnnotations(value = "Sreeni")
public class MyAnnotationTest {
    public static void main(String[] args) {
        Class<MyAnnotationTest> clazz = MyAnnotationTest.class;
        CustomAnnotations annotation = clazz.getAnnotation(CustomAnnotations.class);
            //String value = annotation.value();
            System.out.println("Annotation value: " + annotation.value());



    }
}
