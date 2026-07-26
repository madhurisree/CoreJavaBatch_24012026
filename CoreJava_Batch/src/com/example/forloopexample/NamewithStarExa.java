package com.example.forloopexample;

public class NamewithStarExa {
    public static void main(String[] args) {
//        String name = "John";
//        for (int i = 0; i < name.length(); i++) {
//            System.out.print(name.charAt(i) + "*");
//        }
        //print S letter with star
        int n=5;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i==1 || i ==n || i==(n/2)+1) {
                    System.out.print("*");
                } else if(i<(n/2)+1 && j==1) {
                    System.out.print("*");
                } else if(i>(n/2)+1 && j==n-2) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
