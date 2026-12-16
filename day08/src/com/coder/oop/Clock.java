package com.coder.oop;

public class Clock {
    private int hour;
    int minute;
    int second;
    String timeZone;
    public void setHour(int hour) {
        this.hour = hour;
    }
    public int getHour() {
        return hour;
    }
    public void setMinute(int minute) {
        this.minute = minute;
    }
    public void showTime(){
        System.out.println(timeZone+":"+hour+":"+minute+":"+second);
    };
}
