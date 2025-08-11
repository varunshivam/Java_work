package com.varun;

import java.util.ArrayList;
import java.util.List;

public class multipleMIssingNO {
    public static void main(String[] args) {
        int []arr={4,3,2,7,8,2,3,1};
        System.out.println(findDisappearedNumbers(arr));
    }
    static List<Integer> findDisappearedNumbers(int[] nums) {
        List<Integer> list1=new ArrayList<>();
        int n=nums.length;
        int i=0;
        while(i<n){
            int correct =nums[i]-1;
            if(nums[i]<nums.length&&nums[i]!=nums[correct]){
                int temp=nums[i];
                nums[i]=nums[correct];
                nums[correct]=temp;
            }
            else{
                i++;
            }
        }
        for(int index=0;index<nums.length;index++){
            if(nums[index]!=index+1){
                list1.add(index+1);
            }
        }
        return list1;
    }
}
