package teachingdemo.singleTon;

public class Single {
    private Single() {}
    private static final Single single = new Single();
    public  static Single getInstance() {
        return single;
    }
}
