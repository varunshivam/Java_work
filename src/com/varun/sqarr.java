package com.varun;

import java.util.Arrays;

public class sqarr {
    public static void main(String[] args) {
        int []nums={-4,-1,0,3,10};
        System.out.println(Arrays.toString(sortedSquares(nums)));
    }
    static int[] sortedSquares(int[] nums) {
        int n=nums.length;
        for(int i=0;i<n;i++){
            nums[i]=nums[i]*nums[i];
        }
        int ptr=n-1;;
        int start=0;
        int end=n-1;
        while(start<=end){

            if(nums[start]<nums[end]){
                nums[ptr]=nums[end];

                end--;
            }
            else{
                nums[ptr]=nums[start];
                start++;
            }
            ptr--;
        }

        return nums;
    }
}
