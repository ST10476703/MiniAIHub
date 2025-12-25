package com.aihub;

import java.util.*;

public class ExtractiveSummarizer implements SummaryEngine {

    private final Set<String> stopWords = Set.of(
        "a","an","the","is","are","in","on","at","and","or","of","to","for","with","as","by"
    );

    @Override
    public String summarize(String text) {

        String[] sentences = text.split("(?<=[.!?])\\s+");
        Map<String, Integer> wordFreq = buildFrequency(text);

        Map<String, Double> scores = new LinkedHashMap<>();

        for (int i = 0; i < sentences.length; i++) {
            String s = sentences[i];
            String cleaned = s.toLowerCase().replaceAll("[^a-z ]", "");
            double score = 0;

            for (String word : cleaned.split("\\s+")) {
                if (!stopWords.contains(word)) {
                    score += wordFreq.getOrDefault(word, 0);
                }
            }

            // position weighting (early sentences matter)
            score += (sentences.length - i) * 0.5;
            scores.put(s, score);
        }

        return scores.entrySet().stream()
                .sorted((a, b) -> Double.compare(b.getValue(), a.getValue()))
                .limit(3)
                .map(Map.Entry::getKey)
                .reduce("", (a, b) -> a + "- " + b + "\n");
    }

    private Map<String, Integer> buildFrequency(String text) {
        Map<String, Integer> freq = new HashMap<>();
        for (String word : text.toLowerCase().replaceAll("[^a-z ]", "").split("\\s+")) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        return freq;
    }
}

