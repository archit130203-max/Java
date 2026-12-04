
package com.company;

public class multiple_threads_join_method {

    static class NumberThread extends Thread {

        NumberThread(String name) {
            super(name);
        }

        public void run() {

            System.out.println(getName() + " Started");

            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + ": " + i);
            }

            System.out.println(getName() + " Completed");
        }
    }

    public static void main(String[] args) {

        NumberThread t1 = new NumberThread("Thread1");
        NumberThread t2 = new NumberThread("Thread2");
        NumberThread t3 = new NumberThread("Thread3");

        try {

            t1.start();
            t1.join();

            t2.start();
            t2.join();

            t3.start();
            t3.join();

        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("All Threads Completed");
    }
}
