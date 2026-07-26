package com.example.thisex;

public class User {
    String name;
    public User(String name){
        this.name=name;
    }
    public String getName() {
        return name;
    }
    void sendForAudit(AuditService auditService){
        auditService.log(this);
    }

}
