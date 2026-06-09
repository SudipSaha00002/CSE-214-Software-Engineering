package com.company.Saving_Account;

import com.company.Account;

public class VIP_Savings implements Account {
    private double interestRate = 5.0;
    public double calInterest(double amount, int years) {
        return amount * ((interestRate / 100) * years);
    }
}
