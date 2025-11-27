package com.amilcarsystems.sortingarena.entity;

import java.util.Random;

public class ArrayGenerator {

    public static int[] generate(int size) {
        Random random = new Random();
        int[] arr = new int[size];

        for (int i = 0; i < size; i++) {
            arr[i] = random.nextInt(900) + 100; // 100 - 999
        }

        return arr;
    }
}
