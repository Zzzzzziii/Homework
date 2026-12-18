package task;

class Hr extends Manager {
    public Hr(String role, String name) {
        super(role, name);
    }

    public void fire(Staff staff) {
        if (staff.hasChance) {
            System.out.println("give " + staff.name + " a chance");
        } else {
            System.out.println("fire " + staff.name + " because:" + staff.reason);
        }
    }

    public void giveOneChance(Staff staff) {
        staff.hasChance = true;
    }
}
