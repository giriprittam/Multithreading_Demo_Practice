package com.prittamit;

public class GPayThread extends Thread{
    private HDFCBank bankAccount;

    public GPayThread(HDFCBank bankAccount) {
        this.bankAccount = bankAccount;
    }

    @Override
    public void run() {
        bankAccount.deposite(7000);
    }
}
