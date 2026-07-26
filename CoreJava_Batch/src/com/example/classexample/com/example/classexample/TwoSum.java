package com.example.classexample.com.example.classexample;

import java.util.HashMap;
import java.util.Map;

//{2,7,3,3,5}
//if target 9 then should print array like {2,7}
public class TwoSum {
    public static void main(String[] args) {
        int target = 6;
        int[] result = new int[0];
        int[] nums = {2,7,3,3,5};
        Map map = new HashMap();
        for(int i=0;i < nums.length;i++){
            int current = nums[i];
            int needed = target - current;
            if(map.containsKey(needed)){
                result=new int[] {(int) map.get(needed),i};
            }
            map.put(current,i);
        }
        System.out.println(result[0] + "," +result[1]);
    }


}
