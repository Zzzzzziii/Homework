package tasks.task2;

public class Test {
    public static void main(String[] args) {
        Gpu gpu0=new Gpu(true,3);
        Gpu gpu1=new Gpu(true,5);

        Computer computer = new Computer();
        computer.setGpu(gpu0);

        Player player=new Player("LiBai");
        player.play(computer);

        computer.setGpu(gpu1);
        player.play(computer);
    }
}
