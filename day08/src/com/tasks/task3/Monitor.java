package com.tasks.task3;

import java.util.Scanner;

public class Monitor {
    public Car getCar(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the car type");
        String type = sc.nextLine();
        System.out.println("Enter the inTime");
        String inTime = sc.nextLine();
        String[] inTimeArr = inTime.split(":");
        int inhours = Integer.parseInt(inTimeArr[0]);
        int inminutes = Integer.parseInt(inTimeArr[1]);
        System.out.println("Enter the outTime");
        String outTime = sc.nextLine();
        String[] outTimeArr = outTime.split(":");
        int outhours = Integer.parseInt(outTimeArr[0]);
        int outhminutes = Integer.parseInt(outTimeArr[1]);
        return new  Car(type, inhours, inminutes, outhours, outhminutes);
    }
}
