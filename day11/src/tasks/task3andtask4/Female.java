package tasks.task3andtask4;

public class Female implements Person {
    @Override
    public void eat() {
        System.out.println("Female is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Female is sleeping");
    }

    @Override
    public void speak() {
        System.out.println("Female is speaking");
    }
}
