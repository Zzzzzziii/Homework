package teachingdemo.objArray;

public class Main {
    public static void main(String[] args) {
        Student[] students = new Student[3];
            students[0] = new Student("libai","male");
            students[1] = new Student("dufu","male");
            students[2] = new Student("liqingzhao","female");
            Teacher teacher = new Teacher();
            teacher.sign(students);
    }
}
