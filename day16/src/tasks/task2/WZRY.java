package tasks.task2;

import java.time.LocalDate;
import java.util.Calendar;

public class WZRY {
    public static void main(String[] args) {
        Player[] players = new Player[4];
        players[0] = new Player("Libai", LocalDate.of(2026,9,5));
        players[1]=new Player("Lixin",LocalDate.of(2026,9,10));
        players[2]=new Player("Baiqi",LocalDate.of(2026,9,28));
        players[3]=new Player("Li Yanfang",LocalDate.of(2026,10,10));
        Skin skin=new Skin(1788,LocalDate.of(2026,9,2));
        for(int i=0;i<players.length;i++){
            int buy= skin.buy(players[i].getBuyDate());
            if(buy>0){
                System.out.println(players[i].getName()+buy);
            }else{
                System.out.println("failed");
            }

        }
    }
}
