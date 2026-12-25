package tasks.task4;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;

public class Test {
    static void main() {
        List<Student> list = new ArrayList<>();
        BiFunction<String,Integer,Student> creat=Student::new;
        list.add(creat.apply("Libai",20));
        list.add(creat.apply("Dufu",18));
        list.add(creat.apply("Bai Juyi",19));
        Comparator<Student> comparator = Comparator.comparing(Student::getAge);
        list.sort(comparator);
        System.out.println(list);
    }
}
