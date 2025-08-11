package com.varun;

public class FindThePositionOfaElementInAInfiniteArray {
    public static void main(String[] args) {
//in this we dont know the length of the array so we use other concept
        //to find the size of chuncks of the array
int []arr={10,20,40,50,170,240,560,780,890};
int target=170;
int ans=answer(arr,target);
        System.out.println(ans);
    }
    static int answer(int []nums,int target){
        int s=0;
        int e=1;
        while (nums[e]<target){
            int newstart=e+1;
             e=e+(e-s+1)*2;
             s=newstart;

        }

        return BinarySearch(nums,target,s,e);
    }
    static int BinarySearch(int []nums,int target,int s,int e){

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
