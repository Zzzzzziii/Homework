package teachingDemo.coder;

public class Test {
    public static void main(String[] args) {
        Temple temple = new Temple();
        temple.setName("shaolinsi");
        temple.setArea(2000);

        Temple temple1 = new Temple();
        temple1.setName("shaolinsi");
        temple1.setArea(500);

        Mountain mountain = new Mountain();
        mountain.setName("songshan");

        mountain.setTemple(temple1);

        Monk monk = new Monk();
        monk.becomeMonk(mountain);
    }
}
