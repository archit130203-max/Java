
package com.company;

public class generic_box {

    static class Box<T> {
        T value;

        Box(T value) {
            this.value = value;
        }

        void setValue(T value) {
            this.value = value;
        }

        T getValue() {
            return value;
        }
    }

    public static void main(String[] args) {

        Box<Integer> b1 = new Box<>(100);
        Box<String> b2 = new Box<>("Java Programming");
        Box<Double> b3 = new Box<>(25.5);

        System.out.println("Integer: " + b1.getValue());
        System.out.println("String: " + b2.getValue());
        System.out.println("Double: " + b3.getValue());

        b1.setValue(200);

        System.out.println("Updated Integer: " + b1.getValue());
    }
}
