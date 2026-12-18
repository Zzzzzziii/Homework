package tasks.task3andtask4;

public class Test {
    public static void main(String[] args) {
        Person person= NuWa.makePerson("M");
        person.speak();

        NuWaInterface nuwa=new FemaleLine();
        Person person1=nuwa.makePerson();
        person1.speak();
    }
}
