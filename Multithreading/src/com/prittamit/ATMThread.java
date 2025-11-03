package com.prittamit;

public class ATMThread extends Thread{

    private HDFCBank bankAccount;

    public ATMThread(HDFCBank bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public void run() {
        bankAccount.withdraw(4000);
    }
}
