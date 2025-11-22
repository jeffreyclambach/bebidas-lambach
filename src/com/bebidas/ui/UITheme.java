package com.bebidas.ui;//tema geral

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import java.awt.*;

public class UITheme {

    // Cores da paleta
    public static final Color BG = new Color(0xF8F3EE);          // fundo geral
    public static final Color CARD_BG = Color.WHITE;             // cartão/tela
    public static final Color PRIMARY = new Color(0x8B1E1E);     // vermelho vinho
    public static final Color PRIMARY_TEXT = new Color(0x3A2727);
    public static final Color ACCENT_GREEN = new Color(0x2E7D32);
    public static final Color ACCENT_BLUE = new Color(0x1565C0);

    public static Font titleFont() {
        return new Font("SansSerif", Font.BOLD, 26);
    }

    public static Font subtitleFont() {
        return new Font("SansSerif", Font.BOLD, 20);
    }

    public static Font labelFont() {
        return new Font("SansSerif", Font.PLAIN, 16);
    }

    public static Font buttonFont() {
        return new Font("SansSerif", Font.BOLD, 16);
    }

    // Cria um "card" centralizado com padding e borda suave
    public static JPanel createCardPanel(LayoutManager layout) {
        JPanel card = new JPanel(layout);
        card.setBackground(CARD_BG);
        card.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1, true),
                new EmptyBorder(20, 24, 20, 24)
        ));
        return card;
    }

    public static JButton primaryButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(PRIMARY);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(buttonFont());
        b.setBorder(new EmptyBorder(8, 18, 8, 18));
        return b;
    }

    public static JButton secondaryButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(Color.WHITE);
        b.setForeground(PRIMARY_TEXT);
        b.setFocusPainted(false);
        b.setFont(buttonFont());
        b.setBorder(new LineBorder(new Color(210, 210, 210), 1, true));
        return b;
    }

    public static JButton dangerButton(String text) {
        JButton b = new JButton(text);
        b.setBackground(new Color(0xC62828));
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(buttonFont());
        b.setBorder(new EmptyBorder(8, 18, 8, 18));
        return b;
    }
}
