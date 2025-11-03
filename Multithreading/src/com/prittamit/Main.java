package com.prittamit;

public class Main {

    public static void main(String[] args) {
        HDFCBank prittamAccount = new HDFCBank(7000);
        ATMThread ATM = new ATMThread(prittamAccount);
        ATM.setName("ATM THREAD");
        GPayThread GPAY = new GPayThread(prittamAccount);
        GPAY.setName("Google Pay Thread");
        ATM.start();
        GPAY.start();

    }
}
