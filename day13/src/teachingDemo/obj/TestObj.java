package teachingDemo.obj;

public class TestObj {
    public static void main(String[] args) {
        Student s=new Student("zhang san",18,"male");
        Student s1=new Student("zhang san",18,"male");
        System.out.println(s.equals(s1));
        System.out.println(s==s1);

    }
}
