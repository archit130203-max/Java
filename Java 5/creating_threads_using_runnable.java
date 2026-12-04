
package com.company;

public class creating_threads_using_runnable {

    static class EvenNumbers implements Runnable {

        public void run() {

            System.out.println("Even Number Thread:");

            for (int i = 2; i <= 20; i += 2) {
                System.out.println(i);
            }
        }
    }

    static class OddNumbers implements Runnable {

        public void run() {

            System.out.println("Odd Number Thread:");

            for (int i = 1; i <= 20; i += 2) {
                System.out.println(i);
            }
        }
    }

    public static void main(String[] args) {

        EvenNumbers even = new EvenNumbers();
        OddNumbers odd = new OddNumbers();

        Thread t1 = new Thread(even);
        Thread t2 = new Thread(odd);

        t1.start();
        t2.start();
    }
}
