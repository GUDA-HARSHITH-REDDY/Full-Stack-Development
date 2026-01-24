package com.klu;

class BankAccount 
{
    double balance;
    BankAccount(double balance) 
    {
        this.balance = balance;
    }
    void displayBalance() 
    {
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount 
{
    double interestRate = 2.5; 

    SavingsAccount(double balance) 
    {
        super(balance);  
    }

    void calculateInterest() 
    {
        double interest = (balance * interestRate) / 100;
        System.out.println("Interest: " + interest);
    }
}

public class Maven3_30527 {
	 public static void main(String[] args) {
	        SavingsAccount s= new SavingsAccount(10000);

	        s.displayBalance();      
	        s.calculateInterest();   
	    }
	}

