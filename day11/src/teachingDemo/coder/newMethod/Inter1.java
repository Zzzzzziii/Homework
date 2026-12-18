package teachingDemo.coder.newMethod;

public interface Inter1 {
    void eat();
    default void sleep(){
        System.out.println("sleep");
    }
    static void showName(){
        System.out.println("Name");
    }
}
class Person1 implements Inter1{
    @Override
    public void eat() {
        System.out.println("eat");
    }
    public void sleep(){
        System.out.println("sleep1");
    }
}
class Person2 implements Inter1{
    @Override
    public void eat() {
        System.out.println("eat");
    }
}