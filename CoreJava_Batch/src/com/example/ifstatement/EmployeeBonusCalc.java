package com.example.ifstatement;

import java.util.Scanner;

public class EmployeeBonusCalc {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the employee's performance rating (1-5): ");
        int rating = input.nextInt();
        input.nextLine();
        if(rating == 1){
            System.out.println("No bonus awarded.");
        } else if(rating == 2){
            System.out.println("Bonus awarded: $500");
        } else if(rating == 3){
            System.out.println("Bonus awarded: $1000");
        } else if(rating == 4){
            System.out.println("Bonus awarded: $1500");
        } else if(rating == 5){
            System.out.println("Bonus awarded: $2000");
        } else {
            System.out.println("Invalid rating. Please enter a number between 1 and 5.");
        }
    }
}
