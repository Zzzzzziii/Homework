package tasks.task2;

public class Gpu {
    boolean isDedicated;
    int ramSize;
    public Gpu(boolean isDedicated, int ramSize){
        this.isDedicated = isDedicated;
        this.ramSize = ramSize;
    }

    public boolean isDedicated() {
        return isDedicated;
    }

    public void setDedicated(boolean dedicated) {
        isDedicated = dedicated;
    }

    public int getRamSize() {
        return ramSize;
    }

    public void setRamSize(int ramSize) {
        this.ramSize = ramSize;
    }
}
