package com.tasks.task1;

public class Main {
    public static void main(String[] args) {
        Phone huawei = new Phone();
        huawei.setColor("黑色");
        huawei.setBrand("华为");
        huawei.setManufacturer("华为");
        huawei.setWeight(200);
        huawei.call();

        Phone honor = new Phone();
        honor.setColor("白色");
        honor.setBrand("荣耀");
        honor.setManufacturer("荣耀");
        honor.setWeight(189);
        honor.sendMessage();
    }
}
