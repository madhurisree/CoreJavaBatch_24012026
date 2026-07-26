package com.example.polymorphism.methodoverriding;

public class NotificationMain {
    public static void main(String[] args) {
        NotificationService notificationService = new EmailNotification();
        notificationService.sendNotification("Hello via Email!");
        notificationService = new WhatsappNotification();
        notificationService.sendNotification("Hello via Whatsapp!");

    }
}
