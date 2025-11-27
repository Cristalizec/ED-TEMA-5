package com.amilcarsystems.externalnaturalmergesort.entity;


import java.io.*;
import java.util.*;

public class NaturalFileManager {

    private static final String PATH = "data/";

    public static File createMainFile(List<Integer> data) throws IOException {
        new File(PATH).mkdirs();
        File file = new File(PATH + "main.txt");

        BufferedWriter writer = new BufferedWriter(new FileWriter(file));
        for (int num : data) {
            writer.write(num + "\n");
        }
        writer.close();

        return file;
    }

    public static List<List<Integer>> detectRuns(File file) throws IOException {
        List<List<Integer>> runs = new ArrayList<>();
        BufferedReader reader = new BufferedReader(new FileReader(file));

        String line;
        List<Integer> currentRun = new ArrayList<>();
        int prev = Integer.MIN_VALUE;

        while ((line = reader.readLine()) != null) {
            int current = Integer.parseInt(line.trim());

            if (current < prev && !currentRun.isEmpty()) {
                runs.add(new ArrayList<>(currentRun));
                currentRun.clear();
            }

            currentRun.add(current);
            prev = current;
        }

        if (!currentRun.isEmpty()) {
            runs.add(currentRun);
        }

        reader.close();
        return runs;
    }

    public static List<Integer> mergeRuns(List<Integer> run1, List<Integer> run2) {
        List<Integer> result = new ArrayList<>();

        int i = 0, j = 0;

        while (i < run1.size() && j < run2.size()) {
            if (run1.get(i) <= run2.get(j)) {
                result.add(run1.get(i++));
            } else {
                result.add(run2.get(j++));
            }
        }

        while (i < run1.size()) result.add(run1.get(i++));
        while (j < run2.size()) result.add(run2.get(j++));

        return result;
    }
}
