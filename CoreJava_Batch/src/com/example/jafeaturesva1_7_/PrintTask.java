package com.example.jafeaturesva1_7_;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.ForkJoinTask;
import java.util.concurrent.RecursiveAction;
import java.util.concurrent.RecursiveTask;

public class PrintTask extends RecursiveAction {
    private int start;
    private int end;

    public PrintTask(int start, int end) {
        this.start = start;
        this.end = end;
    }
    @Override
    protected void compute() {

        if(end - start <= 5) {
            for(int i = start; i <= end; i++) {
                System.out.println(i);
            }
        }else{
            int middle = (start + end) / 2;
            invokeAll(new PrintTask(start, middle), new PrintTask(middle, end));
        }

    }

    public static void main(String[] args) {
        ForkJoinPool pool = new ForkJoinPool();
        pool.invoke(new PrintTask(0, 100));

    }
}
