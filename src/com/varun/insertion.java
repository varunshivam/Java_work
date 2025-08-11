package com.varun;

import org.w3c.dom.ls.LSOutput;

import java.util.Arrays;

public class insertion {
    public static void main(String[] args) {
       int []arr={7,3,1,6,9,8};
       int val=2;
        //System.out.println(insertionsort(arr));
        System.out.println(Arrays.toString(insertionsort(arr)));

//
    }
//    static int missing(int []nums,int val){
//        int n=nums.length;
//        int ptr=0;
//        for(int i =0;i<n;i++){
//            if(nums[i]!=val){
//                nums[ptr]=nums[i];
//
//                ptr++;
//            }
//
//        }
//        return ptr;
//    }
    static int []insertionsort(int []nums){
for (int i=0;i<nums.length-1;i++){
    for (int j=i+1;j>0;j--){
        if (nums[j]<nums[j-1]){
            int temp=nums[j-1];
            nums[j-1]=nums[j];
            nums[j]=temp;
        }
        else {
            break;
        }
    }
}
        return nums;
    }
}
