package tasks.task2;

import java.time.LocalDate;

public class Skin {
    private int price;
    private LocalDate OnlineDate;
    public Skin(int price,LocalDate onlineDate) {
        this.price = price;
        this.OnlineDate = onlineDate;
    }
    public int buy(LocalDate date) {
        LocalDate week1=OnlineDate.plusDays(7);
        LocalDate week2=OnlineDate.plusDays(14);
        LocalDate week3=OnlineDate.plusDays(28);
        int b=date.compareTo(week1);
        if(b<=0){
            return price*8/10;
        }else if(date.isBefore(week2)){
            return price*9/10;
        }else if(date.isBefore(week3)){
            return price;
        }
        return -1;
        }

    public LocalDate getOnlineDate() {
        return OnlineDate;
    }

    public int getPrice() {
        return price;
    }
}
