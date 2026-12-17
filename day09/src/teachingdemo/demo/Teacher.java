package teachingdemo.demo;

public class Teacher {
    private static int count;
    {count++;}
    public Teacher() {
    }
    public Teacher(int count) {
    }
    public  static void showCount(){
        System.out.println(count);
    }
}
