package main.java.com.skypay.banking;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Account {

    // balance is the amount of money in the account
    private int balance = 0;
    // transactions is the list of transactions
    private List<Transaction> transactions = new ArrayList<>();

    // deposit is the method to deposit money into the account
    public void deposit(int amount, LocalDate date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        balance += amount;
        transactions.add(
                new Transaction(date, amount,
                        TransactionType.DEPOSIT, balance)
        );
    }

    // withdraw is the method to withdraw money from the account

    public void withdraw(int amount, LocalDate date) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive");
        }

        if (amount > balance) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        balance -= amount;
        transactions.add(
                new Transaction(date, amount,
                        TransactionType.WITHDRAWAL, balance)
        );
    }

    // printStatement is the method to print the statement of the account
    public void printStatement() {
        System.out.println("DATE | OPERATION | AMOUNT | BALANCE");

        // print the statement of the account
        for (int i = transactions.size() - 1; i >= 0; i--) {
            Transaction t = transactions.get(i);

            String sign = t.getType() == TransactionType.DEPOSIT ? "+" : "-";

            System.out.println(
                    t.getDate() + " | " +
                    t.getType() + " | " +
                    sign + t.getAmount() + " | " +
                    t.getBalanceAfter()
            );
        }
    }
}
