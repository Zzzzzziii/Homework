package com.tasks.task3;

public class Car {
    String type;
    int inHour;
    int inMinute;
    int outHour;
    int outMinute;

    public Car() {
    }

    public Car(String type, int inHour, int inMinute, int outHour, int outMinute) {
        this.type = type;
        this.inHour = inHour;
        this.inMinute = inMinute;
        this.outHour = outHour;
        this.outMinute = outMinute;
    }
    public String getType() {
        return type;
    }
    public int getTimeToMinutes() {
        if(inMinute<outMinute) {
            return (outHour-inHour)*60+outMinute-inMinute;
        }else {
            return (outMinute-inMinute-1)*60+outMinute+60-inMinute;
        }
    }
}
