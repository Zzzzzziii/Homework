package tasks.task3andtask4;

public class Male implements Person {
    @Override
    public void eat() {
        System.out.println("Male is eating");
    }

    @Override
    public void sleep() {
        System.out.println("Male is sleeping");
    }

    @Override
    public void speak() {
        System.out.println(
                "Male is speaking"
        );
    }
}
