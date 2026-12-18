package tasks.task2;

public class Player {
    private String name;
     public Player(){}
    public Player(String name){
         this.name = name;
    }

    public void play(Computer computer){
         if (computer.gpu.isDedicated&&computer.gpu.getRamSize()>4){
             System.out.println("can");
         }else{
             System.out.println("can not");
         }
    }
}
