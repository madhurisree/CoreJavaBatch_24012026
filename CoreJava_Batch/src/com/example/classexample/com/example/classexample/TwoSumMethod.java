package com.example.classexample.com.example.classexample;

import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

public class TwoSumMethod {
    public static int[] towSum(int target, Vector<Integer> nums){
        Map map = new HashMap();
        for (int i= 0 ; i<nums.size();i++){
            int current = nums.get(i);
            int needed = target - current;
            if(map.containsKey(needed)){
                return new int[]{(int)map.get(needed),i};
            }
            map.put(current,i);
        }
        return new int[]{};
    }
    public static void main(String[] args) {
        Vector<Integer> nums = new Vector<>();
        nums.add(2);
        nums.add(7);
        nums.add(11);
        nums.add(15);

        int target = 9;
        int[] result = towSum(target,nums);
        System.out.println(result[0] + "," + result[1]);

    }
}
