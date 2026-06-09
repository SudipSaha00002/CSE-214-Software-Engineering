package com.company.Loan;

import com.company.Account;

public class Premium_Loan implements Account {
    private double interestRate = 12.0;
    public double calInterest(double amount, int years) {
        return amount * ( (interestRate / 100) * years);
    }
}
