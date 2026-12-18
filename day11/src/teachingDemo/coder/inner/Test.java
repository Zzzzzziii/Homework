package teachingDemo.coder.inner;

public class Test {
}
class Outer{
    private int x=10;
    private  void showName(){};
    class Inner{
        public void test(){
      showName();
      x=20;
      System.out.println(x);
        }
    }
}