package com.varun;

import java.lang.reflect.Array;
import java.util.Arrays;

public class reversearr {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,7};
        revers(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void revers(int[] num){
int s=0;
        int e= num.length-1;

     while(s<e){
         swap(num,s,e);
         s++;
         e--;
     }
    }
    static void swap(int[] arr,int ind1,int ind2){
        int temp=arr[ind1];
        arr[ind1]=arr[ind2];
        arr[ind2]=temp;

    }
}
