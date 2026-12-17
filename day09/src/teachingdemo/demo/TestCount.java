package teachingdemo.demo;

public class TestCount {
    public static void main(String[] args) {
        new Teacher();
        new Teacher();
        new Teacher();
        new Teacher();
        new Teacher(0);
        Teacher.showCount();
    }
}
