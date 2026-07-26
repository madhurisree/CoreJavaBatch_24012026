package com.example.thisex;

public class AuditService {
    public void log(User user){
        System.out.println("User "+user.getName()+" logged in at "+System.currentTimeMillis());
    }
}
