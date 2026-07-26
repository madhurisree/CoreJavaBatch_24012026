package com.example.stringmethodsex;

public class ReverseString {
    public static void main(String[] args) {
        String str = "Hello World";
        //output: dlroW olleH
        String reversedStr = reverseString(str);
        System.out.println("Original String: " + str);
        System.out.println("Reversed String: " + reversedStr);
    }

    private static String reverseString(String str) {
       String reversed = ""; //it is used to store the reversed string and which is empty at the beginning
         for(int i = str.length() - 1; i >= 0; i--){
                reversed += str.charAt(i);
         }
            return reversed;
    }
}
