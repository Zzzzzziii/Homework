package task;

public class Main {
    public static void main(String[] args) {
        Staff s1 = new Staff("dufu","programmer","编码出现bug",18000,false,0,null);
        Staff s2=new Staff("baijuyi","tester","因为bug未测试出来",10000,true,1000,"导致客户使用软件出现损失");
        Staff s3=new Staff("lishangyin","art","因为设计不合理",7000,false,0,null);
        Hr hr=new Hr("hr","libai");
        Accountant accountant=new Accountant("accountant","liqingzhao");
        hr.giveOneChance(s1);
        hr.fire(s1);
        hr.fire(s2);
        hr.fire(s3);
        accountant.paySalary(s1);
        accountant.paySalary(s2);
        accountant.paySalary(s3);
    }
}
