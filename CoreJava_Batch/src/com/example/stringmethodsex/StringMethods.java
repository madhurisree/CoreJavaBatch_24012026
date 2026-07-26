package com.example.stringmethodsex;

public class StringMethods {
    public static void main(String[] args) {
        String str = "Hello, World!";
        System.out.println("Original String: " + str);

        // Length of the string
        System.out.println("Length: " + str.length());

        // Convert to uppercase
        System.out.println("Uppercase: " + str.toUpperCase());

        // Convert to lowercase
        System.out.println("Lowercase: " + str.toLowerCase());

        // Substring
        System.out.println("Substring (0, 5): " + str.substring(0,5));
//
//        // Replace characters
        System.out.println("Replace 'o' with 'x': " + str.replace('o', 'x'));
//
        // Check if string contains a substring
        System.out.println("Contains 'World': " + str.contains("World"));
//
//        // Split the string
        String[] parts = str.split(", ");
        System.out.println("Split by ', ': " + java.util.Arrays.toString(parts));

        // Trim whitespace
        String strWithWhitespace = "   Hello, World!   ";
        System.out.println("Trimmed String: '" + strWithWhitespace.trim() + "'");
        // charAt
        System.out.println("Character at index 7: " + str.charAt(7));
        //equals
        String str2 = "Hello, World! Java";
        System.out.println("str equals str2: " + str.equals(str2));

        //equalsignorecase
        String str3 = "hello, world!";
        System.out.println("str equalsIgnoreCase str3: " + str.equalsIgnoreCase(str3));
        //concat
        String str4 = " Welcome to Java.";
        System.out.println("Concatenated String: " + str.concat(str4));
        //indeof
        System.out.println("Index of 'World': " + str.indexOf("World"));
        //chararray
        char[] charArray = str.toCharArray();
        //[H, e, l, l, o, ,,  , W, o, r, l, d, !]
        System.out.println("Character Array: " + java.util.Arrays.toString(charArray));
    }
}
