package com.example.exceptionex;

public class ExamplePrivateMethodexception {
    public static void main(String[] args) throws Exception {
        //try {
            ExamplePrivateMethodexception example = new ExamplePrivateMethodexception();
            example.callPrivateMethod();
       // } catch (Exception e) {
            //System.out.println("Caught an exception: " + e.getMessage());
     //   }
    }

    private void callPrivateMethod() throws Exception {
        throw new Exception("This is a custom exception from a private method");
    }
}
