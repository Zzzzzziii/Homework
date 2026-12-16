package cn;

import java.util.Scanner;

public class LotteryGenerator {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);
        int t=sc.nextInt();
        int count=sc.nextInt();
        int[][] res=generateTickets(t,count);
        printTickets(res);
    }
    public  static int[][] generateTickets(int t,int count) {
        int[][] l=new int[count][t];
        for(int i=0;i<count;i++) {
            for (int j = 0; j < t; j++) {
                l[i][j] = (int) (Math.random() * 10);
            }
        }
        return l;
    }
    public static void printTickets(int[][] res) {
        for (int i = 0; i < res.length; i++) {
            for (int j = 0; j < res.length; j++) {
                System.out.print(res[i][j] + " ");
            }
            System.out.println();
        }
    }
}
