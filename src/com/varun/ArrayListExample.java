package com.varun;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        //syntax
        ArrayList <Integer> list = new ArrayList<>(10);
        list.add(11);
        list.add(12);
        list.add(13);
        System.out.println(list.size());//size is 3 here


        list.add(1,15);//it adds element at given index by shifting other values

        System.out.println(list.size());//size is 4 here now

        System.out.println(list);
list.set(1,19);//can change the element in the given index
        System.out.println(list);
        list.remove(1);

        System.out.println(list);

        //for taking input using arraylist
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> list2=new ArrayList<>();
        for (int i=0;i<5;i++){
            list2.add(sc.nextInt());//takes 5 inputs as for loops iterates 5 times
        }
        for (int num:list2){
            System.out.println(num);//get output usinf for each loop
        }
        //getting output using normal for loop
        for (int i=0;i<5;i++){
            System.out.println(list2.get(i));
        }
    }
}
