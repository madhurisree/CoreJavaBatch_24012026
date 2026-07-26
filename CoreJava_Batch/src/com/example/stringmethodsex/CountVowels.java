package com.example.stringmethodsex;

public class CountVowels {
    public static void main(String[] args) {
        String str = "Hello World";
        int vowelCount = countVowels(str);
        System.out.println("Number of vowels in \"" + str + "\": " + vowelCount);
    }

    private static int countVowels(String str) {
        int count = 0;
        String vowels = "AEIOUaeiou"; //both uppercase and lowercase vowels
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o')
            if (vowels.indexOf(ch) != -1) { //check if the character is a vowel
                count++;
            }
        }
        return count;
    }

}
