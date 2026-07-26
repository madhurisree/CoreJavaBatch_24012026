package com.example.typecasting;

public class Typecasting {

    public static void implicitCasting(){
        System.out.println("\n=========Implicit Type Casting (safe)=========");
        int quantity = 3;
        double price = 199.99;
        double totalAmount=quantity * price;
        System.out.println("Total Bill : "+totalAmount);

    }
    public static void expliitCasting(){
        System.out.println("\n===============EXPLICIT CASTING========");
        double price = 199.99;
        int rounded =(int)price;
        System.out.println("Total Price rounded value  : "+rounded);
    }
    public static void datalossproblem(){
        System.out.println("\n==================DATA LOSS PROBLEM============");
        long salary = 5000000000L;
        if(salary <= Integer.MIN_VALUE && salary >= Integer.MAX_VALUE){
            int lossSalary =(int)salary;
            System.out.println("Loss Salary  : "+lossSalary);
        }
        System.out.println("No print salary");

    }


    public static void main(String[] args) {
        implicitCasting();
        expliitCasting();
        datalossproblem();
    }
}
