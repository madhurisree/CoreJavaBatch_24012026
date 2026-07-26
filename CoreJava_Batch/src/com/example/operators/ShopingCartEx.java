package com.example.operators;

public class ShopingCartEx {
    public static void main(String[] args) {
        System.out.println("\n=========SHOPING CART=============");
        int quantity =3;
        double price=499.90;
        double total = quantity * price;
        double discount = (total*10/100);
        double finalAmount=(total-discount);
        System.out.println("Total : "+total);
        System.out.println("Discount : "+discount);
        System.out.println("Final Amount : "+finalAmount);
        //remainder
        int reminder=10%3;
        System.out.println(reminder);
        double division =10/3;
        System.out.println(division);
    }
}
