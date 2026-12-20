package tasks.task2;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        String[] strings={"a","bb","ccc"};
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        for(String s:strings){
            if(str.contains(s)){
               str=str.replace(s,getStar(s));
            }
        }
        System.out.println(str);
    }
    public static String getStar(String str){
        int len=str.length();
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<len;i++){
            sb.append("*");
        }
        return sb.toString();
    }
}
