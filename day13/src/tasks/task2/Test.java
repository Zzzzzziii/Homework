package tasks.task2;

public class Test {
    public static void main(String[] args) {
        User user=new User();
        User user1=new User();

        user.setName("Jack");
        user.setPassword("Aa1234");
        user1.setName("Jack1");
        user1.setPassword("A1234");

        System.out.println(checkName(user.getName()));
        System.out.println(checkName(user1.getName()));
        System.out.println(checkPassword(user.getPassword()));
        System.out.println(checkPassword(user1.getPassword()));
    }
    public static boolean checkName(String name){
        for(char c:name.toCharArray()){
            if(!Character.isLetter(c)){
                return false;
            }
        }
        return true;
    }
    public static boolean checkPassword(String password){
        boolean low=false;
        boolean upper=false;
        boolean number=false;
        for(char c:password.toCharArray()){
            if(Character.isLowerCase(c)){
                low=true;
            }else if(Character.isUpperCase(c)){
                upper=true;
            }else if(Character.isDigit(c)){
                number=true;
            }
        }
        return low&&upper&&number;
    }
}
