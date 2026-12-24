package tasks.task1;

import java.util.HashMap;
import java.util.Map;

public class Stations {
    private static Map<String,Integer> stations_up=new HashMap<String,Integer>();
    private static Map<String,Integer> stations_down=new HashMap<String,Integer>();
    static {
        // 上行
        stations_up.put("沿山大道站", 0);
        stations_up.put("凤凰山站", 1);
        stations_up.put("文德路站", 2);
        stations_up.put("河滨公园站", 3);
        stations_up.put("康安路站", 4);
        stations_up.put("南京工业大学站", 5);
        stations_up.put("兴隆路站", 6);
        stations_up.put("万寿路站", 7);
        stations_up.put("国际健康中心站", 8);

// 下行
        stations_down.put("国际健康中心站", 0);
        stations_down.put("万寿路站", 1);
        stations_down.put("兴隆路站", 2);
        stations_down.put("南京工业大学站", 3);
        stations_down.put("康安路站", 4);
        stations_down.put("河滨公园站", 5);
        stations_down.put("文德路站", 6);
        stations_down.put("凤凰山站", 7);
        stations_down.put("沿山大道站", 8);
    }

    public static Map<String, Integer> getStations_up() {
        return stations_up;
    }

    public static Map<String, Integer> getStations_down() {
        return stations_down;
    }

    public static int calc(String start,String end,String fangxiang){
        if (fangxiang=="up") {
            return stations_up.get(end) - stations_up.get(start);
        }else {
            return stations_down.get(end) - stations_down.get(start);
        }
    }
}
