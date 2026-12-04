package com.company;


class Payment {
    String customerName;

    Payment(String customerName) {
        this.customerName = customerName;
    }

    void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid payment amount");
        } else {
            System.out.println("Processing payment");
        }
    }

    void processPayment(double amount, String reference) {
        System.out.println("Reference: " + reference);
        processPayment(amount);
    }
}

class CreditCardPayment extends Payment {

    CreditCardPayment(String name) {
        super(name);
    }

    @Override
    void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        System.out.println("Credit Card Payment");
        System.out.println("Customer: " + customerName);
        System.out.println("Amount: " + amount);
        System.out.println("Payment successful");
    }
}

class UPIPayment extends Payment {

    UPIPayment(String name) {
        super(name);
    }

    @Override
    void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        System.out.println("UPI Payment");
        System.out.println("Customer: " + customerName);
        System.out.println("Amount: " + amount);
        System.out.println("Payment successful");
    }
}

class NetBankingPayment extends Payment {

    NetBankingPayment(String name) {
        super(name);
    }

    @Override
    void processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return;
        }

        System.out.println("Net Banking Payment");
        System.out.println("Customer: " + customerName);
        System.out.println("Amount: " + amount);
        System.out.println("Payment successful");
    }
}

public class e_commerce_order_processing {
    public static void main(String[] args) {

        Payment[] payments = {
                new CreditCardPayment("Archit"),
                new UPIPayment("Rahul"),
                new NetBankingPayment("Aman")
        };

        double[] amounts = {2000, 1500, 3000};

        for (int i = 0; i < payments.length; i++) {

            payments[i].processPayment(
                    amounts[i], "TXN10" + (i + 1)
            );

            System.out.println("-------------------");
        }
    }
}

