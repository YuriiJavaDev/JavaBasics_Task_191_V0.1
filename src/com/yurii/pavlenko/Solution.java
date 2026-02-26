package com.yurii.pavlenko;

import java.util.HashMap;
import java.util.Map;

/**
 * Text analysis utility demonstrating frequency counting with HashMap.
 */
public class Solution {

    public static void main(String[] args) {
        String textContent = "java core java map";

        // Split the text into an array of words
        String[] words = textContent.split(" ");

        // Map to store word (key) and its count (value)
        Map<String, Integer> wordFrequency = new HashMap<>();

        // Logic to count occurrences
        for (String word : words) {
            // Check if word exists, get its current count or 0, then add 1
            wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
        }

        // Display the results
        System.out.println("Frequency Analysis:");
        for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}