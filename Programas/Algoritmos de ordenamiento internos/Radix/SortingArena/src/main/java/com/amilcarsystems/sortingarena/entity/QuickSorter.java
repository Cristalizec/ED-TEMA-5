package com.amilcarsystems.sortingarena.entity;

public class QuickSorter implements Sorter {

    @Override
    public int[] sort(int[] array) {
        int[] copy = array.clone();
        quickSort(copy, 0, copy.length - 1);
        return copy;
    }

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);
            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    private int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] <= pivot) {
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

    @Override
    public String getName() {
        return "Quick Sort";
    }

    @Override
    public String getComplexity() {
        return "O(n log n)";
    }
}