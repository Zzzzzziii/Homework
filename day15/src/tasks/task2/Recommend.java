package tasks.task2;

public class Recommend {
    public void main(){
        String p=System.getProperty("os.name");
        System.out.println(p);
        String Os=p.split(" ")[0];
        switch (OsEnum.valueOf(Os)){
            case Windows:
                System.out.println("IE");
                break;
            case Linux:
                System.out.println("Chrome");
        }
    }
}
