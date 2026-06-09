package com.company;


import com.company.Account;

import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter customer type \n" +
                "(1) Regular\n(2) Premium\n(3) VIP\n ");
        int  customerType = scanner.nextInt();

        System.out.print("Calculate interest for\n(1) Account\n(2) Loan\n");
        int choice = scanner.nextInt();

        System.out.print("Enter the amount: ");
        double amount = scanner.nextDouble();

        System.out.print("Enter the number of years: ");
        int years = scanner.nextInt();


        if(customerType==1) {
            if (choice == 1) {
                Account account = Account_Factory.createAccount(customerType,choice);
                double interest_amount = account.calInterest(amount, years);
                System.out.println("Regular Account Interest for " + years + " years: " + interest_amount);
            }
            else if(choice==2){
                Account account = Account_Factory.createAccount(customerType,choice);
                    double interest_amount= account.calInterest(amount, years);
                    System.out.println("Regular loan Interest for " + years + " years: " + interest_amount    );
            }else {
                System.out.println("Invalid choice. Please select either 1 or 2.");
            }
        }else if(customerType==2) {
            if (choice == 1) {
                Account account = Account_Factory.createAccount(customerType,choice);
                double interest_amount = account.calInterest(amount, years);
                System.out.println("Premium Account Interest for " + years + " years: " + interest_amount);
            }
            else if(choice==2){
                Account account = Account_Factory.createAccount(customerType,choice);
                double interest_amount = account.calInterest(amount, years);
                System.out.println("Premium loan Interest for " + years + " years: " + interest_amount);
            }else {
                System.out.println("Invalid choice.");
            }
        }else if(customerType==3) {
            if(choice==1){
                Account account = Account_Factory.createAccount(customerType,choice);
                double interest_amount = account.calInterest(amount, years);
                System.out.println("VIP Account Interest for " + years + " years: " + interest_amount);

            }if (choice == 2) {
                Account account = Account_Factory.createAccount(customerType,choice);
                double interest_amount = account.calInterest(amount, years);
                System.out.println("VIP Loan Interest for " + years + " years: " + interest_amount);
            }else {
                System.out.println("Invalid choice.");
            }
        }
        else {
            System.out.println("Invalid CustomerType.");
        }

        scanner.close();
    }
}
