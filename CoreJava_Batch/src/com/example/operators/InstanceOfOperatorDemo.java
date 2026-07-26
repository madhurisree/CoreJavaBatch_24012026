package com.example.operators;

public class InstanceOfOperatorDemo {
    public static void main(String[] args) {
        //Object payload = "user-token"; // could be any object from an API request
        Object payload = 45;
        // instanceof: check the runtime type before casting/handling
        if (payload instanceof String) {
            String token = (String) payload;
            System.out.println("Got String token: " + token);
        } else if (payload instanceof Integer) {
            Integer id = (Integer) payload;
            System.out.println("Got numeric id: " + id);
        } else {
            System.out.println("Unknown payload type");
        }
    }
}
