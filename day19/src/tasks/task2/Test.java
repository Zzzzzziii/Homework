package tasks.task2;

public class Test {
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();
        gradeBook.addStudent(new Student("李白", 98, 70, 60, 95));
        gradeBook.addStudent(new Student("杜甫", 98, 80, 85, 90));
        gradeBook.addStudent(new Student("白居易", 95, 85, 55, 80));
        gradeBook.addStudent(new Student("李商隐", 90, 50, 58, 70));

        gradeBook.printStudentStatistics();
        gradeBook.printSubjectStatistics("英语");
        System.out.println(gradeBook.countFailingStudents());
        gradeBook.raiseFailingScores();
        System.out.println(gradeBook.countFailingStudents());
        gradeBook.printGradeTable();
    }
}
