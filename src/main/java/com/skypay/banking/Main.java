package main.java.com.skypay.banking;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {

        // create a new account
        Account account = new Account();

        // deposit 1000 on 10/01/2012
        account.deposit(1000, LocalDate.of(2012, 1, 10));
        // deposit 2000 on 13/01/2012
        account.deposit(2000, LocalDate.of(2012, 1, 13));
        // withdraw 500 on 14/01/2012
        account.withdraw(500, LocalDate.of(2012, 1, 14));
        // print the statement
        account.printStatement();
    }
}
