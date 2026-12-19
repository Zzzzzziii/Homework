package tasks.task1;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Test {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double t = 0;
        try {
            t = input.nextDouble();
        }catch (InputMismatchException e){
            System.out.println("Please enter a number");
        }
        double t1=t*1.8+32;
        System.out.println(t1);
    }
}
