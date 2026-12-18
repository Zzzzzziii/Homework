package teachingDemo.coder;

public class Monk {
    private String name;
    public void becomeMonk(Mountain mountain){
        Temple temple = mountain.getTemple();
        if(temple.getArea()>=1000){
            System.out.println("success");
        }else{
            System.out.println("fail");
        }

    }
}
