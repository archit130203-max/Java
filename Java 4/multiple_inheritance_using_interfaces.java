
package com.company;

public class multiple_inheritance_using_interfaces {

    interface Printable {
        void print();
    }

    interface Scannable {
        void scan();
    }

    static class MultiFunctionPrinter
            implements Printable, Scannable {

        public void print() {
            System.out.println("Printing Document");
        }

        public void scan() {
            System.out.println("Scanning Document");
        }
    }

    static class BasicPrinter implements Printable {

        public void print() {
            System.out.println("Basic Printer Printing");
        }
    }

    public static void main(String[] args) {

        MultiFunctionPrinter m = new MultiFunctionPrinter();

        m.print();
        m.scan();

        System.out.println();

        BasicPrinter b = new BasicPrinter();
        b.print();
    }
}
