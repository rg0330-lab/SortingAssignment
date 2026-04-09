package com.bank.sorting;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<Transaction> list = new ArrayList<>();

        list.add(new Transaction("id1", 10.5, "10:00"));
        list.add(new Transaction("id2", 25.0, "09:30"));
        list.add(new Transaction("id3", 5.0, "10:15"));

        System.out.println("Original:");
        System.out.println(list);

        SortUtils.bubbleSort(list);
        System.out.println("Bubble Sorted:");
        System.out.println(list);

        SortUtils.insertionSort(list);
        System.out.println("Insertion Sorted:");
        System.out.println(list);

        SortUtils.detectOutliers(list);
    }
}