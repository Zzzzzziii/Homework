package cn;

import java.util.Scanner;

public class task3 {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        int count=sc.nextInt();
        int[][] res=lottery(t,count);
        print(res);
    }
    public  static int[][] lottery(int t,int count) {
        int[][] l=new int[count][t];
        for(int i=0;i<count;i++) {
            for (int j = 0; j < t; j++) {
                l[i][j] = (int) (Math.random() * 10);
            }
        }
        return l;
    }
    public static void print(int[][] res) {
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res.length; j++) {
                System.out.print(res[i][j] + " ");
            }
            System.out.println();
        }
    }
}
