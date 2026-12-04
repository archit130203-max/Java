
package com.company;

public class generic_pair_class {

    static class Pair<K, V> {
        K key;
        V value;

        Pair(K key, V value) {
            this.key = key;
            this.value = value;
        }

        K getKey() {
            return key;
        }

        V getValue() {
            return value;
        }
    }

    public static void main(String[] args) {

        Pair<Integer, String> student =
                new Pair<>(101, "Rahul");

        Pair<Integer, Double> employee =
                new Pair<>(201, 35000.0);

        System.out.println("--- Student Information ---");
        System.out.println("Roll Number: " + student.getKey());
        System.out.println("Name: " + student.getValue());

        System.out.println("\n--- Employee Information ---");
        System.out.println("Employee ID: " + employee.getKey());
        System.out.println("Salary: " + employee.getValue());
    }
}
