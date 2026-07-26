package com.example.collectionsexample;

import java.util.*;

public class DuplicatesemoveFomList {


    public static void main(String[] args) {
       // List<String> emails = Arrays.asList("a@gmail.com","b@gmail.com","c@gmail.com","a@gmail.com"); //what is asList and asArrayList
        List<String> emails = new ArrayList<>();
        emails.add("a@gmail.com");
        emails.add("b@gmail.com");
        emails.add("c@gmail.com");
        emails.add("a@gmail.com");
        System.out.println("Before removing duplicates: " + emails);
        Set<String> duplicates = new HashSet<>(emails);
        System.out.println("After removing duplicates: " + duplicates);


    }
}
