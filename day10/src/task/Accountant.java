package task;

class Accountant extends Manager {
    public Accountant(String role, String name) {
        super(role, name);
    }

    public void paySalary(Staff staff) {
        System.out.println("pay " + staff.name + " " + (staff.salary - staff.Deduction));
        if (staff.hasDeduction) {
            System.out.println(staff.Deduction + "is deducted because " + staff.DeductionReason);
        }
    }
}
