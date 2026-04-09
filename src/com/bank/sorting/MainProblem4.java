package com.bank.sorting;

import java.util.Arrays;

public class MainProblem4 {
    public static void main(String[] args) {
        Asset[] assets = {
                new Asset("AAPL", 12, 1.2),
                new Asset("TSLA", 8, 1.5),
                new Asset("GOOG", 15, 1.0)
        };

        SortUtils.mergeSortAssets(assets, 0, assets.length - 1);
        System.out.println("MergeSort (ASC returnRate): " + Arrays.toString(assets));

        SortUtils.quickSortAssets(assets, 0, assets.length - 1);
        System.out.println("QuickSort (DESC returnRate + ASC volatility): " + Arrays.toString(assets));
    }
}