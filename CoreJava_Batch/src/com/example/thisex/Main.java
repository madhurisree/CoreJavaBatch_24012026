package com.example.thisex;

public class Main {
    public static void main(String[] args) {
        AuditService auditService = new AuditService();
        User p1 = new User("Sreenu");
        p1.sendForAudit(auditService);
    }
}
