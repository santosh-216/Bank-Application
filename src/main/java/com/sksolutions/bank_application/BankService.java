package com.sksolutions.bank_application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BankService {
    @Autowired
    BankRepository bankRepository;
    public String createAccount(BankAccount account, int digits, int sum) throws Exception {
        if(account instanceof CurrentAccount){
            CurrentAccount ca = (CurrentAccount) account;
            ca.validateLicenseId();  // validate here
        }
            String accountNo = account.generateAccountNumber(digits, sum);
            bankRepository.createAccount(accountNo, account);
            return accountNo;
    }

    public BankAccount getAccount(String accountNo){
        return bankRepository.getAccount(accountNo);
    }

    public void deposit(String accountNo,double amount){
        bankRepository.deposit(accountNo, amount);
    }

    public void withdraw(String accountNo, double amount) throws Exception {
        bankRepository.withdraw(accountNo, amount);
    }

    public double calculateSimpleInterest(String accountNo,int years){
        BankAccount account = bankRepository.getAccount(accountNo);
        if(account instanceof SavingsAccount){
            SavingsAccount sa = (SavingsAccount)account;
            return sa.getSimpleInterest(years);
        }
        throw new RuntimeException("Interest only applicable for Savings Account");
    }

    public double calculateCompoundInterest(String accountNo,int years,int times){
        BankAccount account = bankRepository.getAccount(accountNo);
        if(account instanceof SavingsAccount){
            SavingsAccount sa = (SavingsAccount) account;
            return sa.getCompoundInterest(times,years);
        }
        throw new RuntimeException("Interest only applicable for Savings Account");
    }
}
