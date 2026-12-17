package teachingdemo.objArray;

public class Teacher {
    public void sign(Student[] students) {
        for (Student student : students) {
            String gender = student.getGender();
            if (gender.equals("male")) {
                System.out.println(student.getName() + "到");
            } else {
                System.out.println(student.getName() + "有");
            }
        }
    }
}

