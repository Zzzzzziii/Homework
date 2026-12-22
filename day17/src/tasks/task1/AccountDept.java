package tasks.task1;

import java.util.List;

public class AccountDept {
    public int sum(List<Staff> staffList,String prefix){
        int sum = 0;
        for(Staff staff : staffList){
            if(staff.getID().startsWith(prefix)){
                sum+=staff.getSalary();
            }
        }
        return sum;
    }
    public double average(List<Staff> staffList,String prefix){
        int count = 0;
        for(Staff staff : staffList){
            if(staff.getID().startsWith(prefix)){
                count++;
            }
        }
        int sum=sum(staffList,prefix);
        return (double)sum/count;
    }
}
