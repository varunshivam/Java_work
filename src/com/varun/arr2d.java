package com.varun;

import java.util.Arrays;
import java.util.Scanner;

public class arr2d {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
//        int [][]arr=new int[3][3];
//        for (int i=0;i<arr.length;i++){
//            for (int j=0;j<arr[i].length;j++){
//                arr[i][j]=sc.nextInt();
//            }
//        }
//        for (int[] arr1: arr){
//            System.out.println(Arrays.toString(arr1));
//        }
        int n;
        System.out.print("Enter the no.s of rows :");
        n=sc.nextInt();
        int m;
        int [][]arr=new int[n][];
        for (int row=0;row< arr.length;row++){
            System.out.print("Enter the size of rows or  no.s of col for "+row+" row: ");
            m=sc.nextInt();
            arr[row] = new int[m];
            for (int col=0;col<arr[row].length;col++){
                arr[row][col]=sc.nextInt();
            }
        }
        for (int[] arr1: arr){
            System.out.println(Arrays.toString(arr1));
       }
    }
}
