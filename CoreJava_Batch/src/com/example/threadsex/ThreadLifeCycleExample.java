package com.example.threadsex;

public class ThreadLifeCycleExample extends Thread{
    @Override
    public void run() {
        try{
            System.out.println("Thread is running..."+ "RUNNING" + " State: " + this.getState());
            Thread.sleep(3000);
            System.out.println("Thread is about to finish..."+ "TERMINATED" + " State: " + this.getState());
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }


}
