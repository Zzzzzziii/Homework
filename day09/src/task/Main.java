package task;

public class Main {
    public static void main(String[] args) {
        Car[] cars = new Car[3];
        cars[0]=new Car(3.2,"奥迪");
        cars[1]=new Car(2.8,"迈腾");
        cars[2]=new Car(1.6,"宝来");
        CalculateTax calculateTax = new CalculateTax();
        int sum=0;
        for (int i = 0; i < 3; i++) {
            int tax=calculateTax.calculateTax(cars[i]);
            System.out.println(tax);
            sum+=tax;
        }
        System.out.println("sum:"+sum);
    }
}
