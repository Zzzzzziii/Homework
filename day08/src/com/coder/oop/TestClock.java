package com.coder.oop;

public class TestClock {
    public static void main(String[] args) {
        Clock c1 = new Clock();
        c1.setHour(11);;
        c1.minute=12;
        c1.second=13;
        c1.timeZone="beijing";
        c1.showTime();
    }
}
