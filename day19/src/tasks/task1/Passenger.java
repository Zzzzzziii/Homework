package tasks.task1;

public class Passenger {
    String name;
   public String start;
    public String end;
    public Passenger(){

    }
    public Passenger(String name, String start, String end) {
        this.name = name;
        this.start = start;
        this.end = end;
    }

    public String getEnd() {
        return end;
    }

    public String getName() {
        return name;
    }

    public String getStart() {
        return start;
    }
}
