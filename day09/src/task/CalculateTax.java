package task;

public class CalculateTax {
    public int calculateTax(Car car){
        double capacity=car.getCapacity();
        if(capacity<=1.0){
            return 360;
        }else if(capacity<=1.6){
            return 420;
        }else if(capacity<=2.0){
            return 540;
        }else if(capacity<=2.5){
            return 800;
        }else if (capacity<=3.0){
            return 1800;
        }else if(capacity<=4.0){
            return 2800;
        }else {
            return 3600;
        }
    }
}
