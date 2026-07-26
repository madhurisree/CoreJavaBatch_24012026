package com.example.scannerex;

import java.util.Scanner;

public class ScannerLeakDemo {

    public static void main(String[] args) {

        for(int i = 1; i <= 5; i++) {

            Scanner sc = new Scanner(System.in); // NEW scanner every loop

            System.out.print("Enter number: ");
            int num = sc.nextInt();

            System.out.println("You entered: " + num);
        }
    }
}