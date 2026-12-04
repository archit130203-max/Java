
package com.company;

public class creating_threads_using_thread_class {

    static class NumberThread extends Thread {

        boolean ascending;

        NumberThread(String name, boolean ascending) {
            super(name);
            this.ascending = ascending;
        }

        public void run() {

            System.out.println("Thread: " + getName());

            if (ascending) {
                for (int i = 1; i <= 10; i++) {
                    System.out.println(getName() + ": " + i);
                }
            } else {
                for (int i = 10; i >= 1; i--) {
                    System.out.println(getName() + ": " + i);
                }
            }
        }
    }

    public static void main(String[] args) {

        NumberThread t1 = new NumberThread("Thread 1", true);
        NumberThread t2 = new NumberThread("Thread 2", false);

        t1.start();
        t2.start();
    }
}
