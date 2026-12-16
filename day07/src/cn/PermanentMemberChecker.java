package cn;

import java.util.Scanner;

public class PermanentMemberChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String country = sc.nextLine().trim();

        if (isPermanentMember(country)) {
            System.out.println(country + "是联合国安理会常任理事国。");
        } else {
            System.out.println(country + "不是联合国安理会常任理事国。");
        }
    }
    public static boolean isPermanentMember(String country) {
        return "中国".equals(country)
                || "美国".equals(country)
                || "英国".equals(country)
                || "法国".equals(country)
                || "俄罗斯".equals(country);
    }
}
