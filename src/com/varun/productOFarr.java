package com.varun;

import java.util.Arrays;

public class productOFarr {
    public static void main(String[] args) {
        int []arr={1,4,0,2};
        System.out.println(Arrays.toString(productExceptSelf(arr)));
    }
    static int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        // Step 1: Compute the total product while counting zeros
        int totalProduct = 1;
        int zeroCount = 0;

        for (int num : nums) {
            if (num == 0) {
                zeroCount++;
                continue;
            }
            totalProduct *= num;
        }

        // Step 2: Fill the answer array based on zero count
        for (int i = 0; i < n; i++) {
            if (zeroCount > 1) {
                ans[i] = 0;  // More than one zero → all elements should be 0
            } else if (zeroCount == 1) {
                ans[i] = (nums[i] == 0) ? totalProduct : 0;
            } else {
                ans[i] = totalProduct / nums[i];
            }
        }

        return ans;

    }
}
