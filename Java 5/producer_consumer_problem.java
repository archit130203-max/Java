
package com.company;

public class producer_consumer_problem {

    static class Buffer {

        int value;
        boolean available = false;

        synchronized void produce(int number)
                throws InterruptedException {

            while (available) {
                wait();
            }

            value = number;
            available = true;

            System.out.println("Produced: " + value);

            notifyAll();
        }

        synchronized int consume()
                throws InterruptedException {

            while (!available) {
                wait();
            }

            int number = value;
            available = false;

            System.out.println("Consumed: " + number);

            notifyAll();

            return number;
        }
    }

    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                }
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }

        });

        Thread consumer = new Thread(() -> {

            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                }
            }
            catch (InterruptedException e) {
                System.out.println(e);
            }

        });

        producer.start();
        consumer.start();
    }
}
