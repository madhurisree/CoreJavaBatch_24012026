package com.example.exceptionex;

import java.io.PrintWriter;
import java.io.StringWriter;

public class MultipleCatchBlockEx {
    public static void main(String[] args) {
        try{
            int arr[] = new int[5];
            arr[10] = 50; // This will throw ArrayIndexOutOfBoundsException
        }catch(ArrayIndexOutOfBoundsException e){
           // System.out.println("Caught ArrayIndexOutOfBoundsException: " + e.getMessage());
         //  e.printStackTrace();
           //System.out.println(e.toString());
           // System.out.println(e);

            StringWriter sw = new StringWriter();

            e.printStackTrace(new PrintWriter(sw));

            String error = sw.toString();

            System.out.println(error);



        }catch(ArithmeticException e){
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        }
        catch (Exception e){
            System.out.println("Caught Exception: " + e.getMessage());
        }
    }
}
