package com.amilcarsystems.radixsort.entity;

public class RadixSorter {
    public static void radixSort(int[] array) {
        int max = getMax(array);

        // Hacer counting sort para cada dígito (unidades, decenas, centenas...)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSort(array, exp);
        }
    }

    // Encuentra el valor máximo
    private static int getMax(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    // Counting sort aplicado a un dígito específico
    private static void countingSort(int[] array, int exp) {
        int n = array.length;
        int[] output = new int[n];
        int[] count = new int[10];

        // Contar ocurrencias de cada dígito
        for (int i = 0; i < n; i++) {
            int index = (array[i] / exp) % 10;
            count[index]++;
        }

        // Convertir count[] para indicar posiciones reales
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Construir el arreglo ordenado
        for (int i = n - 1; i >= 0; i--) {
            int index = (array[i] / exp) % 10;
            output[count[index] - 1] = array[i];
            count[index]--;
        }

        // Copiar de nuevo al arreglo original
        System.arraycopy(output, 0, array, 0, n);
    }

    // Convierte texto en arreglo
    public static int[] stringToArray(String input) throws NumberFormatException {
        String[] parts = input.trim().split("\\s+");
        int[] array = new int[parts.length];
        for (int i = 0; i < parts.length; i++) {
            array[i] = Integer.parseInt(parts[i]);
        }
        return array;
    }

    // Convierte el arreglo en texto
    public static String arrayToString(int[] array) {
        StringBuilder sb = new StringBuilder();
        for (int num : array) {
            sb.append(num).append(" ");
        }
        return sb.toString().trim();
    }
}
