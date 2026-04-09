package com.bank.sorting;

import java.util.Arrays;

public class MainProblem6 {
    public static void main(String[] args) {
        int[] risks = {10, 25, 50, 100};

        System.out.println("Linear search 30: " + SortUtils.linearSearchThreshold(risks, 30));

        Arrays.sort(risks);
        System.out.println("Binary floor of 30: " + SortUtils.binaryFloor(risks, 30));
        System.out.println("Binary ceiling of 30: " + SortUtils.binaryCeiling(risks, 30));
    }
}
