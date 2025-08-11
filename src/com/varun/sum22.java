package com.varun;

import java.util.Arrays;

public class sum22 {
    public static void main(String[] args) {
        int [] nums={2,7,11,15};
        System.out.println(Arrays.toString(twoSum(nums,9)));
    }
    static int[] twoSum(int[] numbers, int target) {

        int n= numbers.length;
        int ptr=0;
        int ptr2=n-1;
        int []ans={-1,-1};
        while(n>0||ptr2>=0){
            int val =numbers[ptr]+numbers[ptr2];
            if(val==target){
                ans[0]=ptr+1;
                ans[1]=ptr2+1;
            }
            if(val<target){
                ptr++;
            }
            else{
                ptr2--;
            }

        }
        return ans;

    }
}
