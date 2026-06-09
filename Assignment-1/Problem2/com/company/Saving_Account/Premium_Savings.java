package com.company.Saving_Account;

import com.company.Account;

public class Premium_Savings implements Account {
    private double interestRate = 3.5;
    public double calInterest(double amount, int years) {
        return amount * ((interestRate / 100) * years);
    }
}
