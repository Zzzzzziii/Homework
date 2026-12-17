package task;

public class Staff {
    public String name;
    public String role;
    public String reason;
    int salary;
    boolean hasChance=false;
    boolean hasDeduction=false;
    int Deduction;
    String DeductionReason;
    public Staff(){
    }

    public Staff(String name, String role,String reason,int salary,boolean hasDeduction,int Deduction,String DeductionReason) {
        this.name = name;
        this.role = role;
        this.reason = reason;
        this.salary = salary;
        this.hasDeduction=hasDeduction;
        this.Deduction = Deduction;
        this.DeductionReason = DeductionReason;
    }
}
