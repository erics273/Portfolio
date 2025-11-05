package com.pluralsight;

import com.pluralsight.finance.*;

public class PortfolioApp {

    public static void main(String[] args) {
        Portfolio portfolio = new Portfolio();

        // Add various assets
        portfolio.addAsset(new BankAccount("Eric's Account", "1001", 2500));
        portfolio.addAsset(new CreditCard("Eric's Credit Card", "2001", 1200));
        portfolio.addAsset(new Jewelry("Gold Ring", 18));
        portfolio.addAsset(new House(2005, 1800, 3));

        System.out.println("Total Net Worth: $" + portfolio.getValue());

        Valuable most = portfolio.getMostValuable();
        Valuable least = portfolio.getLeastValuable();

        System.out.println("Most Valuable: " + most.getClass().getSimpleName() + " ($" + most.getValue() + ")");
        System.out.println("Least Valuable: " + least.getClass().getSimpleName() + " ($" + least.getValue() + ")");
    }

}