package teachingDemo.obj;

public class Student {
    private String name;
    private int age;
    private String gender;
    public Student() {
    }
    public Student(String name, int age, String gender) {
        this.name = name;
        this.age = age;
        this.gender = gender;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    @Override
    public boolean equals (Object obj){
        if(this == obj){
            return true;
        }
        if(this.getAge()==((Student)obj).getAge()&&this.getGender()==((Student)obj).getGender()&&this.getName().equals(((Student)obj).getName())){
            return true;
        }
        return false;
    }
}
