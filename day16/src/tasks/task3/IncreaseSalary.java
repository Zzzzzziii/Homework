package tasks.task3;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IncreaseSalary {
    public static void main(String[] args) {
        Staff[] staffs = new Staff[4];
        staffs[0]=new Staff("Libai", LocalDate.of(2018,2,4),8000);
        staffs[1]=new Staff("Dufu", LocalDate.of(2012,5,6),12000);
        staffs[2]=new Staff("Bai Juyi", LocalDate.of(2014,4,10),10000);
        staffs[3]=new Staff("Luyou",LocalDate.of(2016,10,11),9000);
        for(Staff staff:staffs){
            long months= ChronoUnit.MONTHS.between(staff.getInDate(),LocalDate.of(2022,10,1));
            if(months>100){
                staff.IncreaseSalary(1000);

            }
            System.out.println(staff.getName()+staff.salary);
        }
    }
}
