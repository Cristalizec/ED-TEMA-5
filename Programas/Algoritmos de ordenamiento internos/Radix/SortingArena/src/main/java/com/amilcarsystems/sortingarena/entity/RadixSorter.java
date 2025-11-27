package com.amilcarsystems.sortingarena.entity;

import java.util.ArrayList;
import java.util.List;

public class RadixSorter implements Sorter {

    @Override
    public int[] sort(int[] array) {
        int[] arr = array.clone();

        int max = getMax(arr);

        for (int exp = 1; max / exp > 0; exp *= 10) {
            arr = countingSort(arr, exp);
        }

        return arr;
    }

    private int getMax(int[] arr) {
        int max = arr[0];
        for (int value : arr) {
            if (value > max)
                max = value;
        }
        return max;
    }

    private int[] countingSort(int[] arr, int exp) {
        int n = arr.length;
        int[] output = new int[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++) {
            count[(arr[i] / exp) % 10]++;
        }

        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            int index = (arr[i] / exp) % 10;
            output[count[index] - 1] = arr[i];
            count[index]--;
        }

        return output;
    }

    @Override
    public String getName() {
        return "Radix Sort";
    }

    @Override
    public String getComplexity() {
        return "O(nk)";
    }
}
