package com.teachingdemo.abstract_test;

public class Test {
    public static void main(String[] args) {
        A a=new B();
        a=new C();
        a.test();
    }
}
abstract class A{
    public abstract void test();
}
class B extends A{
    public void test(){
        System.out.println("testB");
    }
}
class C extends A{
    public void test(){
        System.out.println("testC");
    }
}
