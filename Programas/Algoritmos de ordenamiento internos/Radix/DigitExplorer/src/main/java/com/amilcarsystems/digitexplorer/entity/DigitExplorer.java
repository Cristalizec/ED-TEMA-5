package com.amilcarsystems.digitexplorer.entity;


import java.util.ArrayList;
import java.util.List;

public class DigitExplorer {

    public List<List<Integer>> getBuckets(int[] array, int exp) {

        List<List<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            buckets.add(new ArrayList<>());
        }

        for (int number : array) {
            int digit = (number / exp) % 10;
            buckets.get(digit).add(number);
        }

        return buckets;
    }

    public int[] collectFromBuckets(List<List<Integer>> buckets) {

        int[] result = new int[buckets.stream().mapToInt(List::size).sum()];
        int index = 0;

        for (List<Integer> bucket : buckets) {
            for (int num : bucket) {
                result[index++] = num;
            }
        }

        return result;
    }

    public int getMax(int[] array) {
        int max = array[0];
        for (int n : array) {
            if (n > max) max = n;
        }
        return max;
    }
}
