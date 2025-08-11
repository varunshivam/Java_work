package com.varun;

public class StrringSearch {
    public static void main(String[] args) {
        String name="Varun";
      boolean ans=  search(name,'V');
        System.out.println(ans);

    }
    static boolean search(String nm,char target){
        if (nm.length()==0){
            return false;
        }
        for (int i=0;i<nm.length();i++){
            if (nm.charAt(i)==target){
                return true;
            }

        }


return false;
    }
}
