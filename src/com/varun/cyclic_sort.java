package com.varun;

import java.util.Arrays;

public class cyclic_sort {
    public static void main(String[] args) {
int []arr={1,3,2,5,4};
        System.out.println(Arrays.toString(cyclicSort(arr)));
    }
    static int [] cyclicSort(int []nums){

int i=0;
      while(i< nums.length){
          int correct=nums[i]-1;
          if (nums[i]!=nums[correct]){
              int temp=nums[i];
              nums[i]=nums[correct];
              nums[correct]=temp;
          }
          else{
              i++;
          }

      }
      return nums;
    }
}
