package com.amilcarsystems.insertlab.entity;

public class InsertionSortModel {
    private int movements = 0;

    public int[] sort(int[] array) {

        movements = 0;

        for (int i = 1; i < array.length; i++) {

            int key = array[i];
            int j = i - 1;

            while (j >= 0 && array[j] > key) {
                array[j + 1] = array[j];
                j--;
                movements++;
            }

            array[j + 1] = key;
        }

        return array;
    }

    public int getMovements() {
        return movements;
    }
}
