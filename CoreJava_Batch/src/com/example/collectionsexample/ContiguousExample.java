package com.example.collectionsexample;

public class ContiguousExample {
    public static int maxSubArray(int[] nums){
        //int[] nums ={1,-2,3,5,-1,2};
        int currentSum = nums[0];
        int maxSum = nums[0];

        for(int i =1; i< nums.length; i++){
            int[] subArray = new int[nums.length];
            currentSum = Math.max(subArray[i],currentSum + nums[i]);
            System.out.println("Nums[i]"+nums[i] + "-> Current sum "+currentSum);
            maxSum= Math.max(maxSum,currentSum);
            System.out.println("Maximum Sum "+maxSum+ "-> Current sum "+currentSum);
            for(int subNum:subArray){
                System.out.print(subNum+",");
            }
        }
        return maxSum;
    }
    static void main(String[] args){
        //int[] nums ={-2,1,-3,4,-1,2,1,-5,4};
        int[] nums ={1,-2,3,5,-1,2};
        int maxSubArray = maxSubArray(nums);
        System.out.println(maxSubArray);
    }

}
