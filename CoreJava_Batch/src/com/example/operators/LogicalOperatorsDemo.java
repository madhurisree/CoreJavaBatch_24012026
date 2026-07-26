package com.example.operators;

public class LogicalOperatorsDemo {
    public static void main(String[] args) {
        boolean isAuthenticated = true;
        boolean hasRoleAdmin = false;

        // && (AND): both checks must pass to allow dashboard access
        if (isAuthenticated && hasRoleAdmin) {
            System.out.println("Open admin dashboard");
        } else {
            System.out.println("Redirect to support");
        }

        boolean hasCard = true;
        boolean hasUPI = false;

        // || (OR): accept any available payment method
        if (hasCard || hasUPI) {
            System.out.println("Proceed to payment");
        } else {
            System.out.println("Ask user to add a payment method");
        }

        boolean isMaintenanceWindow = false;

        // ! (NOT): invert to allow traffic when not in maintenance
        if (!isMaintenanceWindow) {
            System.out.println("Serve requests normally");
        } else {
            System.out.println("Return 503 Service Unavailable");
        }
    }
}
