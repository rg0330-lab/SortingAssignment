package com.bank.sorting;

import java.util.*;

       public class MainProblem2 {
    public static void main(String[] args) {

        Client[] clients = {
                new Client("ClientC", 80, 5000),
                new Client("ClientA", 20, 2000),
                new Client("ClientB", 50, 3000)
        };

        System.out.println("Original:");
        System.out.println(Arrays.toString(clients));

        // Bubble Sort (Ascending)
        SortUtils.bubbleSortClients(clients);
        System.out.println("After Bubble Sort (ASC):");
        System.out.println(Arrays.toString(clients));

        // Insertion Sort (Descending)
        SortUtils.insertionSortClients(clients);
        System.out.println("After Insertion Sort (DESC):");
        System.out.println(Arrays.toString(clients));

        // Top 3 risks
        System.out.println("Top Risks:");
        for (int i = 0; i < clients.length; i++) {
            System.out.println(clients[i]);
        }
    }
}