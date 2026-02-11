package com.sksolutions.bank_application;

public class SavingsAccount extends BankAccount{
    double rate;
    double maxWithdrawalLimit;

    public SavingsAccount(String name, double balance, double maxWithdrawalLimit, double rate) {
        // minimum balance is 0 by default
        super(name,balance,0);
        this.maxWithdrawalLimit = maxWithdrawalLimit;
        this.rate = rate;
    }
    public void withdraw(double amount) {
        // Might throw the following errors:
        // 1. "Maximum Withdraw Limit Exceed" : If the amount exceeds maximum withdrawal limit
        // 2. "Insufficient Balance" : If the amount exceeds balance
        if(amount > this.getBalance()){
            throw new RuntimeException("Insufficient Balance");
        }
        if(amount > maxWithdrawalLimit){
            throw new RuntimeException("Maximum Withdraw Limit Exceed");
        }
        this.setBalance(this.getBalance()-amount);
    }

    public double getSimpleInterest(int years){
        // Return the final amount considering that bank gives simple interest on current amount
        //(ptr)/100
        double interest = (this.getBalance()*years*this.rate)/100;
        return this.getBalance()+interest;
    }

    public double getCompoundInterest(int times, int years){
        // Return the final amount considering that bank gives compound interest on current amount given times per year
        double interest = this.getBalance()*
                Math.pow(1 + (rate / (100 * times)), times * years);
        return interest;
    }

}
