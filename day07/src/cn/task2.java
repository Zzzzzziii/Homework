package cn;

import java.util.Scanner;

public class task2 {
    public static void main() {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        num=abs(num);
        System.out.println(num);
    }
    public static int abs(int num) {
        if(num<0){
            num=-num;
        }
        return num;
    }
}
