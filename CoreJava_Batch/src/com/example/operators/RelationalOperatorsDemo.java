package com.example.operators;

public class RelationalOperatorsDemo {
    public static void main(String[] args) {
        int statusCode = 200;        // Typical API response code
        int expectedSuccess = 200;   // Contract says 200 means success

        // == (Equal): does the actual response match what the client expects?
        if (statusCode == expectedSuccess) {
            System.out.println("Request succeeded (status == 200)");
        }

        // != (Not equal): reject only the forbidden case, allow the rest
        if (statusCode != 403) {
            System.out.println("Not forbidden, continue processing");
        }

        int requestsPerMinute = 120;
        int rateLimit = 100;

        // > (Greater): flag traffic that is over the configured limit
        if (requestsPerMinute > rateLimit) {
            System.out.println("Throttle user: limit exceeded");
        }

        int responseTimeMs = 180;
        int slaMs = 250;

        // < (Less): fast enough to meet the service level agreement
        if (responseTimeMs < slaMs) {
            System.out.println("Response within SLA");
        }

        int age = 18;
        int minAge = 18;
        int maxAge = 60;

        // >= and <= (Greater/Equal, Less/Equal): validate inclusive age range
        if (age >= minAge && age <= maxAge) {
            System.out.println("Age accepted for registration");
        } else {
            System.out.println("Age not accepted");
        }
    }
}
