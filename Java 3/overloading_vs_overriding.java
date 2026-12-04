package com.company;


class A {

    void show(Object x) {
        System.out.println("A-Object");
    }
}

class B extends A {

    @Override
    void show(Object x) {
        System.out.println("B-Object");
    }

    void show(String x) {
        System.out.println("B-String");
    }
}

public class overloading_vs_overriding {
    public static void main(String[] args) {

        A a = new B();

        String s = "Java";
        Object obj = "Programming";

        a.show(s);
        a.show(obj);
        a.show(null);
    }
}

