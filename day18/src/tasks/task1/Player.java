package tasks.task1;

import java.util.List;

public class Player {
    private String name;
    private List<Poker> list;

    public Player() {}
    public Player(String name, List<Poker> list) {
        this.name = name;
        this.list = list;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Poker> getList() {
        return list;
    }

    public void setList(List<Poker> list) {
        this.list = list;
    }
}
