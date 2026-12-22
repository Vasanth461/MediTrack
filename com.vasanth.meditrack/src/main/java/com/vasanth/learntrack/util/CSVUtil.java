package com.vasanth.learntrack.util;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CSVUtil {

    public static void writeCSV(String filePath, List<String> lines) {
        try {
            Path path = Paths.get(filePath);

            if (path.getParent() != null) {
                Files.createDirectories(path.getParent());
            }

            Files.write(path, lines);

        } catch (IOException e) {
            throw new RuntimeException("Error writing CSV file", e);
        }
    }

    public static List<String> readCSV(String filePath) {
        try {
            Path path = Paths.get(filePath);

            if (!Files.exists(path)) {
                return new ArrayList<>();
            }

            return Files.readAllLines(path);

        } catch (IOException e) {
            throw new RuntimeException("Error reading CSV file", e);
        }
    }
}