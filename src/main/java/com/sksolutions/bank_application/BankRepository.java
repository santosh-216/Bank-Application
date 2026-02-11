package com.sksolutions.bank_application;

import org.springframework.stereotype.Repository;

import java.util.HashMap;

@Repository
public class BankRepository {

    //the hash map with accountNo bankAccount

    HashMap<String,BankAccount> bankDb = new HashMap<>();
    public BankAccount createAccount(String accountNo,BankAccount account){
        if(bankDb.containsKey(accountNo)){
            throw new RuntimeException("Account Already Found");
        }
        else{
            bankDb.put(accountNo,account);
            return bankDb.get(accountNo);
        }
    }

    public BankAccount getAccount(String accountNo){
        BankAccount account = bankDb.get(accountNo);
        if(account == null){
            throw new RuntimeException("Account Not Found");
        }
        return account;
    }

    public void deposit(String accountNo,double amount){
        BankAccount account = getAccount(accountNo);
        account.deposit(amount);
    }

    public void withdraw(String accountNo,double amount) throws Exception{
        BankAccount account = getAccount(accountNo);
        account.withdraw(amount);
    }


}
