package com.example.whileloopex;

import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        //12345
        //5digits
        Scanner input = new Scanner(System.in);
        int number = input.nextInt();
        int count = 0;
        while(number!=0){
            //int digit = number % 10;
            number = number / 10;
            count++;

        }
        System.out.println(count);
    }
}
