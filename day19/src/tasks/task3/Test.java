package tasks.task3;

public class Test {
    public static void main(String[] args) {
        DeliveryOrder order = new DeliveryOrder("EXP001");

        System.out.println(order.queryStatus());
        while (order.completeNextStep()) {
            System.out.println(order.queryStatus());
        }
    }
}
