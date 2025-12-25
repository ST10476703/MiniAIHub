package com.aihub;

import java.util.*;
import java.nio.file.*;

public class Utils {
    public static String cleanText(String text, Set<String> stopWords) {
        StringBuilder sb = new StringBuilder();
        for (String word : text.toLowerCase().replaceAll("[^a-z ]","").split("\\s+")) {
            if (!stopWords.contains(word)) sb.append(word).append(" ");
        }
        return sb.toString().trim();
    }

    public static Map<String, Integer> wordFrequency(String text) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : text.split("\\s+")) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        return freq;
    }

    public static String readFile(String filename) {
        try {
            return Files.readString(Path.of(filename));
        } catch (Exception e) {
            return null;
        }
    }
}
