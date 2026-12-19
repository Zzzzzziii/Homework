package tasks.task1;

public class Test {
    public static void main(String[] args) throws CloneNotSupportedException {
        Tiger t=new Tiger(1.5,300);
        Tiger t1=t.clone();
        System.out.println((t.equals(t1))?"yes":"no");
        System.out.println(t);
    }
}
