package com.amilcarsystems.sortlab.entity;

public class VisualSortModel {
    private int[] array;
    private int i = 0;
    private int j = 0;

    public VisualSortModel(int[] array) {
        this.array = array;
    }

    public int[] getArray() {
        return array;
    }

    // Ejecuta un solo paso del algoritmo burbuja
    public boolean nextStep() {

        if (i < array.length - 1) {

            if (j < array.length - i - 1) {

                if (array[j] > array[j + 1]) {
                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }

                j++;
                return true;
            } else {
                j = 0;
                i++;
                return true;
            }
        }

        return false; // Ya terminó
    }
}
