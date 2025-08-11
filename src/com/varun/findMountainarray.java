package com.varun;

public class findMountainarray {
    public static void main(String[] args) {
        int []arr={0,1,3,5,6,2};

        int peak=peakIndexInMountainArray(arr);
        int start=0;
        int ans1=answer(arr,2,start,peak);

        if (ans1!=-1){
            System.out.println(ans1);
        }
        else {
            int peak2=arr.length-1;
            int start2=peak+1;
          int ans2=answer(arr,2,start2,peak2);
            System.out.println(ans2);

        }


    }

    static int answer(int []nums,int target,int start,int end){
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
        return s;

    }
    static int peakIndexInMountainArray(int[] arr) {
        int start=0;
        int end=arr.length-1;
        while(start<end){
            int mid=start+(end-start)/2;
            if (arr[mid]>arr[mid+1]){
                //we are in decreasing part of the array
                //this may be the answer,but look at left an well
                end=mid;
            }
            else {
                //you are in ascending order

                start=mid+1;//because we know that next mid+1 element >mid element

            }

        }
        return start;

    }
}

