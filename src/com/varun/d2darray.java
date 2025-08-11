package com.varun;
import java.util.*;
import java.util.Arrays;

import static java.lang.Integer.MIN_VALUE;

public class d2darray {
    public static void main(String[] args) {
        int [][] arr= {

                {2,1,33,4},
                {1,55,77},
                {56,78,112,45,54}
        };

        System.out.println(Arrays.toString(foundElement(arr,54)));
        System.out.println(max_val(arr));
    }
    static int[] foundElement(int [][] nums, int target){
        int []index=new int[2];
        index[0]=-1;
        index[1]=-1;
        for (int row=0;row<nums.length;row++){
            for (int col=0;col<nums[row].length;col++){
                if (nums[row][col]==target){
                    index[0]=row;
                    index[1]=col;
                    return index;

                }
            }
        }

        return index;
    }
    static int max_val(int [][] nums){
        int maxVal=Integer.MIN_VALUE;
        for (int []arr2:nums){
            for (int element : arr2){
                if (element>maxVal){
                    maxVal=element;
                }
            }
        }
        return maxVal;
    }
}

