package task;

public class Manager {
    public String role;
    public String name;
    public Manager(){};
    public Manager(String role, String name){
        this.role=role;
        this.name=name;
    }
}
class Hr extends Manager{
    public Hr(String role, String name){
        super(role,name);
    }
    public void fire(Staff staff){
        if(staff.hasChance){
            System.out.println("give "+staff.name+" a chance");
        }else {
            System.out.println("fire " + staff.name + " because:" + staff.reason);
        }
    }
    public void giveOneChance(Staff staff){
        staff.hasChance=true;
    }
}
class Accountant extends Manager{
    public Accountant(String role, String name){
        super(role,name);
    }
    public void paySalary(Staff staff){
        System.out.println("pay " + staff.name + " "+(staff.salary-staff.Deduction));
        if(staff.hasDeduction){
            System.out.println(staff.Deduction+"is deducted because "+staff.DeductionReason);
        }
    }
}