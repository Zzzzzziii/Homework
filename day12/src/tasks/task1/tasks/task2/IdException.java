package tasks.task1.tasks.task2;

public class IdException extends Exception {
    public IdException(String message) {
        super(message);
    }
    public IdException(){
        super("IdException");
    }
}
