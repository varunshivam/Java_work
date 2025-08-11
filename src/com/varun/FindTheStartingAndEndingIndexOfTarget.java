package com.varun;

public class FindTheStartingAndEndingIndexOfTarget {
    public static void main(String[] args) {

    }
    public int[] searchRange(int[] nums, int target) {
       int[] ans={-1,-1};//if answer is not found
     int start=search(nums,target,true);
     int end=search(nums,target,false);
     ans[0]=start;
     ans[1]=end;
     return ans;
    }
    //this function is just going to return the index that we are looking for
    int search(int []nums,int target,boolean findstartindex){
        int ans=-1;//my potential answer,,
        int s=0;
        int e=nums.length-1;
        while (s<=e){
            int mid=(s+e)/2;
            if (target>nums[mid]){
                s=mid+1;
            } else if (target<nums[mid]) {
                e=mid-1;

            }else {
               ans=mid;
               if (findstartindex){
                   e=mid-1;
               }else{
                   s=mid+1;
               }
            }
        }
        return ans;
    }

}
