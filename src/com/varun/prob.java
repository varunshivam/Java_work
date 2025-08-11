package com.varun;

import java.util.Arrays;

public class prob {
    public static void main(String[] args) {
        int []arr={2,1,4,6,8,11,44};
        int target=44;
        int ans=answer(arr,target);
        System.out.println(ans);

    }
//    static int ans(int [][] nums){
//        int sum=0;
//        for (int i=0;i<nums.length;i++){
//            int sum2=0;
//            for(int col=0;col<nums[i].length;col++){
//
//                sum2=sum2+nums[i][col];
//            }
//            if(sum2>sum){
//                sum=sum2;
//            }
//        }
//
//        return sum;
//    }
    static int answer(int [] nums,int target){

        Arrays.sort(nums);

        int s=0;
        int e=nums.length-1;

        while(s<=e){
            int mid=(s+e)/2;
            if (target==nums[mid]){
                return mid;
            } else if (target>nums[mid]) {
                s=mid+1;
            }else{
                e=mid-1;
            }
        }
        return -1;
    }

}
