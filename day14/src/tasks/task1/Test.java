package tasks.task1;

import java.util.Scanner;

public class Test {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String ID = input.nextLine();
        String regex = "\\d{17}[0-9X]";
        boolean b = ID.matches(regex);
        if (b) {
            StringBuilder newID = new StringBuilder(ID);
            newID.replace(6,14,"********");
            int c=newID.charAt(16)-'0';
            System.out.println((c%2==0?"女士 ":"先生 ")+newID.toString());
        }else  {
            System.out.println("Invalid ID");
        }
    }
}
