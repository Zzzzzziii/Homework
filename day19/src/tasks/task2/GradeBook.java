package tasks.task2;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class GradeBook {
    private final List<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void printStudentStatistics() {
        for (Student student : students) {
            System.out.println(student.getName()+" "+student.getTotalScore()+" "+student.getAverageScore());
        }
    }

    public void printSubjectStatistics(String subject) {
        BigDecimal total = BigDecimal.ZERO;
        for (Student student : students) {
            total = total.add(student.getScore(subject));
        }

        double average = students.isEmpty() ? 0.0 : total.doubleValue() / students.size();
        System.out.println(subject+" "+total+" "+average);
    }

    public int countFailingStudents() {
        int count = 0;
        for (Student student : students) {
            if (student.hasFailedSubject()) {
                count++;
            }
        }
        return count;
    }

    public void raiseFailingScores() {
        for (Student student : students) {
            student.raiseFailingScores();
        }
    }

    public void printGradeTable() {
        System.out.println("姓名\t语文\t数学\t英语\t地理");
        for (Student student : students) {
            System.out.println(student.getName()+"\t"+student.getScore("语文")
                    +"\t"+student.getScore("数学")+"\t"+student.getScore("英语")
                    +"\t"+student.getScore("地理"));
        }
    }
}
