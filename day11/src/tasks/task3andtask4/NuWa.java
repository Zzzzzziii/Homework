package tasks.task3andtask4;

public class NuWa {
    public static  Person makePerson(String gender){
        if (gender.equals("M")){
            return new Male();
        }else {
            return new Female();
        }
    }
}
