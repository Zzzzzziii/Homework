package teachingDemo;

import java.util.Scanner;

public class CheckEmail {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String email = sc.nextLine();
        boolean check = validateEmail(email);
        if(check){
            System.out.println("Email has been verified");
        }else {
            System.out.println("Email has NOT been verified");
        }
    }
    public static boolean validateEmail(String email) {
        int at=email.indexOf("@");
        int at1=email.lastIndexOf("@");
        int dot=email.lastIndexOf(".");
        return at != -1 && at == at1 && dot != -1 && dot != email.length() - 1 && dot > at + 1;
    }
}
