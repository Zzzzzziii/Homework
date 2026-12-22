package tasks.task2;

import java.util.*;

public class Test {
    static void main() {
        List<Staff>  staffs =DB.getList();
        Collections.sort(staffs,new Comparator<Staff>() {
            @Override
            public int compare(Staff o1, Staff o2) {
                int i1=o1.getHireDay().compareTo(o2.getHireDay());
                if(i1==0){
                    int i2=o1.getSalary()-o2.getSalary();
                    return -i2;
                }
                return i1;
            }
        });
        for (int i = 0; i < 3; i++) {
            System.out.println(staffs.get(i));
        }
    }
}
