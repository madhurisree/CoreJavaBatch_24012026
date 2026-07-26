package com.example.callbyvalueandreference;

class Car{
    String carName;
    float milage;
    int price;
}
public class RefrenceDemo {
    public static void main(String[] args) {
        Car c=new Car();
        c.carName="BMW";
        c.milage =67f;
        c.price = 75;
        System.out.println(c.carName);
        System.out.println(c.milage);
        System.out.println(c.price);
        Car b = new Car();
        //b=c;
        System.out.println(b.carName);
        System.out.println(b.milage);
        System.out.println(b.price);
        b.carName="TATA";
        b.milage =45f;
        b.price = 20;

        System.out.println(b.carName);
        System.out.println(b.milage);
        System.out.println(b.price);

        System.out.println(c.carName);
        System.out.println(c.milage);
        System.out.println(c.price);

    }
}
