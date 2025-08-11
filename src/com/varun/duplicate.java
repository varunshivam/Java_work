package com.varun;

import java.util.ArrayList;
import java.util.List;

public class duplicate {
    public static void main(String[] args) {
int [] nums = {4,3,2,7,8,2,3,1};
        System.out.println(findDuplicates(nums));
    }
    static List<Integer> findDuplicates(int[] nums) {
        List<Integer> ans=new ArrayList<>();
        int n=nums.length;
        int i=0;

        while(i<n){
            int correct=nums[i];
            if(nums[i]<n && nums[i]!=nums[correct]){
                int temp =nums[i];
                nums[i]=nums[correct];
                nums[correct]=temp;
            }
            else{
                i++;
            }
        }
        for(int index=0;index<n;index++){
            if(nums[index]!=index){
                ans.add(nums[index]);
            }
        }
        return ans;
    }
}
