package tasks.task1;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class LiveTime {
    public static void main(String[] args) {
        LocalDate birth = LocalDate.of(2006,2,15);
        LocalDate now = LocalDate.now();
        long between = ChronoUnit.DAYS.between(birth, now);
        System.out.println(between+" days");
    }
}
