package com.ibik.pbo.Pembelajaran;

import javax.swing.SwingUtilities;

public class MainApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Latihan03().setVisible(true);
        });
    }
}