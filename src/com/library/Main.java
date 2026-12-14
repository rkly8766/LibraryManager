package com.library;

import com.library.ui.MainFrame;
import com.library.ui.Theme;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Theme.apply();
            new MainFrame().setVisible(true);
        });
    }
}
