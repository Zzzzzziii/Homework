package tasks.task3;

import java.time.LocalDate;
import java.util.Set;

public class Staff {
    private String name;
    private LocalDate InDate;
    int salary;
    public Staff(String name,LocalDate InDate, int salary) {
        this.name = name;
        this.InDate = InDate;
        this.salary = salary;
    }
    public void IncreaseSalary(int salary) {
        this.salary += salary;
    }

    public String getName() {
        return name;
    }

    public LocalDate getInDate() {
        return InDate;
    }
}
