package com.bank.sorting;

public class TransactionLog {
    String accountId;

    public TransactionLog(String accountId) {
        this.accountId = accountId;
    }

    public String toString() {
        return accountId;
    }
}