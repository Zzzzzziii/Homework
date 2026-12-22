package tasks.task1;

import java.util.ArrayList;
import java.util.List;

public class Test {
    static void main() {
        List<Player> list = new ArrayList<>(3);
        list.add(new Player("Libai",new ArrayList<>()));
        list.add(new Player("Dufu",new ArrayList<>()));
        list.add(new Player("Bai Juyi",new ArrayList<>()));
        Play play=new Play();
        List<Poker> pokers=play.init();
        play.shuffle(pokers);
        play.sendPoker(list);
        for (Player player : list){
            System.out.println(player.getList());
        }
        for (Poker poker : play.show()){
            System.out.println(poker);
        }
    }
}
