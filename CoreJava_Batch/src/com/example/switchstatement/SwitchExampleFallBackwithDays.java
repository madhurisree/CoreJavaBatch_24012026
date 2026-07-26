package com.example.switchstatement;

public class SwitchExampleFallBackwithDays {
    public static void main(String[] args) {
        String day = "Saturday";

        switch (day) {
            case "Monday":
                System.out.println("It's Monday, start of the week!");
                break;
            case "Tuesday":
                System.out.println("It's Tuesday, keep going!");
                break;
            case "Wednesday":
                System.out.println("It's Wednesday, halfway there!");
                break;
            case "Thursday":
                System.out.println("It's Thursday, almost the weekend!");
                break;
            case "Friday":
                System.out.println("It's Friday, last day of the workweek!");
                break;
            case "Saturday":
            case "Sunday":
                System.out.println("It's the weekend, time to relax!");
                break;
            default:
                System.out.println("Invalid day: " + day);
        }
    }
}
