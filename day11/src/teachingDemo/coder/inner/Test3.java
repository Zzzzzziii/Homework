package teachingDemo.coder.inner;

public class Test3 {
    public static void main(String[] args) {
        OuterAnony anony = new OuterAnony();
        anony.testAdd((a, b) -> System.out.println(a+b),10,20);
    }
}
interface AddInterface {
    void add(int a,int b);
}
class OuterAnony{
    public void testAdd(AddInterface addInterface,int a,int b){
        addInterface.add(a,b);
    }
}