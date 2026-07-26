package com.example.jafeaturesva1_7_;

public class StringSwitchDemo {
    public static void main(String[] args) {
        String day = "MONDAY";
        switch (day){
            case "MONDAY":
                System.out.println("Strat of week");
                break;
                case "SUNDAY":
                    System.out.println("Holiday");
                    break;
            default:
                System.out.println("Not a valid day");
        }
    }
}
