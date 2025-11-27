package com.amilcarsystems.tournamentmergesort.entity;

import java.io.*;
import java.util.*;

public class ExternalFileManager {

    private static final String DATA_PATH = "data/";

    public static void createChunkFiles(List<Integer> data) throws IOException {
        new File(DATA_PATH).mkdirs();

        int chunkSize = 5;
        int index = 0;

        for (int i = 0; i < data.size(); i += chunkSize) {
            List<Integer> chunk = data.subList(i, Math.min(data.size(), i + chunkSize));
            Collections.sort(chunk);

            FileWriter writer = new FileWriter(DATA_PATH + "chunk_" + index + ".txt");
            for (int num : chunk) {
                writer.write(num + "\n");
            }
            writer.close();
            index++;
        }
    }

    public static BufferedReader getReader(int index) throws FileNotFoundException {
        return new BufferedReader(new FileReader(DATA_PATH + "chunk_" + index + ".txt"));
    }

}
