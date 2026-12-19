package tasks.task1.tasks.task2;

import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
     String[] ids = new String[3];
     ids[0] = "111";
     ids[1] = "222";
     ids[2] = "333";
     boolean b=false;
     Scanner sc = new Scanner(System.in);
     String s=sc.nextLine();
        for (String id : ids) {
            if(id.equals(s)){
                b=true;
                try {
                    throw new IdException();
                }catch (IdException e){
                    e.printStackTrace();
                }
            }
        }
        if(!b){
            System.out.println("正常");
        }
    }
}
