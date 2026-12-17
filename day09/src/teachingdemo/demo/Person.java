package teachingdemo.demo;

public class Person {
    static String firstName;
    String lastName;
    public void showName(){
        System.out.println(firstName+lastName);
    }
    public static void viewName() {
        Person person = new Person();
        System.out.println(firstName+person.lastName);
    }
}
