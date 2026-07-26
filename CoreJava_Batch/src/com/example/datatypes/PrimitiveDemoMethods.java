package com.example.datatypes;

import java.math.BigDecimal;

public class PrimitiveDemoMethods {

    //primitive data types
    static void showPrimitiveDataTypes(){
        System.out.println("=======PRIMITIVE DATATYPE======");
        byte b = 127;
        short s =32000;
        int i= 2147483647;
        long l = 9876543210L;
        float f= 36.5f;
        double d=1234.6749;
        boolean flag = true;

        System.out.println("byte: " + b);
        System.out.println("short: " + s);
        System.out.println("int: " + i);
        System.out.println("long: " + l);
        System.out.println("float: " + f);
        System.out.println("double: " + d);
        System.out.println("flag: " + flag);

    }
     //overflow error
    static void showOverFlowError(){
        System.out.println("=======OVERFLOW PROBLEM========");
        byte b =127;
        int i = 2147483647;
        b=(byte)(127+2);
        //b++;
        i++;

        System.out.println("byte over flow error(127+1) : "+b);
        System.out.println("byte over flow error(2147483647+1) : "+i);
    }
    //overflow error
    static void showUnderFlowError(){
        System.out.println("=======UNDERFLOW PROBLEM========");
        byte b =-128;
        int i = -2147483648;
       // b=(byte)(127+2);
        b--;
        i--;

        System.out.println("byte under flow error(-128-1) : "+b);
        System.out.println("byte under flow error(-2147483648-1) : "+i);
    }

    static void showOverFlowSolution(){
        System.out.println("=======OVERFLOW Solution========");
          try{
              int safe = Math.addExact(2147483647,1);
              System.out.println("Safe result "+safe);
          }catch(ArithmeticException e){
              System.out.println("Over Flow error");
          }


    }
    static void showlowerFlowSolution(){
        System.out.println("=======OVERFLOW Solution========");
        try{
            int safe = Math.subtractExact(-2147483648,-1);
            System.out.println("Safe result "+safe);
        }catch(ArithmeticException e){
            System.out.println("Lower Flow error");
        }
    }
    // 6. Decimal Precision Problem
    static void showDecimalProblem() {

        System.out.println("\n===== DECIMAL PRECISION PROBLEM =====");

        double x = 0.1;
        double y = 0.2;
        System.out.println("double 0.1 + 0.2 = " + (x + y));

        float fx = 0.1f;
        float fy = 0.2f;
        System.out.println("float 0.1 + 0.2 = " + (fx + fy));
    }

    // 7. Decimal Precision Solution
    static void showDecimalSolution() {

        System.out.println("\n===== DECIMAL PRECISION SOLUTION =====");

        BigDecimal a = new BigDecimal("0.1");
        BigDecimal b = new BigDecimal("0.2");

        BigDecimal result = a.add(b);
        System.out.println("BigDecimal 0.1 + 0.2 = " + result);
    }


    public static void main(String[] args){
        showPrimitiveDataTypes();
        showOverFlowError();
        showUnderFlowError();
        showOverFlowSolution();
        showlowerFlowSolution();
        showDecimalProblem();
        showDecimalSolution();
        showPrecisionLoss();
    }
    // 8. Precision Loss Example
    static void showPrecisionLoss() {

        System.out.println("\n===== PRECISION LOSS =====");

        float bigFloat = 10.123456789f;
        double bigDouble = 10.123456789;

        System.out.println("float precision: " + bigFloat);
        System.out.println("double precision: " + bigDouble);
    }

}
