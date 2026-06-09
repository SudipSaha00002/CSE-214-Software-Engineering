package com.company.Saving_Account;

import com.company.Account;

public class Regular_Savings implements Account {
    private double interest_rate= 2.5;
    public double calInterest(double amount, int years) {
        return amount * (interest_rate / 100) * years ;
    }
}
