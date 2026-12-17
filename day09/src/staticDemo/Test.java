package staticDemo;

import demo.objArray.Student;

import java.util.function.Predicate;

public class Test {
    public static void main(String[] args) {
        Person person1 = new Person();
        Person.firstName ="li";
        person1.lastName="san";
        person1.showName();
        Person person2 = new Person();
        Person.firstName ="wang";
        person2.lastName="si";
        person2.showName();
        Person person3 = new Person();
        person3.lastName="wu";
        person3.showName();
        Person.viewName();
    }
}