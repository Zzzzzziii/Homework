package tasks.task1;

public class Manager {
    private String name;
    public Manager() {}
    public Manager(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void check(Student student){
        if (student.getLicense().getLicenseColor().equals("red")) {
            if (student.getLicense().getLicenseLevel().equals("A")) {
                System.out.println("java基础");
            } else if (student.getLicense().getLicenseLevel().equals("B")) {
                System.out.println("mysql");
            } else {
                System.out.println("java编程思想");
            }
        }else {
            System.out.println("java编程思想");
        }
    }
}
