package com.mt.core.model;

import javax.swing.*;
import java.awt.*;

public class Window {
    private JFrame frame;
    private JTextArea textArea;

    public Window(String title, String initValue) {
        frame = new JFrame(title);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(true);
        frame.setSize(400, 150);

        textArea = new JTextArea(initValue);
        textArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);

        frame.setLayout(new BorderLayout());
        frame.add(textArea, BorderLayout.CENTER);
    }

    public void launch() {
        frame.setVisible(true);
    }

    public String disposeAndReturnValue() {
        frame.dispose();
        return textArea.getText();
    }

    public String getCurrentValue() {
        return textArea.getText();
    }

    public static void main(String[] args) {
        Window app = new Window("Test", "INIT!");
    }
}