package com.amilcarsystems.shellcommander.entity;

public class ShellCommander {
    public static int[] shellSort(int[] data) {
        int n = data.length;

        for (int gap = n / 2; gap > 0; gap /= 2) {

            for (int i = gap; i < n; i++) {
                int temp = data[i];
                int j = i;

                while (j >= gap && data[j - gap] > temp) {
                    data[j] = data[j - gap];
                    j -= gap;
                }

                data[j] = temp;
            }
        }

        return data;
    }

    public static int[] parse(String input) {
        String[] parts = input.split(",");
        int[] numbers = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i].trim());
        }

        return numbers;
    }

    public static String toString(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int n : array) {
            sb.append(n).append(", ");
        }
        return sb.substring(0, sb.length() - 2);
    }
}
