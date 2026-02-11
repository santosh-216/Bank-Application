package com.sksolutions.bank_application;

public class BankAccount {
    private String name;
    private double balance;
    private double minBalance;

    public BankAccount() {

    }

    public BankAccount(String name, double balance, double minBalance) {
        this.name = name;
        this.balance = balance;
        this.minBalance = minBalance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public double getMinBalance() {
        return minBalance;
    }

    public void setMinBalance(double minBalance) {
        this.minBalance = minBalance;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "name='" + name + '\'' +
                ", balance=" + balance +
                ", minBalance=" + minBalance +
                '}';
    }

    public String generateAccountNumber(int digits, int sum) {
        //Each digit of an account number can lie between 0 and 9 (both inclusive)
        //Generate account number having given number of 'digits' such that the sum of digits is equal to 'sum'
        //If it is not possible, throw "Account Number can not be generated" exception

        if (sum > 9 * digits || sum < 1) {
            throw new RuntimeException("Account Number can not be generated");
        }

        StringBuilder accountNumber = new StringBuilder();

        for (int i = 0; i < digits; i++) {

            if (sum > 9) {
                accountNumber.append(9);
                sum -= 9;
            } else {
                accountNumber.append(sum);
                sum = 0;
            }
        }

        if (sum != 0) {
            throw new RuntimeException("Account Number can not be generated");
        }

        return accountNumber.toString();

    }

    public void deposit(double amount) {
        //add amount to balance
        this.balance += amount;

    }

    public void withdraw(double amount) {
        // Remember to throw "Insufficient Balance" exception, if the remaining amount would be less than minimum balance
        if(this.getBalance()-amount < this.getMinBalance()){
            throw new RuntimeException("Insufficient Balance");
        }
        this.balance = this.balance - amount;
    }
}
