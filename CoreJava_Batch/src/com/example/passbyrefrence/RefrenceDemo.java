package com.example.passbyrefrence;

class Car{
    String carName;
    float mileage;
    int price;
}
public class RefrenceDemo {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.carName = "BMW";
        car1.mileage = 200f;
        car1.price = 75;
        System.out.println("\n========CAR1==========");
        System.out.println(car1.carName);
        System.out.println(car1.mileage);
        System.out.println(car1.price);

        Car car2;
        car2 = car1;
        System.out.println("\n========CAR2==========");
        System.out.println(car2.carName);
        System.out.println(car2.mileage);
        System.out.println(car2.price);

        car2.carName = "TATA";
        car2.mileage = 100f;
        car2.price = 25;
        System.out.println("\n========CAR2==========");
        System.out.println(car2.carName);
        System.out.println(car2.mileage);
        System.out.println(car2.price);
        System.out.println("\n========CAR1==========");
        System.out.println(car1.carName);
        System.out.println(car1.mileage);
        System.out.println(car1.price);

        Car car3 = new Car();
        car3.carName = "TAYOTA";
        car3.mileage = 150f;
        car3.price = 45;

        System.out.println("\n========CAR1==========");
        System.out.println(car1.carName);
        System.out.println(car1.mileage);
        System.out.println(car1.price);

        System.out.println("\n========CAR2==========");
        System.out.println(car2.carName);
        System.out.println(car2.mileage);
        System.out.println(car2.price);

        System.out.println("\n========CAR3==========");
        System.out.println(car3.carName);
        System.out.println(car3.mileage);
        System.out.println(car3.price);


    }
}
