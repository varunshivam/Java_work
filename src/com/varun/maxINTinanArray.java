package com.varun;

public class maxINTinanArray {
    public static void main(String[] args) {
        int []arr={11,22,33,111,55,77,12,17};
        System.out.println(max(arr,4,7));
    }
    static int max(int[]num,int in1,int in2){
        int maxval=num[in1];
        System.out.println("Enter the range");

      for (int i=in1;i<=in2;i++){
          if (num[i]>maxval){
              maxval=num[i];
          }


      }
      return maxval;
    }
}
