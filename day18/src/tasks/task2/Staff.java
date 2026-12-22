package tasks.task2;

import java.time.LocalDate;

public class Staff {
    private String ID;
    private String name;
    private String gender;
    private int age;
    LocalDate hireDay;
    private int salary;
    private String location;
    public Staff(String ID, String name,String gender ,int age, LocalDate hireDay, int salary, String location) {
        this.ID = ID;
        this.name = name;
        this.gender = gender;
        this.age = age;
        this.hireDay = hireDay;
        this.salary = salary;
        this.location = location;
    }
    public String getID() {
        return ID;
    }

    public int getSalary() {
        return salary;
    }
    public void setSalary(int salary) {
        this.salary = salary;
    }
    public String getLocation() {
        return location;
    }
    public LocalDate getHireDay() {
        return hireDay;
    }
    public String toString(){
        return ID+" "+name+" "+gender+" "+age+" "+hireDay+" "+salary+" "+location;
    }
}
