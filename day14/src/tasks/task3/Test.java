package tasks.task3;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String str=input.nextLine();
        String[] strArr=str.split(";");
        int count=0;
        int qqCount=0;
        for (String s : strArr) {
            if(validateEmail(s)){
                count++;
                int index=s.lastIndexOf("@");
                String qq=s.substring(index+1,index+3);
                if(qq.equals("qq")){
                    qqCount++;
                }
            }else {
                System.out.println("Email:"+s+" has NOT been verified");
            }
        }
        System.out.println(count+" "+qqCount);
    }
    public static boolean validateEmail(String email) {
        int at=email.indexOf("@");
        int at1=email.lastIndexOf("@");
        int dot=email.lastIndexOf(".");
        return at != -1 && at == at1 && dot != -1 && dot != email.length() - 1 && dot > at + 1;
    }
}
