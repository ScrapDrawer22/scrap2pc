package me.scrap.launcher;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Processor processor = new Processor();

        String projDir = System.getProperty("rootproj");

        SwingUtilities.invokeLater(() -> {
            new MainWindow(processor, projDir).setVisible(true);
        });
    }
}
