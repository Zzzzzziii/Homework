package cn;

import java.util.Scanner;

public class ArraySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int[] nums={12,23,31,56,43,67};
        if(containsNumber(num,nums)){
            System.out.println("found");
        }else {
            System.out.println("not found");
        }
    }
    public static boolean containsNumber(int num,int[] nums) {
        for (int i : nums) {
            if (i == num) {
                return true;
            }
        }
        return false;
    }
}

