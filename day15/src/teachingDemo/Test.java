package teachingDemo;

import java.sql.Time;
import java.util.Timer;
import java.util.TimerTask;

public class Test {
    public static void main(String[] args) {
        Timer timer = new Timer();
        timer.schedule(new TestTimerTask(), 0, 1000);
    }

}
class TestTimerTask extends TimerTask {
    @Override
    public void run() {
        System.out.println("TestTimerTask run");
    }
}