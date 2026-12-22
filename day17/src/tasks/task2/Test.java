package tasks.task2;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Test {
    static void main() {
        List<String> list=new ArrayList<>();
        Random random=new Random();
        for (int i = 0; i < 1000; i++) {
            list.add(PhoneUtil.getPhoneNumber(random));
        }
        for (int i = 0; i < 4; i++) {
            int index=random.nextInt(list.size());
            StringBuilder phoneNumber=new StringBuilder(list.get(index));
            phoneNumber=phoneNumber.replace(3,7,"****");
            System.out.println(phoneNumber.toString());
        }
    }
}
