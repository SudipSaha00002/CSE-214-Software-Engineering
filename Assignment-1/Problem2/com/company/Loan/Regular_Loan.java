package com.company.Loan;
import com.company.Account;


public class Regular_Loan implements Account {
    private double interestRate = 14.0;
    public double calInterest(double amount, int years) {
        return amount * ( (interestRate / 100) * years) ;
    }
}
