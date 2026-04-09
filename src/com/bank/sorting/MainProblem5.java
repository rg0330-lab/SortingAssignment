package com.bank.sorting;

import java.util.Arrays;

public class MainProblem5 {
    public static void main(String[] args) {
        TransactionLog[] logs = {
                new TransactionLog("accB"),
                new TransactionLog("accA"),
                new TransactionLog("accB"),
                new TransactionLog("accC")
        };

        System.out.println("First accB index (linear): " + SortUtils.linearSearchFirst(logs, "accB"));
        System.out.println("Last accB index (linear): " + SortUtils.linearSearchLast(logs, "accB"));

        Arrays.sort(logs, (a,b) -> a.accountId.compareTo(b.accountId)); // sort for binary search
        System.out.println("Sorted logs for binary search: " + Arrays.toString(logs));

        System.out.println("Binary search accB index: " + SortUtils.binarySearch(logs, "accB"));
    }
}