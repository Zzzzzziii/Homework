package com.teachingdemo.poly;


public class Test {
    public static void main(String[] args) {
        WhiteHorse h = new WhiteHorse();
        Person p = new Person();
        p.ride(h);
    }
}
class Person{
    public void ride(Horse horse) {
        if(horse instanceof WhiteHorse){
            System.out.println("shower");
        }
        horse.run();
    }
}
abstract class Horse{
    public abstract void run();
}
class WhiteHorse extends Horse{
    @Override
    public void run() {
        System.out.println("white");
    }
}
class BlackHorse extends Horse{
    @Override
    public void run() {
        System.out.println("black");
    }
}