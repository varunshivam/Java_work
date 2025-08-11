package com.varun;

import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        n=sc.nextInt();
        boolean ans=isPrime(n);
        System.out.println(ans);
    }
    static boolean isPrime(int n) {
        for (int i =2 ; i < n; i++) {
            if (n <= 1) {
                return false;
            } else if (n==2) {
                return true;
            } else if (n%i==0) {
                return false;
            }
        }
        return true;
    }
    }