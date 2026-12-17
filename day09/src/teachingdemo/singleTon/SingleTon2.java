package teachingdemo.singleTon;

public class SingleTon2 {
    private SingleTon2(){};
    private static  SingleTon2 singleton;
    public static SingleTon2 getInstance(){
        if(singleton == null){
            singleton = new SingleTon2();
        } return  singleton;
    }
}
