package tasks.task1;

import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;

public class Print {
    public void main(){
        Timer timer = new Timer();
        Random rand = new Random();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {
                System.out.println(getRandomNumber(rand,1000));
            }
        },0,2000);
    }
    public static int getRandomNumber(Random random,int bound){
        return random.nextInt(bound);
    }
}