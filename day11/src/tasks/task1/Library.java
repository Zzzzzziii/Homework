package tasks.task1;

public class Library {
    public static void main(){
        Manager manager = new Manager();
        manager.setName("DuFu");

        Student student = new Student();
        student.setName("LiBai");
        student.setLicense(new License("red","A"));

        manager.check(student);
    }
}