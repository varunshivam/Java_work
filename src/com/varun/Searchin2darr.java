package com.varun;

import java.util.Arrays;

public class Searchin2darr {
    public static void main(String[] args) {
        int [][]arr={
                {10,20,30},
                {12,22,33},
                {22,44,55},
        };
        int target=44;
        System.out.println(Arrays.toString(answer(arr,target)));

    }
    static int []answer(int[][]arr,int target){
        int []ans={-1,-1};
int rows= arr.length;
int cols=arr[0].length;
int row =0;
int col=cols-1;
while (row<rows&&col>=0){
    if (arr[row][col]==target){
       ans[0]=row;
       ans[1]=col;
       return ans;
    } else if (arr[row][col]>target) {
        col--;
    }else{
        row++;
    }
}
  return ans;

    }
}
