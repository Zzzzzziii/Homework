package com.tasks.task2;

public class Monitor {
    public void check(Student s) {
        if (s.getAge() >= 18 ) {
            System.out.println("可以上网");
        }else {
            System.out.println("不可以上网");
        }
    }
}
