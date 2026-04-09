package com.bank.sorting;

import java.util.Arrays;

public class MainProblem3 {
    public static void main(String[] args) {

        // Example trades
        int[] morning = {500, 100, 300};
        int[] afternoon = {200, 400, 150};

        // Merge Sort (ascending)
        SortUtils.mergeSort(morning, 0, morning.length - 1);
        System.out.println("Morning trades (MergeSort ASC): " + Arrays.toString(morning));

        // Quick Sort (descending)
        SortUtils.quickSort(afternoon, 0, afternoon.length - 1);
        System.out.println("Afternoon trades (QuickSort DESC): " + Arrays.toString(afternoon));

        // Merge morning + afternoon
        int[] totalTrades = SortUtils.mergeTwoSorted(morning, afternoon);
        System.out.println("Merged trades: " + Arrays.toString(totalTrades));

        // Total volume
        int totalVolume = 0;
        for (int v : totalTrades) totalVolume += v;
        System.out.println("Total volume: " + totalVolume);
    }
}