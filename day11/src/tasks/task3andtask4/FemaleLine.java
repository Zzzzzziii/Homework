package tasks.task3andtask4;

public class FemaleLine implements NuWaInterface {
    @Override
    public Person makePerson() {
        return new Female();
    }

}
