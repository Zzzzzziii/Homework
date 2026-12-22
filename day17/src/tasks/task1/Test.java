package tasks.task1;

import java.time.Period;

public class Test {
    public static void main(String[] args) {
        AccountDept accountDept = new AccountDept();
        System.out.println("测试部门 "+accountDept.sum(DB.getList(),"T")+" "+accountDept.average(DB.getList(),"T"));
        System.out.println("研发部门 "+accountDept.sum(DB.getList(),"C")+" "+accountDept.average(DB.getList(),"T"));
        PersonalDept personalDept = new PersonalDept();
        personalDept.fire(DB.getList(),"上海市");
        personalDept.increaseSalary(DB.getList());
        DB.showList();
    }
}
