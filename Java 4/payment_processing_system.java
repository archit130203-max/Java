
package com.company;

public class payment_processing_system {

    interface Payment {
        void makePayment(double amount);
        void generateReceipt();
    }

    static class CreditCardPayment implements Payment {

        public void makePayment(double amount) {
            System.out.println("Credit Card Payment: " + amount);
        }

        public void generateReceipt() {
            System.out.println("Credit Card Receipt Generated");
        }
    }

    static class UPIPayment implements Payment {

        public void makePayment(double amount) {
            System.out.println("UPI Payment: " + amount);
        }

        public void generateReceipt() {
            System.out.println("UPI Receipt Generated");
        }
    }

    static class CashPayment implements Payment {

        public void makePayment(double amount) {
            System.out.println("Cash Payment: " + amount);
        }

        public void generateReceipt() {
            System.out.println("Cash Receipt Generated");
        }
    }

    public static void main(String[] args) {

        Payment p;

        p = new CreditCardPayment();
        p.makePayment(2000);
        p.generateReceipt();

        System.out.println();

        p = new UPIPayment();
        p.makePayment(1500);
        p.generateReceipt();

        System.out.println();

        p = new CashPayment();
        p.makePayment(500);
        p.generateReceipt();
    }
}
