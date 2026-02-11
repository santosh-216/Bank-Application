package com.sksolutions.bank_application;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class BankAccountController {
    @Autowired
    BankService bankService;

    @PostMapping("create/savings")
    public ResponseEntity createSavingsAccount(@RequestBody SavingsAccount account,
                                               @RequestParam int digits,
                                               @RequestParam int sum){
        try{
            String accountNo = bankService.createAccount(account,digits,sum);
            return new ResponseEntity("Savings Account Created. Account No: " + accountNo,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("create/current")
    public ResponseEntity createCurrentAccount(@RequestBody CurrentAccount account,
                                               @RequestParam int digits,
                                               @RequestParam int sum){
        try{
            String accountNo = bankService.createAccount(account,digits,sum);
            return new ResponseEntity("Current Account Created. Account No: " + accountNo,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("create/student")
    public ResponseEntity createStudentAccount(@RequestBody StudentAccount account,
                                               @RequestParam int digits,
                                               @RequestParam int sum){
        try{
            String accountNo = bankService.createAccount(account,digits,sum);
            return new ResponseEntity("Student Account Created. Account No: " + accountNo,HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/deposit/{accountNo}/{amount}")
    public ResponseEntity deposit(@PathVariable String accountNo,
                                  @PathVariable double amount) {
        try {
            bankService.deposit(accountNo, amount);
            return new ResponseEntity("Amount Deposited Successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PostMapping("/withdraw/{accountNo}/{amount}")
    public ResponseEntity withdraw(@PathVariable String accountNo,
                                   @PathVariable double amount){
        try{
            bankService.withdraw(accountNo, amount);
            return new ResponseEntity("Amount Withdrawn Successfully", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/get/{accountNo}")
    public ResponseEntity getAccount(@PathVariable String accountNo){
        try {
            return new ResponseEntity(bankService.getAccount(accountNo),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.NOT_FOUND);
        }

    }

    @GetMapping("/interest/simple/{accountNo}")
    public ResponseEntity getSimpleInterest(@PathVariable String accountNo,
                                            @RequestParam("years") int years){
        try {
            return new ResponseEntity("Interest amount :"+bankService.calculateSimpleInterest(accountNo,years),HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

    @GetMapping("/interest/compound/{accountNo}")
    public ResponseEntity getCompoundInterest(@PathVariable String accountNo,
                                              @RequestParam("years") int years,
                                              @RequestParam("times") int times){
        try{
            return new ResponseEntity
                    ("Interest amount :"+bankService.calculateCompoundInterest(accountNo, years, times), HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity(e.getMessage(),HttpStatus.BAD_REQUEST);
        }
    }

}
