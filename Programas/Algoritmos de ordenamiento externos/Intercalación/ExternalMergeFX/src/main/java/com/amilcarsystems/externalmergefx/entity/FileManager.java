package com.amilcarsystems.externalmergefx.entity;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileManager {

    public static void writeToFile(String filename, List<Integer> data) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter(filename));

        for (Integer number : data) {
            writer.write(number.toString());
            writer.newLine();
        }

        writer.close();
    }

    public static List<Integer> readFromFile(String filename) throws IOException {
        List<Integer> data = new ArrayList<>();

        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = reader.readLine()) != null) {
            data.add(Integer.parseInt(line));
        }

        reader.close();

        return data;
    }
}
