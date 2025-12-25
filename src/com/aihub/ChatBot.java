package com.aihub;

import javax.swing.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ChatBot {

    private final ChatEngine engine = new RuleBasedChatEngine();
    private final List<String> history = new ArrayList<>();

    public void startChatGUI() {
        JOptionPane.showMessageDialog(null, "AI Chat ready. Type 'exit' to quit.");

        while (true) {
            String input = JOptionPane.showInputDialog("You:");
            if (input == null || input.equalsIgnoreCase("exit")) {
                saveHistory();
                break;
            }

            String response = engine.respond(input);

            history.add("You: " + input);
            history.add("AI: " + response);

            JOptionPane.showMessageDialog(null, response);
        }
    }

    private void saveHistory() {
        try (FileWriter fw = new FileWriter("chat_history.txt", true)) {
            for (String line : history) {
                fw.write(line + "\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Failed to save chat history.");
        }
    }
}
