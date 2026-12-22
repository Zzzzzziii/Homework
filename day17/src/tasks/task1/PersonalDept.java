package tasks.task1;

import java.time.Duration;
import java.time.LocalDate;
import java.time.Period;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class PersonalDept {
    public void fire(List<Staff> list, String location) {
        list.removeIf(staff -> staff.getLocation().equals(location));
    }

    public void increaseSalary(List<Staff> list) {
        for (Staff s : list) {
            LocalDate currentDate = LocalDate.of(2022, 10, 1);
            if (ChronoUnit.MONTHS.between(s.getHireDay(),currentDate) > 70) {
                s.setSalary(s.getSalary()+s.getSalary()/10);
            }
        }
    }
}
