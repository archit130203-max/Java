package com.company;


class Calculator {

    void calculate(int a, int b) {
        System.out.println("Integer: " + (a + b));
    }

    void calculate(double a, double b) {
        System.out.println("Double: " + (a + b));
    }

    void calculate(long a, long b) {
        System.out.println("Long: " + (a + b));
    }

    void calculate(int a, double b) {
        System.out.println("Int and Double: " + (a + b));
    }
}

public class method_overloading_with_type_promotion_ambiguity {
    public static void main(String[] args) {

        Calculator c = new Calculator();

        c.calculate(10, 20);
        c.calculate(10.5, 20.5);
        c.calculate(10L, 20L);
        c.calculate(10, 20.5);

        float f = 15.5f;
        c.calculate(10, f);

        long l = 30L;
        c.calculate(10L, l);
    }
}

