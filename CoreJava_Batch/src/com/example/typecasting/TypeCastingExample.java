package com.example.typecasting;

import java.math.BigDecimal;

public class TypeCastingExample {

    public static void implicitCasting(){
        System.out.println("\n==========IMPLICIT TYPECASTING================");
        int quantity =3;
        double price =199.99;
        double totalAmount = quantity*price;
        System.out.println("TOTAL AMOUNT  "+ totalAmount);
    }
    public static void explicitTypeCasting(){
        System.out.println("\n==============EXPLICIT TYPE CASTING=============");
        double price = 199.99;
        int quantity = 3;
        int roundedPrice= (int)(price*quantity);
        System.out.println("TOTAL ROUNDED PRICE  : "+roundedPrice);
    }
    public static void dataLossProblem(){
        System.out.println("\n============DATA LOSS PROBLEM============");
        long salary = 5000000000L;
        int lossSalary = (int)salary;
        System.out.println("LOSS SALARY : "+lossSalary);

    }
    public static void safeCasting(){
        System.out.println("\n============SAFE THE DATA================");
        long salary = 5000000000L;
        if(salary <= Integer.MAX_VALUE && salary >= Integer.MIN_VALUE){
            int safeSalry =(int)salary;
            System.out.println("SAFE SALARY  "+safeSalry);
        }
        System.out.println("Loss Salary");
    }

    public static void productionUseCases(){
        System.out.println("\n========Production Use Cases==========");
        //Pagination
        long totalrecords = 120;
        int pageSize = (int)totalrecords;
        System.out.println("Page Size  :" +pageSize);

        //OTP Generation
        System.out.println("\n========OTP Generation==========");
        double random = Math.random() * 10000;
        int otp =(int) random;
        System.out.println("OTP  : "+otp);

        System.out.println("\n===========File Size========");
        int kb =512;
        long bytes = kb * 1024;
        System.out.println("File Size in Bytes : "+bytes);

        //Billing information
        double amount = 10.1+10.2;
        System.out.println("Double Billing(wrong) "+amount);

        BigDecimal correct = new BigDecimal("10.1").add(new BigDecimal("10.2"));
        System.out.println("Big Decimal Billing Correct : "+correct);
    }

    public static void main(String[] args) {
        implicitCasting();
        explicitTypeCasting();
        dataLossProblem();
        safeCasting();
        productionUseCases();
    }
}
