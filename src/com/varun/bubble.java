package com.varun;

import java.util.Arrays;

public class bubble {
    public static void main(String[] args) {
        int []arr={3,2,5,4,8,6};
        int []ans=bubble_sort(arr);
        System.out.println(Arrays.toString(ans));

    }
    static  int [] bubble_sort(int []arr){
        for (int i=0;i<arr.length-1;i++){
            for (int j=0;j<arr.length-1-i;j++){
                int temp=0;
                if (arr[j+1]<arr[j]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        return arr;
    }
}
