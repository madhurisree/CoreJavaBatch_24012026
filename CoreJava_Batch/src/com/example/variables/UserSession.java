package com.example.variables;

public class UserSession {

    public static int counter;
    static{
        counter++;
       //System.out.println(counter);
    }
//    public UserSession(){
//        counter++;
//        System.out.println(counter);
//    }
//    public void decreaseCounter(){
//        counter--;
//    }
//    public static int getActiveUsers() {
//        return counter;
//    }
    public static void main(String[] args){
        UserSession session = new UserSession();
        new UserSession();
        new UserSession();
        int counter1 = UserSession.counter;
        System.out.println(counter1);

    }
}
