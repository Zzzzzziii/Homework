package com.tasks.task1;

public class Phone {
    private String color;
    private String brand;
    private String manufacturer;
    private int weight;
    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }


    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }
    public void call() {
        System.out.println(color + "的" + brand + "（" + weight + "g）正在打电话。");
    }

    public void sendMessage() {
        System.out.println(color + "的" + brand + "（" + weight + "g）正在发短信。");
    }
}
