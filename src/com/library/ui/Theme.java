package com.library.ui;

import javax.swing.BorderFactory;
import javax.swing.UIManager;
import java.awt.Color;
import java.awt.Font;

// colors/fonts
public class Theme {
    public static final Color BG = new Color(18, 20, 17);
    public static final Color PANEL = new Color(27, 31, 26);
    public static final Color FIELD = new Color(36, 42, 34);
    public static final Color TEXT = new Color(217, 212, 192);
    public static final Color ACCENT = new Color(143, 168, 106);
    public static final Color ACCENT_DARK = new Color(63, 82, 52);
    public static final Color DANGER = new Color(122, 31, 31);

    public static final Font BODY = new Font("Serif", Font.PLAIN, 14);
    public static final Font BOLD = new Font("Serif", Font.BOLD, 14);

    // b4 window creation call once
    public static void apply() {
        UIManager.put("Panel.background", BG);
        UIManager.put("OptionPane.background", BG);
        UIManager.put("OptionPane.messageForeground", TEXT);
        UIManager.put("Label.foreground", TEXT);

        UIManager.put("Button.background", ACCENT_DARK);
        UIManager.put("Button.foreground", TEXT);

        UIManager.put("TextField.background", FIELD);
        UIManager.put("TextField.foreground", TEXT);
        UIManager.put("TextField.caretForeground", TEXT);
        UIManager.put("TextField.selectionBackground", ACCENT_DARK);
        UIManager.put("TextField.selectionForeground", TEXT);
        UIManager.put("TextField.border", BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(ACCENT_DARK), BorderFactory.createEmptyBorder(2, 4, 2, 4)));
        UIManager.put("TextArea.background", FIELD);
        UIManager.put("TextArea.foreground", TEXT);

        UIManager.put("ComboBox.background", FIELD);
        UIManager.put("ComboBox.foreground", TEXT);
        UIManager.put("ComboBox.selectionBackground", ACCENT_DARK);
        UIManager.put("ComboBox.selectionForeground", TEXT);
        UIManager.put("ComboBox.buttonBackground", ACCENT_DARK);

        UIManager.put("Table.background", FIELD);
        UIManager.put("Table.foreground", TEXT);
        UIManager.put("Table.selectionBackground", ACCENT_DARK);
        UIManager.put("Table.selectionForeground", TEXT);
        UIManager.put("Table.gridColor", PANEL);
        UIManager.put("TableHeader.background", PANEL);
        UIManager.put("TableHeader.foreground", ACCENT);

        UIManager.put("ScrollPane.background", BG);
        UIManager.put("Viewport.background", FIELD);

        String[] fontKeys = {"Label.font", "Button.font", "TextField.font", "TextArea.font",
                "ComboBox.font", "List.font", "Table.font", "TableHeader.font",
                "TitledBorder.font", "OptionPane.messageFont", "OptionPane.buttonFont"};
        for (String key : fontKeys) {
            UIManager.put(key, BODY);
        }
    }
}
