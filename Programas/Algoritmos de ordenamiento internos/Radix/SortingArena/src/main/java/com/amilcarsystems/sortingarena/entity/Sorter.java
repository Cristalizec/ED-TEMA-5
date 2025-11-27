package com.amilcarsystems.sortingarena.entity;

public interface Sorter {
    int[] sort(int[] array);
    String getName();
    String getComplexity();
}