package tasks.task1;

import javax.smartcardio.Card;
import java.util.ArrayList;
import java.util.List;

public class Poker {
    int index;
    String value;

    public Poker(int index, String string) {
        this.index = index;
        value = string;

    }

    @Override
    public String toString() {
        return value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }
}
