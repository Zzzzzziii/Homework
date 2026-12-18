package tasks.task3andtask4;

public class MaleLine implements NuWaInterface {
    @Override
    public Person makePerson() {
        return new Male();
    }
}
