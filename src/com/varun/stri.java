package com.varun;

import java.util.Arrays;

public class stri {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder();

        for (int i =0;i<26;i++){
            char ch=(char)('a'+i);
            sb.append(ch);
        }
        System.out.println(sb);
        StringBuilder sb1=new StringBuilder();
        sb1.append("abayba");
        int s=0;
        int e=sb1.length()-1;
        while(s<=e) {
            if (sb1.charAt(s)==sb1.charAt(e)) {
               s++;
               e--;
            } else {
                System.out.println("not palindron");
                break;
            }

        }
        if (s>e){
            System.out.println("palindron");
        }

    }
}
