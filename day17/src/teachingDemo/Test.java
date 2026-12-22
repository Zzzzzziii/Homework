package teachingDemo;

public class Test {
    public static void main(String[] args) {
        MyArray myArray = new MyArray();
        myArray.add(1);
        myArray.add(2);
        myArray.add(3);
        myArray.add(4);
        myArray.add(0,"xxx");
        System.out.println( myArray.remove(0));
        for (int i = 0; i < myArray.getSize(); i++) {
            System.out.println(myArray.get(i));
        }

    }
}
