package com.varun;

public class LinearSearch {
    public static void main(String[] args) {
        int []num={21,11,32,14,56,79,-91};
        int ans=Linear(num,-91);
        System.out.println(ans);

    }
    static int Linear(int []arr,int target){
        if (arr.length==0){
            return -1;
        }

        for (int i=0;i<arr.length;i++){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
