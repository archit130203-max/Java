
package com.company;

public class bank_account_withdrawal {

    static class BankAccount {
        int accountNumber;
        double balance;

        BankAccount(int accountNumber, double balance) {
            this.accountNumber = accountNumber;
            this.balance = balance;
        }

        void withdraw(double amount) throws Exception {

            if (amount <= 0) {
                throw new Exception("Amount must be positive");
            }

            if (amount > balance) {
                throw new Exception("Insufficient Balance");
            }

            balance = balance - amount;

            System.out.println("Withdrawal Successful");
            System.out.println("Remaining Balance: " + balance);
        }
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount(101, 10000);

        try {
            System.out.println("Account Number: "
                    + account.accountNumber);

            account.withdraw(3000);
        }
        catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            System.out.println("Transaction Completed");
        }
    }
}
