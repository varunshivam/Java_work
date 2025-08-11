package com.varun;

import java.util.Arrays;
import java.util.Scanner;

public class arrayQuestions {
    //swaping values inside an array
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
        System.out.print("ENter the number of elements you want to enter in the array: ");
int n=sc.nextInt();
        int []arr=new int[n];
        for (int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("original Array:" );
       // System.out.println(Arrays.toString(arr));
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
        System.out.println("ENter the 2 index that you want to change");
        int index1= sc.nextInt();
        int index2=sc.nextInt();


            int temp=arr[index1];
            arr[index1]=arr[index2];
            arr[index2]=temp;

        System.out.print("Array after swaping 2 index: ");
        for (int i=0;i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }

}
////swaping values inside an array
//public static void main(String[] args) {
//    int []arr={1,2,3,4,5};
//    swap(arr,2,4);
//    System.out.print(Arrays.toString(arr));
//}
//static void swap(int []num,int index1,int index2 ){
//
//    int temp=num[index1];
//    num[index1]=num[index2];
//    num[index2]=temp;
//
//}