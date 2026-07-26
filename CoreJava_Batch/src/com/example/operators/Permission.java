package com.example.operators;

public class Permission {

    static final int READ = 1;    // 001
    static final int WRITE = 2;   // 010
    static final int DELETE = 4;  // 100

    public static void main(String[] args) {

        int userPermission = READ | WRITE;

        if((userPermission & WRITE) != 0){
            System.out.println("User can edit");
        }

        String str =new String("Sreenu");
        if(str instanceof Object){
            System.out.println("String belongs to object class");
        }
        System.out.println(1);
    }
}