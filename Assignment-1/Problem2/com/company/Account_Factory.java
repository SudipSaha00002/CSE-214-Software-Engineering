package com.company;


import com.company.Loan.Premium_Loan;
import com.company.Loan.Regular_Loan;
import com.company.Loan.VIP_Loan;
import com.company.Saving_Account.*;


public class Account_Factory {
    public static Account createAccount(int customer_type, int account_type) {
        switch (customer_type) {
            case 1:
                return newRegularAccount(account_type);
            case 2:
                return newPremiumAccount(account_type);
            case 3:
                return newVIPAccount(account_type);
            default:
                throw new IllegalArgumentException("Invalid customer type");
        }
    }

    private static Account newRegularAccount(int account_type) {
        switch (account_type) {
            case 1:
                return new Regular_Savings();
            case 2:
                return new Regular_Loan();
            default:
                throw new IllegalArgumentException("Invalid account type");
        }
    }

    private static Account newPremiumAccount(int account_type) {
        switch (account_type) {
            case 1:
                return new Premium_Savings();
            case 2:
                return new Premium_Loan();
            default:
                throw new IllegalArgumentException("Invalid account type");
        }
    }

    private static Account newVIPAccount(int account_type) {
        switch (account_type) {
            case 1:
                return new VIP_Savings();
            case 2:
                return new VIP_Loan();
            default:
                return null;
        }
    }
}
