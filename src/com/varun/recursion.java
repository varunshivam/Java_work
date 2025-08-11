package com.varun;

public class recursion {
    public static void main(String[] args) {
        System.out.println(print(5));
    }
    static int print(int n){
        if (n<2)
        {
           return n;
        }
      //  System.out.print("{"+print(n-1)+","+print(n-2)+"}");
        return print(n-1)+print(n-2);
    }
}
