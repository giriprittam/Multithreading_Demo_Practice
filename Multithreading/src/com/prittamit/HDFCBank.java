package com.prittamit;

public class HDFCBank {
    int accountBalance;


    public HDFCBank(int accountBalance) {
        this.accountBalance = accountBalance;
    }

    public void withdraw(int withdrawAmount){
        accountBalance= this.accountBalance-withdrawAmount;
    }
    public void deposite(int depositAmount){
        accountBalance= this.accountBalance+depositAmount;
    }
}
