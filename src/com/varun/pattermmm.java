package com.varun;

public class pattermmm {
    public static void main(String[] args) {
        int n=5;
        patern1(n);
        patern2(n);
        pattern3(n);
    }
    static void patern1(int n){
        for (int i=0;i<n;i++){
            for (int j=n;j>i;j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    static void patern2(int n){
        for (int i=1;i<=n;i++){
            for (int j=1;j<=i;j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

//    static void patern3(int n){
//        for (int i=1;i<=n;i++){
//            for (int j=1;j<=i;j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//        for (int i=1;i<=n;i++){
//            for (int j=n-1;j>=i;j--){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }
    static void pattern3(int n){
        for (int row=0;row<2*n;row++){
            int starPrint=row>n?2*n-row:row;
            for (int col=0;col<starPrint;col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
