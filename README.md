# Word Frequency Analyst (JavaBasics_Task_191_V0.1)

## 📖 Description
This project focuses on basic text analysis using the `HashMap` collection. It demonstrates how to parse a string into individual words and count their occurrences. This algorithm is the foundation for search engines and data processing tools where frequency analysis is required.

## 📋 Requirements Compliance
- **Input**: Use the string `"java core java map"`.
- **Logic**: Populate a `HashMap<String, Integer>` where the key is the word and the value is the count.
- **Iteration**: Traverse the map to display each "word: count" pair.
- **Goal**: Master the `getOrDefault()` or basic `get/put` pattern for counters in maps.

## 🚀 Architectural Stack
- Java 8+

## 🏗️ Implementation Details
The program splits the input string using spaces as delimiters. For each word, it checks if the word already exists in the map. If it does, the counter is incremented; otherwise, the word is added with an initial count of 1. Finally, the map is iterated using the `entrySet()` method for efficient access to both keys and values.

## 📋 Expected result
```text
Frequency Analysis:
core: 1
java: 2
map: 1
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.util.HashMap;
import java.util.Map;

public class Solution {

    public static void main(String[] args) {
        String textContent = "java core java map";
        String[] words = textContent.split(" ");
        Map<String, Integer> wordFrequency = new HashMap<>();

        for (String word : words) {
              wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);
        }

        System.out.println("Frequency Analysis:");
        for (Map.Entry<String, Integer> entry : wordFrequency.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
