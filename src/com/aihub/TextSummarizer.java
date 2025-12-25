package com.aihub;

import javax.swing.*;

public class TextSummarizer {

    private final SummaryEngine engine = new ExtractiveSummarizer();

    public void summarizeTextGUI() {

        String text = JOptionPane.showInputDialog(
                null,
                "Enter text to summarize:",
                "AI Summarizer",
                JOptionPane.INFORMATION_MESSAGE
        );

        if (text == null || text.isBlank()) return;

        String summary = engine.summarize(text);

        JTextArea area = new JTextArea(summary);
        area.setEditable(false);
        area.setBackground(java.awt.Color.BLACK);
        area.setForeground(java.awt.Color.GREEN);

        JScrollPane pane = new JScrollPane(area);
        pane.setPreferredSize(new java.awt.Dimension(500, 300));

        JOptionPane.showMessageDialog(null, pane, "Summary", JOptionPane.INFORMATION_MESSAGE);
    }
}
