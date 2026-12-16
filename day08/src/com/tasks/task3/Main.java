package com.tasks.task3;

public class Main {
   static void main() {
        Car car;
        Monitor monitor=new Monitor();
        car=monitor.getCar();
        ChargeSystem chargeSystem=new ChargeSystem();
        chargeSystem.charge(car);
    }
}
