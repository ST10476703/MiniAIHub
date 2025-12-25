package com.aihub;

import java.util.*;

public class RuleBasedChatEngine implements ChatEngine {

    private String lastIntent = "NONE";
    private final Random random = new Random();

    private final Map<String, List<String>> responses = Map.of(
        "GREETING", List.of("Hello!", "Hey there!", "Hi, how can I help?"),
        "POSITIVE", List.of("That’s great to hear.", "Nice!", "Love that energy."),
        "NEGATIVE", List.of("That sounds tough.", "I’m sorry to hear that.", "Want to talk about it?"),
        "QUESTION", List.of("Good question.", "Let me think about that.", "Here’s my take."),
        "UNKNOWN", List.of("Tell me more.", "Interesting… go on.", "I’m listening.")
    );

    @Override
    public String respond(String input) {
        String intent = detectIntent(input);
        lastIntent = intent;

        List<String> possible = responses.getOrDefault(intent, responses.get("UNKNOWN"));
        return possible.get(random.nextInt(possible.size()));
    }

    private String detectIntent(String input) {
        String text = input.toLowerCase();

        if (text.matches(".*\\b(hi|hello|hey)\\b.*")) return "GREETING";
        if (text.matches(".*\\b(happy|good|great|awesome)\\b.*")) return "POSITIVE";
        if (text.matches(".*\\b(sad|tired|bad|upset)\\b.*")) return "NEGATIVE";
        if (text.endsWith("?")) return "QUESTION";

        return "UNKNOWN";
    }
}
