package com.amilcarsystems.directmergesimulator.entity;

import java.util.LinkedList;
import java.util.Queue;

public class FileStream {

    private Queue<Integer> numbers;

    public FileStream(int[] data) {
        numbers = new LinkedList<>();
        for (int n : data) {
            numbers.add(n);
        }
    }

    // Ver el número actual (sin quitarlo)
    public Integer peek() {
        return numbers.peek();
    }

    // Obtener y eliminar el número
    public Integer pop() {
        return numbers.poll();
    }

    // Ver si ya no hay datos
    public boolean isEmpty() {
        return numbers.isEmpty();
    }

    // Obtener todo como texto (para mostrarlo en pantalla)
    public String getAllAsString() {
        return numbers.toString();
    }
}
