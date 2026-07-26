package com.example.whileloopex;

public class FactorialProg {
    public static void main(String[] args) {
        //5! = 5*4*3*2*1=120
        int num =5;
        int factorial = 1;
        while(num!=0){
            factorial = factorial * num; //1*5=5
            //5
            //5*4=20
            //20
            //20*3=60
            //60
            //60*2=120
            //120
            //120*1=120

            num = num - 1;
        }
        System.out.println(factorial);

    }
}
