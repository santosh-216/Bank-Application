package com.sksolutions.bank_application;

public class CurrentAccount extends BankAccount{
    String tradeLicenseId; //consists of Uppercase English characters only

    public CurrentAccount(String name, double balance, String tradeLicenseId) throws Exception {
        // minimum balance is 5000 by default. If balance is less than 5000, throw "Insufficient Balance" exception
        super(name,balance,5000);
        if(balance<5000){
            throw new RuntimeException("Insufficient Balance");
        }
        this.tradeLicenseId = tradeLicenseId;
    }

    public void validateLicenseId() throws Exception {
        // A trade license Id is said to be valid if no two consecutive characters are same
        // If the license Id is valid, do nothing
        // If the characters of the license Id can be rearranged to create any valid license Id
        // If it is not possible, throw "Valid License can not be generated" Exception


        if (tradeLicenseId == null || tradeLicenseId.length() <= 1) {
            return; // already valid
        }

        char[] arr = tradeLicenseId.toCharArray();

        // Step 1: Check if already valid
        boolean isValid = true;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] == arr[i - 1]) {
                isValid = false;
                break;
            }
        }

        if (isValid) {
            return; // do nothing
        }

        // Step 2: Try rearranging by swapping

        for(int i = 1; i < arr.length; i++){
            if(arr[i] == arr[i-1]){
                boolean swap = false;

                for(int j=i+1;j<arr.length;j++){
                    if(arr[i] != arr[j]){
                        char temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                        swap = true;
                        break;
                    }
                }
                if(!swap){
                    throw new Exception("Valid License can not be generated");
                }
            }
        }

        tradeLicenseId = new String(arr);
    }
}
