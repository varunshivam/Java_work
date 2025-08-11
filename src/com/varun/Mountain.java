package com.varun;

public class Mountain {
    public static void main(String[] args) {

        int []arr={0,1,2,1,0};
        int ans=peakIndexInMountainArray(arr);
        System.out.println(ans);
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
