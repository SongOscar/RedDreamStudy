package com.example.common;

import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class SensitiveFilter {
    private final Set<String> sensitiveWords = new HashSet<>(Arrays.asList(
        "fuck", "shit", "damn", "反动", "敏感词", "违规"
    ));

    public String filter(String text) {
        if (text == null) return null;
        String result = text;
        for (String word : sensitiveWords) {
            if (result.toLowerCase().contains(word.toLowerCase())) {
                result = result.replaceAll("(?i)" + word, "***");
            }
        }
        return result;
    }

    public boolean containsSensitive(String text) {
        if (text == null) return false;
        for (String word : sensitiveWords) {
            if (text.toLowerCase().contains(word.toLowerCase())) return true;
        }
        return false;
    }

    public void addWord(String word) {
        sensitiveWords.add(word);
    }

    public void removeWord(String word) {
        sensitiveWords.remove(word);
    }

    public Set<String> getAllWords() {
        return new HashSet<>(sensitiveWords);
    }
}
