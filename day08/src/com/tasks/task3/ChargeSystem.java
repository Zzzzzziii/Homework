package com.tasks.task3;

public class ChargeSystem {
    public void charge(Car car) {
        String type = car.getType();
        int time= car.getTimeToMinutes()/60+(car.getTimeToMinutes()%60==0?0:1);
        if(type.equals("little")) {
            if(time==1){
                System.out.println("8yuan");
            }else {
                System.out.println(8+(time-1)*5+"yuan");
            }
        }else if(type.equals("large")) {
            if(time==1){
                System.out.println("15yuan");
            }else {
                System.out.println(15+(time-1)*8+"yuan");
            }
        }
    }
}
