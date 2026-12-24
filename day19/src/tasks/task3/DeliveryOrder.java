package tasks.task3;

import java.util.ArrayDeque;
import java.util.Queue;

public class DeliveryOrder {
    private final String orderNumber;
    private final Queue<DeliveryStatus> pendingSteps = new ArrayDeque<>();
    private DeliveryStatus currentStatus;

    public DeliveryOrder(String orderNumber) {
        this.orderNumber = orderNumber;
        for (DeliveryStatus status : DeliveryStatus.values()) {
            pendingSteps.offer(status);
        }
    }

    public boolean completeNextStep() {
        DeliveryStatus nextStep = pendingSteps.poll();
        if (nextStep == null) {
            return false;
        }

        currentStatus = nextStep;
        return true;
    }

    public String queryStatus() {
        String description = currentStatus == null
                ? "等待出库"
                : currentStatus.getDescription();

        return "订单 " + orderNumber + "　" + description;
    }
}
