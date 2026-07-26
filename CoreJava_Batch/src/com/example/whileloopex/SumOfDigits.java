package com.example.whileloopex;

public class SumOfDigits {
    public static void main(String[] args) {
        //123
        //sum =1+2+3=6
        int num=123;
        int sum=0;
        while(num!=0){
            int digit=num%10;
            //3
            //sum =0+3 =3
            //123/10 =12
            //12%10 =2
            //3+2 =5
            //12/10=1
            // 1+5=6

            sum=sum+digit;
            num=num/10;
        }
        System.out.println(sum);
    }
}
