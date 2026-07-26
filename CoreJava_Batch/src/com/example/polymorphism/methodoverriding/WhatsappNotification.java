package com.example.polymorphism.methodoverriding;

public class WhatsappNotification extends NotificationService {
    @Override
    void sendNotification(String message) {
        System.out.println("Sending WhatsApp notification: " + message);
    }
}
