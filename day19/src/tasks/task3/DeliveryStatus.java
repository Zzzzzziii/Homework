package tasks.task3;

public enum DeliveryStatus {
    OUT_OF_WAREHOUSE("货品已出库"),
    PICKED_UP("上门收取快递"),
    SORTING_CENTER("送到快递分包中心"),
    IN_TRANSIT("货物运输途中"),
    COMMUNITY_CENTER("货物已由快递员送到小区分配中心"),
    COLLECTED("货物已被取走");

    private final String description;

    DeliveryStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
