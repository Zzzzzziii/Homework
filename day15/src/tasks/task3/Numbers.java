package tasks.task3;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Scanner;

public class Numbers {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     String numbers = input.nextLine();
     String[] numbersArray = numbers.split(",");
        for (String s : numbersArray) {
            System.out.print(s+"->");
            BigDecimal bigDecimal = new BigDecimal(s);
            bigDecimal=bigDecimal.multiply(BigDecimal.valueOf(10)).setScale(2, RoundingMode.HALF_UP);
            System.out.println(bigDecimal);
        }
    }
}
