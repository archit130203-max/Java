
package com.company;

import java.util.ArrayList;

public class wrapper_classes_autoboxing {

    public static void main(String[] args) {

        // Autoboxing
        int a = 10;
        Integer obj = a;

        System.out.println("Integer Object: " + obj);

        // Unboxing
        int b = obj;

        System.out.println("Primitive Integer: " + b);

        // ArrayList
        ArrayList<Integer> numbers = new ArrayList<>();

        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        int sum = 0;

        for (int n : numbers) {
            sum = sum + n;
        }

        double average = sum / 5.0;

        System.out.println("Numbers: " + numbers);
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + average);

        // String to Integer
        String s1 = "100";
        int num = Integer.parseInt(s1);

        System.out.println("Parsed Integer: " + num);

        // String to Double
        String s2 = "25.5";
        double d = Double.parseDouble(s2);

        System.out.println("Parsed Double: " + d);

        // Integer to String
        int x = 500;
        String str = Integer.toString(x);

        System.out.println("Integer to String: " + str);
    }
}
