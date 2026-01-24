package com.klu;

class Bank 
{
    int getInterestRate() 
    {
        return 0;
    }
}

class SBI extends Bank 
{
    int getInterestRate() 
    {
        return 3;
    }
}
class HDFC extends Bank 
{
    int getInterestRate() 
    {
        return 2;
    }
}
public class Maven_30527 {
	public static void main(String[] args) {

        Bank b1 = new SBI();
        Bank b2 = new HDFC();
        System.out.println( b1.getInterestRate());
        System.out.println( b2.getInterestRate());
    }
}
