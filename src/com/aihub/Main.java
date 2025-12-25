package com.aihub;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {

        ChatBot bot = new ChatBot();
        TextSummarizer summarizer = new TextSummarizer();

        String[] themes = {"Dark Mode", "Light Mode"};
        int themeChoice = JOptionPane.showOptionDialog(
                null,
                "Choose Theme",
                "Theme Selection",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                themes,
                themes[0]
        );

        if (themeChoice == 1) {
            ThemeManager.setLightMode();
        } else {
            ThemeManager.setDarkMode();
        }

        String[] options = {"Chat with AI", "Summarize Text", "Exit"};

        while (true) {
            int choice = JOptionPane.showOptionDialog(
                    null,
                    "Welcome to MiniAIHub",
                    "MiniAIHub",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    null,
                    options,
                    options[0]
            );

            switch (choice) {
                case 0 -> bot.startChatGUI();
                case 1 -> summarizer.summarizeTextGUI();
                default -> System.exit(0);
            }
        }
    }
}
