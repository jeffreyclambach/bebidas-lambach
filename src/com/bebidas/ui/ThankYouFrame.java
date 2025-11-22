package com.bebidas.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class ThankYouFrame extends JFrame {

    private final JFrame parent;

    public ThankYouFrame(JFrame parent) {
        this.parent = parent;
        setTitle("Bebidas Lambach - Obrigado pela compra");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(UITheme.BG);

        initComponents();
        pack();
        setLocationRelativeTo(parent);
    }

    private void initComponents() {
        // Mensagens
        JLabel lbl1 = new JLabel("Obrigado pela sua compra!");
        JLabel lbl2 = new JLabel("Agradecemos pela preferência.");
        lbl1.setFont(UITheme.subtitleFont());
        lbl2.setFont(UITheme.labelFont());
        lbl1.setHorizontalAlignment(SwingConstants.CENTER);
        lbl2.setHorizontalAlignment(SwingConstants.CENTER);
        lbl1.setForeground(UITheme.PRIMARY_TEXT);
        lbl2.setForeground(UITheme.PRIMARY_TEXT);

        JPanel center = new JPanel(new GridLayout(2, 1, 5, 5));
        center.setOpaque(false);
        center.add(lbl1);
        center.add(lbl2);

        // Botões
        JButton btnMenu = UITheme.primaryButton("Voltar ao Menu");
        JButton btnSair = UITheme.secondaryButton("Sair");

        btnMenu.addActionListener(e -> {
            // Volta para o menu principal
            new MainMenuFrame().setVisible(true);
            dispose();
        });

        btnSair.addActionListener(e -> System.exit(0));

        JPanel buttons = new JPanel();
        buttons.setOpaque(false);
        buttons.add(btnMenu);
        buttons.add(Box.createHorizontalStrut(10));
        buttons.add(btnSair);

        // Card central
        JPanel card = UITheme.createCardPanel(new BorderLayout(15, 15));
        card.add(center, BorderLayout.CENTER);
        card.add(buttons, BorderLayout.SOUTH);
        card.setPreferredSize(new Dimension(450, 220));

        // Wrapper centralizando o card
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BG);
        wrapper.setBorder(new EmptyBorder(20, 20, 20, 20));
        wrapper.add(card, new GridBagConstraints());

        setContentPane(wrapper);
    }
}
