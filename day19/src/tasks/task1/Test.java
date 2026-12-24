package tasks.task1;

public class Test {
    public static void main(String[] args) {
        Passenger passenger = new Passenger("Libai","凤凰山站","万寿路站");
        Passenger passenger1 = new Passenger("Dufu","河滨公园站","南京工业大学站");
        int duration= Stations.calc(passenger.start,passenger.end,"up");
        int duration1=Stations.calc(passenger1.start,passenger1.end,"down");
        System.out.println(passenger.getName()+" "+charge(duration));
        System.out.println(passenger1.getName()+" "+charge(duration1));
    }
    static int charge(int duration){
        if(duration<0){
            System.out.println("Error");
            return -1;
        }
        if(duration<=3){
            return 2;
        }else if(duration<=5){
            return 3;
        }else if(duration<=7){
            return 4;
        }else {
            return 5;
        }
    }
}
