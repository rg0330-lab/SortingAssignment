
package com.bank.sorting;

import java.util.*;

public class SortUtils {

    // Bubble Sort (by fee)
    public static void bubbleSort(List<Transaction> list) {
        int n = list.size();

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {

                    Transaction temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);

                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // Insertion Sort (fee + timestamp)
    public static void insertionSort(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {

            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 && list.get(j).fee > key.fee) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }
    public static void bubbleSortClients(Client[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int swaps = 0;

            for (int j = 0; j < n - i - 1; j++) {

                if (arr[j].riskScore > arr[j + 1].riskScore) {

                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;
                }
            }

            System.out.println("Pass " + (i+1) + " swaps: " + swaps);
        }
    }
    public static void insertionSortClients(Client[] arr) {

        for (int i = 1; i < arr.length; i++) {

            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && arr[j].riskScore < key.riskScore) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }
    }
    public static void mergeSort(int[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSort(arr, l, m);
            mergeSort(arr, m + 1, r);
            merge(arr, l, m, r);
        }
    }

    private static void merge(int[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        int[] L = new int[n1];
        int[] R = new int[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private static int partition(int[] arr, int low, int high) {
        int pivot = arr[high]; // last element
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] > pivot) { // DESC
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
    public static int[] mergeTwoSorted(int[] a, int[] b) {
        int n = a.length, m = b.length;
        int[] result = new int[n + m];
        int i = 0, j = 0, k = 0;

        while (i < n && j < m) {
            if (a[i] <= b[j]) result[k++] = a[i++];
            else result[k++] = b[j++];
        }

        while (i < n) result[k++] = a[i++];
        while (j < m) result[k++] = b[j++];

        return result;
    }public static void mergeSortAssets(Asset[] arr, int l, int r) {
        if (l < r) {
            int m = (l + r) / 2;
            mergeSortAssets(arr, l, m);
            mergeSortAssets(arr, m + 1, r);
            mergeAssets(arr, l, m, r);
        }
    }

    private static void mergeAssets(Asset[] arr, int l, int m, int r) {
        int n1 = m - l + 1;
        int n2 = r - m;

        Asset[] L = new Asset[n1];
        Asset[] R = new Asset[n2];

        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];

        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].returnRate <= R[j].returnRate) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }

        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }
    public static void quickSortAssets(Asset[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionAssets(arr, low, high);
            quickSortAssets(arr, low, pi - 1);
            quickSortAssets(arr, pi + 1, high);
        }
    }

    private static int partitionAssets(Asset[] arr, int low, int high) {
        Asset pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j].returnRate > pivot.returnRate ||
                    (arr[j].returnRate == pivot.returnRate && arr[j].volatility < pivot.volatility)) {
                i++;
                Asset temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        Asset temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }
    public static int linearSearchFirst(TransactionLog[] logs, String target) {
        for (int i = 0; i < logs.length; i++) {
            if (logs[i].accountId.equals(target)) return i;
        }
        return -1;
    }

    public static int linearSearchLast(TransactionLog[] logs, String target) {
        for (int i = logs.length - 1; i >= 0; i--) {
            if (logs[i].accountId.equals(target)) return i;
        }
        return -1;
    }

    public static int binarySearch(TransactionLog[] logs, String target) {
        int low = 0, high = logs.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = logs[mid].accountId.compareTo(target);
            if (cmp == 0) return mid;
            else if (cmp < 0) low = mid + 1;
            else high = mid - 1;
        }
        return -1;
    }
    public static int linearSearchThreshold(int[] risks, int target) {
        for (int i = 0; i < risks.length; i++) {
            if (risks[i] == target) return i;
        }
        return -1;
    }

    public static int binaryFloor(int[] risks, int target) {
        int low = 0, high = risks.length - 1;
        int floor = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (risks[mid] <= target) {
                floor = risks[mid];
                low = mid + 1;
            } else high = mid - 1;
        }
        return floor;
    }

    public static int binaryCeiling(int[] risks, int target) {
        int low = 0, high = risks.length - 1;
        int ceil = -1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (risks[mid] >= target) {
                ceil = risks[mid];
                high = mid - 1;
            } else low = mid + 1;
        }
        return ceil;
    }
    // High fee detection
    public static void detectOutliers(List<Transaction> list) {
        for (Transaction t : list) {
            if (t.fee > 50) {
                System.out.println("High fee: " + t);
            }
        }
    }
}