package com.varun;

public class bigarr {
    public static void main(String[] args) {
        int []arr={32,12,14,16,78,56,34};
        int ans=big(arr);
        System.out.println(ans);
    }
    static int big(int []nums){
        int maxval=nums[0];
        for (int i=0;i<nums.length;i++){
            if (nums[i]>maxval){
                maxval=nums[i];
            }
        }
        return maxval;
    }
}
