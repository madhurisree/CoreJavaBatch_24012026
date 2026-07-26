package com.example.polymorphism.methodoverriding;

public class EmailNotification extends NotificationService{
    @Override
    void sendNotification(String message) {
        System.out.println("Sending email notification: " + message);
    }
}
