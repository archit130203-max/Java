
package com.company;

import java.util.ArrayList;

public class generic_stack_implementation {

    static class MyStack<T> {
        ArrayList<T> list = new ArrayList<>();

        void push(T value) {
            list.add(value);
            System.out.println("Pushed: " + value);
        }

        T pop() {
            if (isEmpty()) {
                System.out.println("Stack is Empty");
                return null;
            }

            return list.remove(list.size() - 1);
        }

        T peek() {
            if (isEmpty()) {
                System.out.println("Stack is Empty");
                return null;
            }

            return list.get(list.size() - 1);
        }

        boolean isEmpty() {
            return list.isEmpty();
        }
    }

    public static void main(String[] args) {

        System.out.println("--- Integer Stack ---");

        MyStack<Integer> s1 = new MyStack<>();

        s1.push(10);
        s1.push(20);
        s1.push(30);

        System.out.println("Top: " + s1.peek());
        System.out.println("Removed: " + s1.pop());
        System.out.println("Top: " + s1.peek());

        System.out.println("\n--- String Stack ---");

        MyStack<String> s2 = new MyStack<>();

        s2.push("Java");
        s2.push("Python");

        System.out.println("Top: " + s2.peek());
        System.out.println("Removed: " + s2.pop());

        System.out.println("Removed: " + s2.pop());
        System.out.println("Removed: " + s2.pop());
    }
}
