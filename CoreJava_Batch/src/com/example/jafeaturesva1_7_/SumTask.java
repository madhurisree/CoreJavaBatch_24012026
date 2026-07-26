package com.example.jafeaturesva1_7_;

import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.RecursiveTask;

public class SumTask extends RecursiveTask<Integer> {

    private int start;
    private int end;

    public SumTask(int start, int end) {
        this.start = start;
        this.end = end;

    }
    @Override
    protected Integer compute() {

        //if task is smal, caluculate directly

        if(end - start <= 10) {
            int sum = 0;
            for (int i = start; i <= end; i++) {
                sum += i;
            }
            System.out.println(Thread.currentThread().getName() + " Caluculated : "+start + "to "+end);
            return sum;
        }

        //split taks into two halves
        int mid = (start + end) / 2;
        SumTask leftTask = new SumTask(start, mid);
        SumTask rightTask = new SumTask(mid, end);
        leftTask.fork(); //fork left
        rightTask.fork(); //fork right

        int leftResult = leftTask.join();
        int rightResult = rightTask.join();

        return leftResult+rightResult;

    }

    public static void main(String[] args) {
        ForkJoinPool forkJoinPool = new ForkJoinPool();
        SumTask sumTask = new SumTask(0, 11);
        Integer result = forkJoinPool.invoke(sumTask);
        System.out.println("Total Sum = "+result);
    }
}
