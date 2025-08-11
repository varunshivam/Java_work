package com.varun;

public class BinarySearch {
    public static void main(String[] args) {
        int []arr={12,14,19,44,56,78};
        int target=44;
        int ans=Search(arr,target);
        System.out.println(ans);

    }
    static int Search(int []nums,int target){
        int s=0;
        int e=nums.length-1;
        while (s<=e){
            int mid=(s+e)/2;
            if (target>nums[mid]){
                s=mid+1;
            } else if (target<nums[mid]) {
                e=mid-1;

            }else {
                return mid;
            }
        }
        return -1;
    }
}
