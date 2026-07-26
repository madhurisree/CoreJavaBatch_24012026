package com.example.collectionsexample;

public class BuyAndSellStok {

    public static int maxPofit(int nums[]) {
        int minPrice=Integer.MAX_VALUE;
        int maxProfit=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<minPrice){
                minPrice=nums[i];
            }else{
                int profict=nums[i]-minPrice;
                maxProfit=Math.max(maxProfit, profict);
            }
        }
        return maxProfit;

    }

    public static void main(String[] args) {
        int[] nums = {7, 1, 5, 3, 6, 4};
        int profit = maxPofit(nums);
        System.out.println("Maximum profit: " + profit);
    }
}
