package main.java.com.skypay.banking;

import java.time.LocalDate;

public class Transaction {

    // date is the date of the transaction
    private LocalDate date;
    // amount is the amount of the transaction
    private int amount;
    // type is the type of the transaction
    private TransactionType type;
    // balanceAfter is the balance after the transaction
    private int balanceAfter;

    // constructor is the method to create a new transaction
    public Transaction(LocalDate date, int amount,
                       TransactionType type, int balanceAfter) {
        this.date = date;
        this.amount = amount;
        this.type = type;
        this.balanceAfter = balanceAfter;
    }

    // getDate is the method to get the date of the transaction
    public LocalDate getDate() {
        return date;
    }

    // getAmount is the method to get the amount of the transaction
    public int getAmount() {
        return amount;
    }

    // getType is the method to get the type of the transaction
    public TransactionType getType() {
        return type;
    }

    // getBalanceAfter is the method to get the balance after the transaction   
    public int getBalanceAfter() {
        return balanceAfter;
    }
}
