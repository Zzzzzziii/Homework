package teachingDemo.obj;

public class Test {
    public static void main(String[] args) {
        System.out.println(A.class.getSuperclass().getName());
    }
}
class A{
}
class B extends A{
}