package com.varun;

public class agnosticbinary {
    public static void main(String[] args) {
        int []arr={11,22,24,35,67,89,99};
        int target=12;
        int ans=answer(arr,target);

        System.out.println(ans);
    }
    static int answer(int []nums, int target){
        int s=0;
        int e= nums.length-1;
        while(s<=e){
            int mid=(s+e)/2;
            if (nums[s]>nums[e]){
                if (target==nums[mid]){
                    return mid;
                } else if (target>nums[mid]) {
                    e=mid-1;

                }else{
                    s=mid+1;
                }
            }
            else {
                if (target==nums[mid]){
                    return mid;
                } else if (target>nums[mid]) {
                    s=mid+1;

                }else{
                    e=mid-1;
                }
            }
        }
        if (target>nums[nums.length-1]){
            return -1;
        }
        else if(target<nums[0]){
            return -1;
        }
        return nums[s];

    }
}
