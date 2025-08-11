package com.varun;

import java.util.Arrays;
import java.util.Scanner;

public class RangePrime {
    public static void main(String[] args) {
        int n;

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your range value");
        n=sc.nextInt();
        System.out.println(Arrays.toString(ans(n)));
    }
    static int[] ans(int n){

        int []arr=new int[n+1];
   for (int i=2;i<=n;i++){
       for (int j=2;j<=n;j++){
           if (i==2){
               arr[i]=i;
           } else if (i%j==0) {
              break;
           }else {
               arr[i]=i;
           }
       }
   }
        return arr;
    }
}
