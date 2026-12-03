package com.company;

    class BankAccount {
        private int accountNumber;
        private String accountHolderName;
        private double balance;

        public BankAccount(int accountNumber, String accountHolderName) {
            this.accountNumber = accountNumber;
            this.accountHolderName = accountHolderName;
            this.balance = 0.0;
        }

        public BankAccount(int accountNumber, String accountHolderName, double openingBalance) {
            this.accountNumber = accountNumber;
            this.accountHolderName = accountHolderName;
            if (openingBalance < 0) {
                System.out.println("Opening balance cannot be negative. Setting to 0.");
                this.balance = 0.0;
            } else {
                this.balance = openingBalance;
            }
        }

        public void deposit(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid deposit amount.");
                return;
            }
            balance += amount;
            System.out.println("Deposited: " + amount);
        }

        public void withdraw(double amount) {
            if (amount <= 0) {
                System.out.println("Invalid withdrawal amount.");
                return;
            }
            if (amount > balance) {
                System.out.println("Insufficient balance. Withdrawal rejected.");
                return;
            }
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }

        public void displayBalance() {
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.println("Balance: " + balance);
        }
    }

    public class Question2 {
        public static void main(String[] args) {
            BankAccount a1 = new BankAccount(1001, "Aamir");
            BankAccount a2 = new BankAccount(1002, "Sara", 5000);
            a1.deposit(2000);
            a2.withdraw(1500);
            a1.displayBalance();
            a2.displayBalance();
        }
    }

