package com.example.datatypes;

public class PrimitivePracticeMethods {

    static void primitiveDemoMethods(){
        System.out.println("==========PRIMITIVE DATATYPES===========");
        byte b=127;
        short s = 32000;
        int i = 2147483647;
        long l = 9876543210L;
        float f = 36.5f;
        double d = 12345.6789;
        char c = 'A';
        boolean flag = true;

        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("char: " + c);
        System.out.println("boolean: " + flag);

    }
    static void showOverflowProblem(){
        byte b= 127;
        int i= 2147483647;
        b++;
        i++;
        System.out.println("byte overflow (127 + 1): " + b);
        System.out.println("int overflow (2147483647 + 1): " + i);

    }
    static void showOverflowSolution(){
        System.out.println("\n===== OVERFLOW SOLUTION =====");
        try{
            int safe = Math.addExact(2147483647,1);
            System.out.println("Safe result: " + safe);
        }catch(ArithmeticException e){
            System.out.println("Overflow detected using Math.addExact()");

        }
    }


    public static void main(String[] args){
        //primitiveDemoMethods();
        //showOverflowProblem();
        showOverflowSolution();
       // int a =20,30,40;
        int b=20;
        String str = "My name is Sreenivas";

       // byte c =130;

        float f= 5.6789087654f;
        System.out.println(f);
        double d = 5.6789045678903456;
        System.out.println(d);

    }
}
