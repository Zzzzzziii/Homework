package cn;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class task1 {
    public static void main(String[] args)  {
        Scanner sc = new Scanner(System.in);
        List<Double> list = new ArrayList<>();
        while (sc.hasNextDouble()) {
            list.add(sc.nextDouble());
        }
        int len=list.size();
        for(int i=0;i<len;i++){
            list.set(i,round2(list.get(i)));
            System.out.println(list.get(i));
        }

    }
    public  static double round2(double value) {
        return ((int)(value * 100+0.5))/100D;
    }
}
