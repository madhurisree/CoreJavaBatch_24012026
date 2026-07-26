package com.example.operators;

public class AgeValidationApiEx {
    public static void main(String[] args) {
        int age =18;

        if((age >=18 && age <=60) || age == 25 ){
            System.out.println("Eligible for registration");
        }else{
            System.out.println("Not eligible");
        }
    }

}
