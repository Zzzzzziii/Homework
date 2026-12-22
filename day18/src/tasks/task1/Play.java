package tasks.task1;

import java.util.*;

public class Play {
    private List<Poker> list;
    public List<Poker> init(){
      list = new ArrayList<>(54);
        list.add(new Poker(1, "大王"));
        list.add(new Poker(2, "小王"));

        String[] colors = {"黑桃", "红桃", "梅花", "方块"};
        String[] points = {"A", "K", "Q", "J", "10", "9", "8", "7", "6", "5", "4", "3", "2"};

        int index = 3;
        for (String color : colors) {
            for (String point : points) {
                list.add(new Poker(index++, color + point));
            }
        }

        return list;
    }

    public void sendPoker(List<Player> players){
        for (int i = 0; i < 51; i++) {
            if (i % 3 == 0) {
                players.get(0).getList().add(list.get(i));
            } else if (i % 3 == 1) {
                players.get(1).getList().add(list.get(i));
            } else if (i % 3 == 2) {
                players.get(2).getList().add(list.get(i));
            }
            for (Player player : players) {
                Collections.sort(player.getList(), new Comparator<Poker>() {
                    @Override
                    public int compare(Poker o1, Poker o2) {
                        return Integer.compare(o1.getIndex(), o2.getIndex());
                    }
                });
            }
        }
    }
    public List<Poker> show(){
        return list.subList(51,54);
    }

    public void shuffle(List<Poker> list){
        Collections.shuffle(list);
    }
    public List<Poker> getList(){
        return list;
    }
}
