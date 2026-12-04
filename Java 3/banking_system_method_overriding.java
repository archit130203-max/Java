package com.company;


class Account {
    int accountNumber;
    double balance;

    Account(int accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    void deposit(double amount) {
        balance = balance + amount;
        System.out.println("Deposited: " + amount);
    }

    void deposit(double amount, String description) {
        balance = balance + amount;
        System.out.println(description + ": " + amount);
    }

    void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance - amount;
            System.out.println("Withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }

    void calculateInterest() {
        System.out.println("No interest available");
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends Account {

    SavingsAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (balance - amount >= 500) {
            balance = balance - amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance of 500 required");
        }
    }

    @Override
    void calculateInterest() {
        double interest = balance * 0.05;
        System.out.println("Interest: " + interest);
    }
}

class CurrentAccount extends Account {

    CurrentAccount(int accountNumber, double balance) {
        super(accountNumber, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount <= balance + 2000) {
            balance = balance - amount;
            System.out.println("Current account withdrawal successful");
        } else {
            System.out.println("Overdraft limit exceeded");
        }
    }
}

public class banking_system_method_overriding {
    public static void main(String[] args) {

        Account[] accounts = {
                new SavingsAccount(101, 10000),
                new CurrentAccount(102, 5000)
        };

        for (Account a : accounts) {
            a.deposit(1000);
            a.withdraw(2000);
            a.calculateInterest();
            a.display();

            System.out.println();
        }
    }
}

