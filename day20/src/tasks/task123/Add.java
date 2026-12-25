package tasks.task123;

import jdk.dynalink.beans.StaticClass;

import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.BiFunction;
import java.util.function.IntPredicate;
import java.util.function.IntSupplier;

public class Add {
    static void main() {
        task1();
        task2();
        task3(task2());
    }
    public static  void task1() {
        BiFunction<Integer, Integer, Integer> add = (a, b) -> a + b;
        System.out.println(add.apply(1, 2));
    }
    public static List<Integer> task2() {
        Random random = new Random();
        List<Integer> list = new ArrayList<>(10);
        IntSupplier randomSupplier = () -> random.nextInt(100)+1;
        for (int i = 0; i < 10; i++) {
            list.add(randomSupplier.getAsInt());
        }
        System.out.println(list);
        return list;
    }
    public static List<Integer> task3(List<Integer> list) {
        List<Integer> newList = new ArrayList<>();
        IntPredicate isEven = i -> i % 2 == 0;
        for (int i = 0; i < list.size(); i++) {
            if (isEven.test(list.get(i))) {
                newList.add(list.get(i));
            }
        }
        System.out.println(newList);
        return newList;
    }
}
