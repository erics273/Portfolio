package com.pluralsight;

import com.pluralsight.finance.*;

public class PortfolioApp {

    public static void main(String[] args) {
        BankAccount account1 = new BankAccount("Pam", "123", 12500);
        Valuable account2 = new BankAccount("Gary", "456", 1500);
        // try to deposit money into both accounts
        account1.deposit(100);

        //has issues becase account 2 was created as a Valuable so it doesnt have the deposit method
        // account2.deposit(100);
    }

}